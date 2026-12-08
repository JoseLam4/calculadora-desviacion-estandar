# Calculadora de Desviación Estándar en Java

**Estudiante:** Tirado Lam José Carlos (Matrícula: 225213509)  
**Curso:** Desarrollo de Sistemas III — Universidad de Sonora

Aplicación en Java desarrollada siguiendo el **Plan de Iteraciones con Extreme Programming (XP)** disponible en [docs/Plan-de-Iteraciones-XP.md](docs/Plan-de-Iteraciones-XP.md). Permite calcular la desviación estándar (poblacional o muestral), media y número de observaciones a partir de captura manual por teclado o archivos `.csv`.

## Historias de usuario implementadas (`HU-01` a `HU-10`)

| Iteración | Historias | Funcionalidades implementadas |
| --- | --- | --- |
| **Iteración 1 (MVP)** | `HU-03`, `HU-04`, `HU-05`, `HU-06`, `HU-07` | Captura manual de valores (enteros/decimales), validación previa de datos, elección de Población ($N$) o Muestra ($n-1$), cálculo de desviación estándar y resumen estadístico ($n$, media y desviación). |
| **Iteración 2** | `HU-01`, `HU-02`, `HU-09` | Carga de archivos `.csv`, listado y selección de columna numérica, y mensajes claros señalando número de línea y valor inválido. |
| **Iteración 3** | `HU-08`, `HU-10` | Vista previa de los datos antes del cálculo (indicando archivo y columna en CSV o valores capturados manualmente) y reinicio limpio de la sesión para múltiples cálculos. |

## Estructura del proyecto

```text
calculadora-desviacion-estandar/
├── datos/
│   └── ejemplo_calificaciones.csv
├── docs/
│   └── Plan-de-Iteraciones-XP.md
├── src/com/estadistica/
│   ├── app/DesviacionEstandarApp.java
│   ├── exception/DatosInvalidosException.java
│   ├── model/
│   │   ├── DatosCsv.java
│   │   ├── ResultadoCargaCsv.java
│   │   ├── ResultadoEstadistico.java
│   │   ├── SesionAnalisis.java
│   │   └── TipoCalculo.java
│   ├── service/
│   │   ├── CalculadoraEstadistica.java
│   │   └── LectorCsv.java
│   └── util/ValidadorDatos.java
└── test/com/estadistica/
    └── CalculadoraEstadisticaTest.java
```

## Compilación y ejecución

### Compilar el proyecto y las pruebas
```bash
javac -encoding UTF-8 -d out src/com/estadistica/exception/*.java src/com/estadistica/model/*.java src/com/estadistica/util/*.java src/com/estadistica/service/*.java src/com/estadistica/app/*.java test/com/estadistica/*.java
```

### Ejecutar las pruebas automatizadas (32 casos)
```bash
java -cp out com.estadistica.CalculadoraEstadisticaTest
```

### Ejecutar la aplicación interactiva (menú completo)
```bash
java -cp out com.estadistica.app.DesviacionEstandarApp
```

### Ejecución directa desde archivo CSV (opcional)
```bash
java -cp out com.estadistica.app.DesviacionEstandarApp datos/ejemplo_calificaciones.csv 2 poblacion
java -cp out com.estadistica.app.DesviacionEstandarApp datos/ejemplo_calificaciones.csv 3 muestra
```
