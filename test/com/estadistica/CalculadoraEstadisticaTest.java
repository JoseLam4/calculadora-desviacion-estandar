package com.estadistica;

import com.estadistica.exception.DatosInvalidosException;
import com.estadistica.model.DatosCsv;
import com.estadistica.model.ResultadoCargaCsv;
import com.estadistica.model.ResultadoEstadistico;
import com.estadistica.model.SesionAnalisis;
import com.estadistica.model.TipoCalculo;
import com.estadistica.service.CalculadoraEstadistica;
import com.estadistica.service.LectorCsv;
import com.estadistica.util.ValidadorDatos;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/**
 * Suite de pruebas unitarias para la Calculadora de Desviación Estándar.
 */
public final class CalculadoraEstadisticaTest {

  private static final double TOLERANCIA = 0.0001;

  private static int ejecutadas = 0;
  private static int fallidas = 0;

  private CalculadoraEstadisticaTest() {
    // Clase de pruebas; no debe instanciarse.
  }

  public static void main(String[] args) throws Exception {
    probarParseoManual();
    probarValidaciones();
    probarCalculoDesviacionYResumen();
    probarCargaYColumnasCsv();
    probarVistaPreviaYReinicioSesion();

    System.out.printf(
        Locale.US,
        "%nResumen de pruebas: %d/%d exitosas.%n",
        ejecutadas - fallidas,
        ejecutadas);
    if (fallidas > 0) {
      System.exit(1);
    }
  }

  private static void probarParseoManual() throws DatosInvalidosException {
    verificarDouble("HU-03: parsear entero", 42.0, ValidadorDatos.parsearNumero(" 42 "));
    verificarDouble(
        "HU-03: parsear decimal negativo", -2.75, ValidadorDatos.parsearNumero("-2.75"));
    verificarExcepcion(
        "HU-03: rechazar entrada no numérica", () -> ValidadorDatos.parsearNumero("abc"));
    verificarExcepcion("HU-04: rechazar entrada vacía", () -> ValidadorDatos.parsearNumero("   "));
  }

  private static void probarValidaciones() {
    verificarExcepcion(
        "HU-04: rechazar lista vacía",
        () -> ValidadorDatos.validarConjunto(List.of(), TipoCalculo.POBLACION));
    verificarExcepcion(
        "HU-04: rechazar muestra con 1 dato",
        () -> ValidadorDatos.validarConjunto(List.of(15.0), TipoCalculo.MUESTRA));
    verificarExcepcion(
        "HU-04: rechazar valor NaN",
        () -> ValidadorDatos.validarConjunto(List.of(10.0, Double.NaN), TipoCalculo.POBLACION));
  }

  private static void probarCalculoDesviacionYResumen() throws DatosInvalidosException {
    List<Double> datos = List.of(10.0, 20.0, 30.0, 40.0, 50.0);

    ResultadoEstadistico poblacion =
        CalculadoraEstadistica.calcular(datos, TipoCalculo.POBLACION);
    verificarEntero("HU-07: observaciones población", 5, poblacion.numeroObservaciones());
    verificarDouble("HU-07: media población", 30.0, poblacion.media());
    verificarDouble(
        "HU-05/HU-06: desviación estándar población (N)",
        14.1421,
        poblacion.desviacionEstandar());

    ResultadoEstadistico muestra = CalculadoraEstadistica.calcular(datos, TipoCalculo.MUESTRA);
    verificarDouble(
        "HU-05/HU-06: desviación estándar muestra (n-1)",
        15.8114,
        muestra.desviacionEstandar());

    ResultadoEstadistico constantes =
        CalculadoraEstadistica.calcular(List.of(5.0, 5.0, 5.0, 5.0), TipoCalculo.MUESTRA);
    verificarDouble("HU-06: valores iguales -> desviación 0", 0.0, constantes.desviacionEstandar());

    ResultadoEstadistico unDatoPoblacion =
        CalculadoraEstadistica.calcular(List.of(42.0), TipoCalculo.POBLACION);
    verificarDouble(
        "HU-06: un solo dato en población -> desviación 0",
        0.0,
        unDatoPoblacion.desviacionEstandar());

    String resumen = muestra.formatearResumen();
    verificarCondicion(
        "HU-07: resumen incluye observaciones, media y desviación",
        resumen.contains("5") && resumen.contains("30.0000") && resumen.contains("15.8114"));
  }

