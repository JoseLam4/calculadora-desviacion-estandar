package com.estadistica.service;

import com.estadistica.exception.DatosInvalidosException;
import com.estadistica.model.DatosCsv;
import com.estadistica.model.DatosCsv.FilaCsv;
import com.estadistica.model.ResultadoCargaCsv;
import com.estadistica.util.ValidadorDatos;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio responsable de leer archivos CSV, listar sus columnas disponibles y extraer valores
 * numéricos de la columna seleccionada reportando errores detallados por línea.
 */
public final class LectorCsv {

  private LectorCsv() {
    // Clase de utilidad; no debe instanciarse.
  }

  /**
   * Carga un archivo {@code .csv} desde disco, detectando automáticamente el delimitador
   * ({@code ,} o {@code ;}) y la presencia opcional de una fila de encabezados.
   *
   * @param rutaArchivo ruta del archivo CSV a cargar
   * @return estructura {@link DatosCsv} con encabezados y filas de datos
   * @throws DatosInvalidosException si la ruta no tiene extensión {@code .csv} o el archivo no
   *     contiene registros analizables
   * @throws FileNotFoundException si el archivo no existe
   * @throws IOException si ocurre un error de entrada/salida durante la lectura
   */
  public static DatosCsv cargarArchivo(String rutaArchivo)
      throws DatosInvalidosException, IOException {
    ValidadorDatos.validarExtensionCsv(rutaArchivo);

    List<FilaCsv> filasCrudas = new ArrayList<>();
    String delimitador = null;

    try (BufferedReader lector =
        new BufferedReader(new FileReader(rutaArchivo.trim(), StandardCharsets.UTF_8))) {
      String linea;
      int numeroLinea = 0;

      while ((linea = lector.readLine()) != null) {
        numeroLinea++;
        String limpia = limpiarBom(linea).trim();
        if (limpia.isEmpty()) {
          continue;
        }
        if (delimitador == null) {
          delimitador = detectarDelimitador(limpia);
        }
        String[] partes = limpia.split(delimitador, -1);
        List<String> celdas = new ArrayList<>(partes.length);
        for (String parte : partes) {
          celdas.add(parte.trim());
        }
        filasCrudas.add(new FilaCsv(numeroLinea, List.copyOf(celdas)));
      }
    }

    if (filasCrudas.isEmpty()) {
      throw new DatosInvalidosException(
          "El archivo CSV '" + rutaArchivo.trim() + "' está vacío o no contiene registros.");
    }

    FilaCsv primeraFila = filasCrudas.get(0);
    boolean tieneEncabezado = contieneTextoNoNumerico(primeraFila.celdas());
    List<String> encabezados;
    List<FilaCsv> filasDatos;

    if (tieneEncabezado) {
      encabezados = primeraFila.celdas();
      filasDatos = filasCrudas.subList(1, filasCrudas.size());
    } else {
      encabezados = new ArrayList<>(primeraFila.celdas().size());
      for (int i = 1; i <= primeraFila.celdas().size(); i++) {
        encabezados.add("Columna " + i);
      }
      filasDatos = filasCrudas;
    }

    if (filasDatos.isEmpty()) {
      throw new DatosInvalidosException(
          "El archivo CSV '" + rutaArchivo.trim() + "' solo contiene encabezados y ningún dato.");
    }

    return new DatosCsv(rutaArchivo.trim(), List.copyOf(encabezados), List.copyOf(filasDatos));
  }

  /**
   * Indica si una columna del CSV contiene al menos un valor numérico válido.
   *
   * @param csv estructura CSV cargada
   * @param numeroColumna índice de columna (iniciando en 1)
   * @return {@code true} si existe al menos un dato numérico válido en la columna
   */
  public static boolean esColumnaNumerica(DatosCsv csv, int numeroColumna) {
    int indice = numeroColumna - 1;
    if (indice < 0 || indice >= csv.getNumeroColumnas()) {
      return false;
    }
    for (FilaCsv fila : csv.filas()) {
      if (indice < fila.celdas().size() && esNumeroValido(fila.celdas().get(indice))) {
        return true;
      }
    }
    return false;
  }

  /**
   * Extrae y valida los valores numéricos de una columna específica del archivo CSV.
   *
   * @param csv estructura CSV cargada
   * @param numeroColumna número de columna seleccionada (iniciando en 1)
   * @return {@link ResultadoCargaCsv} con los valores válidos y el detalle de registros inválidos
   * @throws DatosInvalidosException si el número de columna está fuera de rango o la columna no
   *     contiene ningún valor numérico analizable
   */
  public static ResultadoCargaCsv extraerColumnaNumerica(DatosCsv csv, int numeroColumna)
      throws DatosInvalidosException {
    if (numeroColumna < 1 || numeroColumna > csv.getNumeroColumnas()) {
      throw new DatosInvalidosException(
          "Número de columna inválido ("
              + numeroColumna
              + "). Debe estar entre 1 y "
              + csv.getNumeroColumnas()
              + ".");
    }

    int indice = numeroColumna - 1;
    String nombreColumna = csv.encabezados().get(indice);
    List<Double> valoresValidos = new ArrayList<>();
    List<String> errores = new ArrayList<>();

    for (FilaCsv fila : csv.filas()) {
      if (indice >= fila.celdas().size()) {
        errores.add(
            "Línea "
                + fila.numeroLinea()
                + ": columna '"
                + nombreColumna
                + "' faltante (la fila solo tiene "
                + fila.celdas().size()
                + " columnas).");
        continue;
      }

      String valorCrudo = fila.celdas().get(indice);
      try {
        valoresValidos.add(ValidadorDatos.parsearNumero(valorCrudo));
      } catch (DatosInvalidosException e) {
        errores.add(
            "Línea "
                + fila.numeroLinea()
                + " (columna '"
                + nombreColumna
                + "'): "
                + e.getMessage());
      }
    }

    if (valoresValidos.isEmpty()) {
      throw new DatosInvalidosException(
          "La columna #"
              + numeroColumna
              + " ('"
              + nombreColumna
              + "') no contiene datos numéricos analizables.");
    }

    return new ResultadoCargaCsv(
        nombreColumna, numeroColumna, List.copyOf(valoresValidos), List.copyOf(errores));
  }

  private static String detectarDelimitador(String linea) {
    int comas = contarCaracter(linea, ',');
    int puntosYComa = contarCaracter(linea, ';');
    return puntosYComa > comas ? ";" : ",";
  }

  private static int contarCaracter(String texto, char objetivo) {
    int cuenta = 0;
    for (int i = 0; i < texto.length(); i++) {
      if (texto.charAt(i) == objetivo) {
        cuenta++;
      }
    }
    return cuenta;
  }

  private static boolean contieneTextoNoNumerico(List<String> celdas) {
    for (String celda : celdas) {
      if (!esNumeroValido(celda)) {
        return true;
      }
    }
    return false;
  }

  private static boolean esNumeroValido(String texto) {
    try {
      ValidadorDatos.parsearNumero(texto);
      return true;
    } catch (DatosInvalidosException e) {
      return false;
    }
  }

  private static String limpiarBom(String linea) {
    if (!linea.isEmpty() && linea.charAt(0) == '\uFEFF') {
      return linea.substring(1);
    }
    return linea;
  }
}
