package com.estadistica.app;

import com.estadistica.exception.DatosInvalidosException;
import com.estadistica.model.DatosCsv;
import com.estadistica.model.ResultadoCargaCsv;
import com.estadistica.model.ResultadoEstadistico;
import com.estadistica.model.SesionAnalisis;
import com.estadistica.model.TipoCalculo;
import com.estadistica.service.LectorCsv;
import com.estadistica.util.ValidadorDatos;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Aplicación de consola interactiva para calcular la desviación estándar (poblacional o muestral)
 * a partir de captura manual por teclado o archivos CSV.
 */
public final class DesviacionEstandarApp {

  private final Scanner entrada;
  private final SesionAnalisis sesion;

  private DesviacionEstandarApp(Scanner entrada) {
    this.entrada = entrada;
    this.sesion = new SesionAnalisis();
  }

  /**
   * Punto de entrada de la aplicación. Si se ejecuta sin argumentos inicia el menú interactivo;
   * opcionalmente acepta {@code <archivo.csv> <numeroColumna> <poblacion|muestra>} para ejecución
   * directa.
   *
   * @param args argumentos opcionales de línea de comandos
   */
  public static void main(String[] args) {
    if (args.length == 3) {
      ejecutarModoDirecto(args[0], args[1], args[2]);
      return;
    }

    try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {
      new DesviacionEstandarApp(scanner).iniciarMenu();
    }
  }

  private static void ejecutarModoDirecto(
      String rutaArchivo, String textoColumna, String textoTipo) {
    SesionAnalisis sesionDirecta = new SesionAnalisis();
    try {
      int numeroColumna = Integer.parseInt(textoColumna.trim());
      TipoCalculo tipo = parsearTipoCalculo(textoTipo);
      DatosCsv csv = LectorCsv.cargarArchivo(rutaArchivo);
      ResultadoCargaCsv carga = LectorCsv.extraerColumnaNumerica(csv, numeroColumna);

      if (carga.tieneErrores()) {
        System.err.println("Advertencias de validación en el CSV:");
        for (String error : carga.errores()) {
          System.err.println("  - " + error);
        }
      }

      sesionDirecta.cargarDesdeCsv(rutaArchivo, carga);
      System.out.println(sesionDirecta.formatearVistaPrevia());
      ResultadoEstadistico resultado = sesionDirecta.calcular(tipo);
      System.out.println(resultado.formatearResumen());
    } catch (NumberFormatException e) {
      System.err.println("Error: el número de columna debe ser un entero válido.");
    } catch (FileNotFoundException e) {
      System.err.println("Error: no se encontró el archivo '" + rutaArchivo + "'.");
    } catch (IOException e) {
      System.err.println("Error de lectura del archivo CSV: " + e.getMessage());
    } catch (DatosInvalidosException e) {
      System.err.println("Error de validación: " + e.getMessage());
    }
  }

  private static TipoCalculo parsearTipoCalculo(String texto) throws DatosInvalidosException {
    String normalizado = texto.trim().toLowerCase();
    if (normalizado.equals("poblacion") || normalizado.equals("población") || normalizado.equals("1")) {
      return TipoCalculo.POBLACION;
    }
    if (normalizado.equals("muestra") || normalizado.equals("2")) {
      return TipoCalculo.MUESTRA;
    }
    throw new DatosInvalidosException(
        "Tipo de cálculo inválido: '" + texto + "'. Use 'poblacion' o 'muestra'.");
  }

  private void iniciarMenu() {
    boolean continuar = true;
    while (continuar) {
      mostrarMenu();
      if (!entrada.hasNextLine()) {
        break;
      }
      String opcion = entrada.nextLine().trim();
      switch (opcion) {
        case "1":
          capturarDatosManualmente();
          break;
        case "2":
          cargarArchivoCsv();
          break;
        case "3":
          System.out.println(sesion.formatearVistaPrevia());
          break;
        case "4":
          ejecutarCalculo();
          break;
        case "5":
          sesion.limpiar();
          System.out.println(
              "Sesión reiniciada: se limpiaron datos, archivo seleccionado y resultados previos.");
          break;
        case "6":
          continuar = false;
          System.out.println("Saliendo de la Calculadora de Desviación Estándar.");
          break;
        default:
          System.out.println("Opción inválida '" + opcion + "'. Seleccione un número del 1 al 6.");
          break;
      }
    }
  }

  private void mostrarMenu() {
    System.out.println();
    System.out.println("==============================================");
    System.out.println("     CALCULADORA DE DESVIACIÓN ESTÁNDAR       ");
    System.out.println("==============================================");
    System.out.println("Estado actual: " + sesion.getOrigen()
        + (sesion.tieneDatos() ? " (" + sesion.getDatos().size() + " datos)" : ""));
    System.out.println("1. Capturar datos manualmente (teclado)");
    System.out.println("2. Cargar archivo CSV y seleccionar columna");
    System.out.println("3. Ver vista previa de los datos");
    System.out.println("4. Calcular desviación estándar (Población / Muestra)");
    System.out.println("5. Limpiar datos y comenzar nuevo cálculo");
    System.out.println("6. Salir");
    System.out.print("Seleccione una opción: ");
  }