  private static void probarCargaYColumnasCsv() throws DatosInvalidosException, IOException {
    verificarExcepcion(
        "HU-01: rechazar archivo sin extensión .csv",
        () -> LectorCsv.cargarArchivo("datos/archivo.txt"));

    DatosCsv csv = LectorCsv.cargarArchivo("datos/ejemplo_calificaciones.csv");
    verificarEntero("HU-01/HU-02: detecta 4 columnas en CSV", 4, csv.getNumeroColumnas());
    verificarCondicion(
        "HU-02: identifica columna 1 ('Estudiante') como no numérica",
        !LectorCsv.esColumnaNumerica(csv, 1));
    verificarCondicion(
        "HU-02: identifica columna 2 ('Parcial1') como numérica",
        LectorCsv.esColumnaNumerica(csv, 2));

    verificarExcepcion(
        "HU-02: rechazar selección de columna de texto",
        () -> LectorCsv.extraerColumnaNumerica(csv, 1));
    verificarExcepcion(
        "HU-02: rechazar columna fuera de rango",
        () -> LectorCsv.extraerColumnaNumerica(csv, 9));

    ResultadoCargaCsv parcial1 = LectorCsv.extraerColumnaNumerica(csv, 2);
    verificarEntero("HU-01: extrae 6 valores válidos de Parcial1", 6, parcial1.valoresValidos().size());
    verificarCondicion("HU-01: sin errores en Parcial1", !parcial1.tieneErrores());

    ResultadoEstadistico resParcial1 =
        CalculadoraEstadistica.calcular(parcial1.valoresValidos(), TipoCalculo.POBLACION);
    verificarDouble("HU-06: media de Parcial1", 86.6667, resParcial1.media());
    verificarDouble(
        "HU-06: desviación estándar población de Parcial1", 6.2093, resParcial1.desviacionEstandar());

    ResultadoCargaCsv parcial2 = LectorCsv.extraerColumnaNumerica(csv, 3);
    verificarEntero("HU-09: extrae 4 valores válidos de Parcial2", 4, parcial2.valoresValidos().size());
    verificarEntero("HU-09: reporta 2 registros inválidos en Parcial2", 2, parcial2.errores().size());
    verificarCondicion(
        "HU-09: mensaje señala línea 4 y valor 'N/A'",
        parcial2.errores().get(0).contains("Línea 4")
            && parcial2.errores().get(0).contains("N/A"));
    verificarCondicion(
        "HU-09: mensaje señala línea 7 y valor vacío",
        parcial2.errores().get(1).contains("Línea 7")
            && parcial2.errores().get(1).contains("vacío"));
  }

  private static void probarVistaPreviaYReinicioSesion()
      throws DatosInvalidosException, IOException {
    SesionAnalisis sesion = new SesionAnalisis();
    sesion.cargarDesdeManual(List.of(10.0, 20.0, 30.0));
    String vistaManual = sesion.formatearVistaPrevia();
    verificarCondicion(
        "HU-08: vista previa manual muestra origen y valores",
        vistaManual.contains("Captura manual") && vistaManual.contains("[10, 20, 30]"));

    DatosCsv csv = LectorCsv.cargarArchivo("datos/ejemplo_calificaciones.csv");
    ResultadoCargaCsv carga = LectorCsv.extraerColumnaNumerica(csv, 2);
    sesion.cargarDesdeCsv(csv.rutaArchivo(), carga);
    String vistaCsv = sesion.formatearVistaPrevia();
    verificarCondicion(
        "HU-08: vista previa CSV muestra archivo y columna seleccionada",
        vistaCsv.contains("ejemplo_calificaciones.csv") && vistaCsv.contains("Parcial1"));

    sesion.calcular(TipoCalculo.MUESTRA);
    verificarCondicion("HU-10: sesión guarda último resultado antes de limpiar",
        sesion.getUltimoResultado() != null);

    sesion.limpiar();
    verificarCondicion(
        "HU-10: limpiar reinicia datos, archivo, columna y resultado previo",
        !sesion.tieneDatos()
            && sesion.getArchivoCsv() == null
            && sesion.getColumnaSeleccionada() == null
            && sesion.getUltimoResultado() == null);
  }

  private static void verificarDouble(String nombre, double esperado, double obtenido) {
    ejecutadas++;
    if (Math.abs(esperado - obtenido) <= TOLERANCIA) {
      System.out.println("[PASS] " + nombre);
    } else {
      fallidas++;
      System.out.printf(
          Locale.US, "[FAIL] %s | esperado: %.4f, obtenido: %.4f%n", nombre, esperado, obtenido);
    }
  }

  private static void verificarEntero(String nombre, int esperado, int obtenido) {
    ejecutadas++;
    if (esperado == obtenido) {
      System.out.println("[PASS] " + nombre);
    } else {
      fallidas++;
      System.out.printf("[FAIL] %s | esperado: %d, obtenido: %d%n", nombre, esperado, obtenido);
    }
  }

  private static void verificarCondicion(String nombre, boolean condicion) {
    ejecutadas++;
    if (condicion) {
      System.out.println("[PASS] " + nombre);
    } else {
      fallidas++;
      System.out.println("[FAIL] " + nombre);
    }
  }

  @FunctionalInterface
  private interface AccionConExcepcion {
    void ejecutar() throws Exception;
  }

  private static void verificarExcepcion(String nombre, AccionConExcepcion accion) {
    ejecutadas++;
    try {
      accion.ejecutar();
      fallidas++;
      System.out.println("[FAIL] " + nombre + " | no lanzó DatosInvalidosException");
    } catch (DatosInvalidosException e) {
      System.out.println("[PASS] " + nombre);
    } catch (Exception e) {
      fallidas++;
      System.out.println("[FAIL] " + nombre + " | lanzó excepción inesperada: " + e);
    }
  }
}
