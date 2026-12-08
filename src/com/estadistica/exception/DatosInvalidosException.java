package com.estadistica.exception;

/**
 * Excepción verificada (checked) lanzada cuando el conjunto de datos no cumple las condiciones
 * necesarias para realizar un cálculo estadístico válido.
 */
public class DatosInvalidosException extends Exception {

  /**
   * Crea la excepción con un mensaje descriptivo del error de validación.
   *
   * @param mensaje descripción del problema detectado
   */
  public DatosInvalidosException(String mensaje) {
    super(mensaje);
  }

  /**
   * Crea la excepción con un mensaje descriptivo y la causa original.
   *
   * @param mensaje descripción del problema detectado
   * @param causa excepción original que causó el error
   */
  public DatosInvalidosException(String mensaje, Throwable causa) {
    super(mensaje, causa);
  }
}
