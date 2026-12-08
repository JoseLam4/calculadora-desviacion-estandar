package com.estadistica.util;

import com.estadistica.exception.DatosInvalidosException;
import com.estadistica.model.TipoCalculo;
import java.util.List;

/**
 * Utilidad centralizada para validar entradas numéricas, archivos CSV y conjuntos de datos antes
 * de realizar cálculos estadísticos.
 */
public final class ValidadorDatos {

  private static final int MINIMO_POBLACION = 1;
  private static final int MINIMO_MUESTRA = 2;

  private ValidadorDatos() {
    // Clase de utilidad; no debe instanciarse.
  }

  /**
   * Convierte una cadena de texto a un número real finito.
   *
   * @param texto cadena a convertir
   * @return valor numérico parseado
   * @throws DatosInvalidosException si el texto está vacío, no es numérico o no es finito
   */
  public static double parsearNumero(String texto) throws DatosInvalidosException {
    if (texto == null || texto.isBlank()) {
      throw new DatosInvalidosException("El valor está vacío.");
    }
    String limpio = texto.trim();
    try {
      double valor = Double.parseDouble(limpio);
      if (!Double.isFinite(valor)) {
        throw new DatosInvalidosException("El valor '" + limpio + "' no es un número finito.");
      }
      return valor;
    } catch (NumberFormatException e) {
      throw new DatosInvalidosException(
          "El valor '" + limpio + "' no es un número válido.", e);
    }
  }

  /**
   * Valida que un conjunto de datos sea adecuado para calcular la desviación estándar según el
   * tipo de cálculo solicitado.
   *
   * @param datos lista de valores numéricos
   * @param tipo tipo de cálculo (población o muestra)
   * @throws DatosInvalidosException si el conjunto es nulo, vacío, insuficiente o contiene valores
   *     no válidos
   */
  public static void validarConjunto(List<Double> datos, TipoCalculo tipo)
      throws DatosInvalidosException {
    if (tipo == null) {
      throw new DatosInvalidosException("Debe especificar si el cálculo es Población o Muestra.");
    }
    if (datos == null || datos.isEmpty()) {
      throw new DatosInvalidosException(
          "No existen datos cargados o capturados para realizar el cálculo.");
    }

    int minimoRequerido =
        tipo == TipoCalculo.MUESTRA ? MINIMO_MUESTRA : MINIMO_POBLACION;
    if (datos.size() < minimoRequerido) {
      throw new DatosInvalidosException(
          "Conjunto insuficiente para "
              + tipo.getEtiqueta()
              + ": se requieren al menos "
              + minimoRequerido
              + " datos y solo se proporcionaron "
              + datos.size()
              + ".");
    }

    for (int i = 0; i < datos.size(); i++) {
      Double valor = datos.get(i);
      if (valor == null || !Double.isFinite(valor)) {
        throw new DatosInvalidosException(
            "El registro #" + (i + 1) + " contiene un valor numérico inválido.");
      }
    }
  }

  /**
   * Valida que el nombre o ruta de archivo corresponda a un archivo con extensión {@code .csv}.
   *
   * @param rutaArchivo ruta del archivo proporcionada por el usuario
   * @throws DatosInvalidosException si la ruta está vacía o no termina en {@code .csv}
   */
  public static void validarExtensionCsv(String rutaArchivo) throws DatosInvalidosException {
    if (rutaArchivo == null || rutaArchivo.isBlank()) {
      throw new DatosInvalidosException("La ruta del archivo CSV no puede estar vacía.");
    }
    if (!rutaArchivo.trim().toLowerCase().endsWith(".csv")) {
      throw new DatosInvalidosException(
          "El archivo '" + rutaArchivo.trim() + "' debe tener extensión .csv.");
    }
  }
}
