package com.estadistica.model;

import java.util.List;

/**
 * Resultado de extraer y validar los valores numéricos de una columna específica de un archivo CSV.
 *
 * @param nombreColumna nombre de la columna seleccionada
 * @param numeroColumna índice de columna (iniciando en 1)
 * @param valoresValidos valores numéricos válidos extraídos en orden
 * @param errores mensajes detallados de registros inválidos detectados (número de línea y valor)
 */
public record ResultadoCargaCsv(
    String nombreColumna,
    int numeroColumna,
    List<Double> valoresValidos,
    List<String> errores) {

  /**
   * Indica si se detectaron registros inválidos durante la extracción de la columna.
   *
   * @return {@code true} si existe al menos un error registrado
   */
  public boolean tieneErrores() {
    return !errores.isEmpty();
  }
}
