package com.estadistica.model;

import java.util.Locale;

/**
 * Resultado inmutable de un cálculo estadístico de desviación estándar.
 *
 * @param numeroObservaciones cantidad total de observaciones utilizadas
 * @param media media aritmética del conjunto de datos
 * @param desviacionEstandar desviación estándar calculada
 * @param tipoCalculo tipo de cálculo aplicado (población o muestra)
 */
public record ResultadoEstadistico(
    int numeroObservaciones,
    double media,
    double desviacionEstandar,
    TipoCalculo tipoCalculo) {

  /**
   * Genera un resumen textual legible con los estadísticos calculados.
   *
   * @return cadena formateada con observaciones, media y desviación estándar
   */
  public String formatearResumen() {
    String simboloN = tipoCalculo == TipoCalculo.POBLACION ? "N" : "n";
    return String.format(
        Locale.US,
        "==============================================%n"
            + "            RESULTADOS ESTADÍSTICOS           %n"
            + "==============================================%n"
            + "Tipo de cálculo      : %s (denominador %s)%n"
            + "Observaciones (%s)    : %d%n"
            + "Media                : %.4f%n"
            + "Desviación estándar  : %.4f%n"
            + "==============================================",
        tipoCalculo.getEtiqueta(),
        tipoCalculo.getDenominador(),
        simboloN,
        numeroObservaciones,
        media,
        desviacionEstandar);
  }
}
