package com.estadistica.service;

import com.estadistica.exception.DatosInvalidosException;
import com.estadistica.model.ResultadoEstadistico;
import com.estadistica.model.TipoCalculo;
import com.estadistica.util.ValidadorDatos;
import java.util.List;

/**
 * Servicio encargado de calcular la media aritmética y la desviación estándar (poblacional o
 * muestral) de un conjunto de datos previamente validado.
 */
public final class CalculadoraEstadistica {

  private CalculadoraEstadistica() {
    // Clase de utilidad; no debe instanciarse.
  }

  /**
   * Calcula la media aritmética de un conjunto de datos.
   *
   * @param datos lista de valores numéricos
   * @return media aritmética del conjunto
   * @throws DatosInvalidosException si la lista es nula, vacía o contiene valores inválidos
   */
  public static double calcularMedia(List<Double> datos) throws DatosInvalidosException {
    ValidadorDatos.validarConjunto(datos, TipoCalculo.POBLACION);
    double suma = 0.0;
    for (double valor : datos) {
      suma += valor;
    }
    return suma / datos.size();
  }

  /**
   * Calcula la desviación estándar poblacional o muestral de un conjunto de datos.
   *
   * @param datos lista de valores numéricos
   * @param tipo tipo de cálculo ({@link TipoCalculo#POBLACION} usa {@code N};
   *     {@link TipoCalculo#MUESTRA} usa {@code n - 1})
   * @return desviación estándar calculada
   * @throws DatosInvalidosException si los datos no superan la validación previa
   */
  public static double calcularDesviacionEstandar(List<Double> datos, TipoCalculo tipo)
      throws DatosInvalidosException {
    return calcular(datos, tipo).desviacionEstandar();
  }

  /**
   * Valida los datos y calcula el resumen estadístico completo (observaciones, media y desviación
   * estándar).
   *
   * @param datos lista de valores numéricos
   * @param tipo tipo de cálculo ({@link TipoCalculo#POBLACION} o {@link TipoCalculo#MUESTRA})
   * @return instancia de {@link ResultadoEstadistico} con todos los resultados
   * @throws DatosInvalidosException si el conjunto es inválido o insuficiente
   */
  public static ResultadoEstadistico calcular(List<Double> datos, TipoCalculo tipo)
      throws DatosInvalidosException {
    ValidadorDatos.validarConjunto(datos, tipo);

    double media = calcularMedia(datos);
    double sumaCuadrados = 0.0;
    for (double valor : datos) {
      double diferencia = valor - media;
      sumaCuadrados += diferencia * diferencia;
    }

    int denominador = tipo == TipoCalculo.POBLACION ? datos.size() : datos.size() - 1;
    double desviacion = Math.sqrt(sumaCuadrados / denominador);

    return new ResultadoEstadistico(datos.size(), media, desviacion, tipo);
  }
}
