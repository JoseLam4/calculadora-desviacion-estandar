package com.estadistica.model;

import java.util.List;

/**
 * Representa el contenido estructurado de un archivo CSV cargado en memoria.
 *
 * @param rutaArchivo ruta del archivo CSV cargado
 * @param encabezados nombres de las columnas disponibles
 * @param filas lista de filas de datos junto con su número de línea original
 */
public record DatosCsv(String rutaArchivo, List<String> encabezados, List<FilaCsv> filas) {

  /**
   * Representa una fila individual dentro del archivo CSV.
   *
   * @param numeroLinea número de línea en el archivo original (iniciando en 1)
   * @param celdas valores de texto de cada columna en la fila
   */
  public record FilaCsv(int numeroLinea, List<String> celdas) {}

  /**
   * Retorna la cantidad total de columnas detectadas en el archivo CSV.
   *
   * @return número de columnas
   */
  public int getNumeroColumnas() {
    return encabezados.size();
  }
}
