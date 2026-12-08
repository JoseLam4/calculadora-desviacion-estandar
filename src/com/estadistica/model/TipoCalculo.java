package com.estadistica.model;

/**
 * Indica si el cálculo de la desviación estándar corresponde a una población completa o a una
 * muestra estadística.
 */
public enum TipoCalculo {

  /** Población completa: utiliza denominador {@code N}. */
  POBLACION("Población", "N"),

  /** Muestra estadística: utiliza denominador {@code n - 1}. */
  MUESTRA("Muestra", "n - 1");

  private final String etiqueta;
  private final String denominador;

  TipoCalculo(String etiqueta, String denominador) {
    this.etiqueta = etiqueta;
    this.denominador = denominador;
  }

  /**
   * Retorna el nombre legible del tipo de cálculo.
   *
   * @return etiqueta descriptiva ("Población" o "Muestra")
   */
  public String getEtiqueta() {
    return etiqueta;
  }

  /**
   * Retorna la representación textual del denominador utilizado en la fórmula.
   *
   * @return {@code "N"} o {@code "n - 1"}
   */
  public String getDenominador() {
    return denominador;
  }
}
