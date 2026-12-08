package com.estadistica.model;

import com.estadistica.exception.DatosInvalidosException;
import com.estadistica.service.CalculadoraEstadistica;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * Mantiene el estado de una sesión de análisis estadístico, permitiendo cargar datos desde teclado
 * o CSV, consultar una vista previa antes del cálculo y reiniciar la sesión para nuevos análisis.
 */
public class SesionAnalisis {

  private static final int MAXIMO_VISTA_PREVIA = 20;

  private final List<Double> datos = new ArrayList<>();
  private String origen = "Ninguno";
  private String archivoCsv = null;
  private String columnaSeleccionada = null;
  private ResultadoEstadistico ultimoResultado = null;

  /**
   * Crea una sesión vacía lista para capturar o cargar datos.
   */
  public SesionAnalisis() {}

  /**
   * Registra un conjunto de datos capturados manualmente por teclado, reemplazando datos previos.
   *
   * @param valores lista de valores numéricos capturados
   */
  public void cargarDesdeManual(List<Double> valores) {
    limpiar();
    datos.addAll(valores);
    origen = "Captura manual";
  }

  /**
   * Registra los valores válidos extraídos de una columna de un archivo CSV.
   *
   * @param rutaArchivo ruta del archivo CSV seleccionado
   * @param resultado resultado de la extracción de columna
   */
  public void cargarDesdeCsv(String rutaArchivo, ResultadoCargaCsv resultado) {
    limpiar();
    datos.addAll(resultado.valoresValidos());
    origen = "Archivo CSV";
    archivoCsv = rutaArchivo;
    columnaSeleccionada =
        "Columna " + resultado.numeroColumna() + " (" + resultado.nombreColumna() + ")";
  }

  /**
   * Ejecuta la validación y el cálculo de desviación estándar sobre los datos actuales.
   *
   * @param tipo tipo de cálculo (población o muestra)
   * @return resultado estadístico calculado
   * @throws DatosInvalidosException si no hay datos suficientes o válidos
   */
  public ResultadoEstadistico calcular(TipoCalculo tipo) throws DatosInvalidosException {
    ultimoResultado = CalculadoraEstadistica.calcular(datos, tipo);
    return ultimoResultado;
  }

  /**
   * Limpia los datos actuales, el archivo seleccionado, la columna y el último resultado para
   * comenzar un nuevo cálculo en la misma sesión.
   */
  public void limpiar() {
    datos.clear();
    origen = "Ninguno";
    archivoCsv = null;
    columnaSeleccionada = null;
    ultimoResultado = null;
  }

  /**
   * Indica si la sesión tiene al menos un dato cargado o capturado.
   *
   * @return {@code true} si hay datos disponibles
   */
  public boolean tieneDatos() {
    return !datos.isEmpty();
  }

  /**
   * Retorna una vista inmutable de los datos actuales.
   *
   * @return lista inmutable de valores numéricos
   */
  public List<Double> getDatos() {
    return Collections.unmodifiableList(datos);
  }

  /**
   * Retorna la descripción del origen actual de los datos.
   *
   * @return {@code "Captura manual"}, {@code "Archivo CSV"} o {@code "Ninguno"}
   */
  public String getOrigen() {
    return origen;
  }

  /**
   * Retorna la ruta del archivo CSV actualmente cargado, o {@code null} si no aplica.
   *
   * @return ruta del archivo CSV o {@code null}
   */
  public String getArchivoCsv() {
    return archivoCsv;
  }

  /**
   * Retorna la descripción de la columna seleccionada del CSV, o {@code null} si no aplica.
   *
   * @return columna seleccionada o {@code null}
   */
  public String getColumnaSeleccionada() {
    return columnaSeleccionada;
  }

  /**
   * Retorna el último resultado calculado en la sesión, o {@code null} si aún no se calcula.
   *
   * @return último {@link ResultadoEstadistico} o {@code null}
   */
  public ResultadoEstadistico getUltimoResultado() {
    return ultimoResultado;
  }

  /**
   * Genera una vista previa legible de los datos que serán utilizados antes del cálculo.
   *
   * @return texto con el origen, archivo/columna (en CSV), cantidad y valores registrados
   */
  public String formatearVistaPrevia() {
    if (datos.isEmpty()) {
      return "No hay datos cargados o capturados actualmente.";
    }

    StringBuilder sb = new StringBuilder();
    sb.append("----------------------------------------------\n");
    sb.append("            VISTA PREVIA DE DATOS             \n");
    sb.append("----------------------------------------------\n");
    sb.append("Origen               : ").append(origen).append('\n');
    if (archivoCsv != null) {
      sb.append("Archivo CSV          : ").append(archivoCsv).append('\n');
      sb.append("Columna seleccionada : ").append(columnaSeleccionada).append('\n');
    }
    sb.append("Total de registros   : ").append(datos.size()).append('\n');
    sb.append("Valores              : [");

    int limite = Math.min(datos.size(), MAXIMO_VISTA_PREVIA);
    for (int i = 0; i < limite; i++) {
      if (i > 0) {
        sb.append(", ");
      }
      sb.append(String.format(Locale.US, "%s", formatearNumero(datos.get(i))));
    }
    if (datos.size() > MAXIMO_VISTA_PREVIA) {
      sb.append(", ... (+").append(datos.size() - MAXIMO_VISTA_PREVIA).append(" más)");
    }
    sb.append("]\n");
    sb.append("----------------------------------------------");
    return sb.toString();
  }

  private static String formatearNumero(double valor) {
    if (valor == Math.rint(valor)) {
      return String.format(Locale.US, "%.0f", valor);
    }
    return String.format(Locale.US, "%.4f", valor).replaceAll("0+$", "").replaceAll("\\.$", "");
  }
}