  private void capturarDatosManualmente() {
    System.out.println(
        "Ingrese valores numéricos (uno por línea o separados por comas/espacios).");
    System.out.println("Escriba 'fin' para terminar la captura:");

    List<Double> capturados = new ArrayList<>();
    int numeroRegistro = 0;

    while (entrada.hasNextLine()) {
      System.out.print("Dato(s) > ");
      String linea = entrada.nextLine().trim();
      if (linea.equalsIgnoreCase("fin")) {
        break;
      }
      if (linea.isEmpty()) {
        System.out.println("Error: la entrada está vacía. Ingrese un número o escriba 'fin'.");
        continue;
      }

      String[] tokens = linea.split("[,\\s]+");
      for (String token : tokens) {
        if (token.equalsIgnoreCase("fin")) {
          break;
        }
        numeroRegistro++;
        try {
          double valor = ValidadorDatos.parsearNumero(token);
          capturados.add(valor);
        } catch (DatosInvalidosException e) {
          System.out.println("Registro #" + numeroRegistro + " rechazado: " + e.getMessage());
        }
      }
    }

    if (capturados.isEmpty()) {
      System.out.println("No se registraron valores numéricos válidos.");
      return;
    }

    sesion.cargarDesdeManual(capturados);
    System.out.println("Se capturaron " + capturados.size() + " valores válidos correctamente.");
    System.out.println(sesion.formatearVistaPrevia());
  }

  private void cargarArchivoCsv() {
    System.out.print("Ingrese la ruta del archivo .csv: ");
    if (!entrada.hasNextLine()) {
      return;
    }
    String rutaArchivo = entrada.nextLine().trim();

    try {
      DatosCsv csv = LectorCsv.cargarArchivo(rutaArchivo);
      System.out.println("\nColumnas disponibles en '" + csv.rutaArchivo() + "':");
      for (int i = 1; i <= csv.getNumeroColumnas(); i++) {
        boolean numerica = LectorCsv.esColumnaNumerica(csv, i);
        System.out.printf(
            "  %d. %s [%s]%n",
            i, csv.encabezados().get(i - 1), numerica ? "Numérica" : "No numérica");
      }

      System.out.print("Seleccione el número de columna a analizar: ");
      if (!entrada.hasNextLine()) {
        return;
      }
      String seleccion = entrada.nextLine().trim();
      int numeroColumna;
      try {
        numeroColumna = Integer.parseInt(seleccion);
      } catch (NumberFormatException e) {
        System.out.println(
            "Error: '" + seleccion + "' no es un número de columna válido.");
        return;
      }

      ResultadoCargaCsv resultadoCarga = LectorCsv.extraerColumnaNumerica(csv, numeroColumna);
      if (resultadoCarga.tieneErrores()) {
        System.out.println("\nSe detectaron registros inválidos (omitidos del cálculo):");
        for (String error : resultadoCarga.errores()) {
          System.out.println("  - " + error);
        }
      }

      sesion.cargarDesdeCsv(csv.rutaArchivo(), resultadoCarga);
      System.out.println(
          "\nColumna cargada con " + resultadoCarga.valoresValidos().size() + " valores válidos.");
      System.out.println(sesion.formatearVistaPrevia());
    } catch (FileNotFoundException e) {
      System.out.println("Error: no se encontró el archivo '" + rutaArchivo + "'.");
    } catch (IOException e) {
      System.out.println("Error de lectura del archivo CSV: " + e.getMessage());
    } catch (DatosInvalidosException e) {
      System.out.println("Error al procesar CSV: " + e.getMessage());
    }
  }

  private void ejecutarCalculo() {
    if (!sesion.tieneDatos()) {
      System.out.println(
          "Error: no hay datos cargados. Capture valores manualmente (opción 1) "
              + "o cargue un archivo CSV (opción 2).");
      return;
    }

    System.out.println(sesion.formatearVistaPrevia());
    System.out.println("Seleccione el tipo de conjunto de datos:");
    System.out.println("  1. Población (denominador N)");
    System.out.println("  2. Muestra (denominador n - 1)");
    System.out.print("Opción (1 o 2): ");

    if (!entrada.hasNextLine()) {
      return;
    }
    String opcionTipo = entrada.nextLine().trim();
    try {
      TipoCalculo tipo = parsearTipoCalculo(opcionTipo);
      ResultadoEstadistico resultado = sesion.calcular(tipo);
      System.out.println();
      System.out.println(resultado.formatearResumen());
    } catch (DatosInvalidosException e) {
      System.out.println("No fue posible realizar el cálculo: " + e.getMessage());
    }
  }
}
