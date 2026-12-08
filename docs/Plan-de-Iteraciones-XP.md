# Plan de Iteraciones con Extreme Programming (XP) — Calculadora de Desviación Estándar en Java

## Resumen general del plan de iteraciones (Release Plan)

Para desarrollar el programa en Java que calcula la desviación estándar a partir de captura por teclado o archivos CSV, las **10 historias de usuario (`HU-01` a `HU-10`)** se organizan en **3 iteraciones de una semana cada una**, priorizando en la **Iteración 1 (primera versión / MVP)** el núcleo de captura manual, validación, selección de población o muestra, cálculo matemático y presentación de resultados estadísticos.

| Iteración | Duración | Fechas | Historias incluidas | Esfuerzo | Objetivo de la versión |
| --- | --- | --- | --- | ---: | --- |
| **Iteración 1 (v1.0 — MVP)** | 1 semana | 8 dic 2026 – 14 dic 2026 | `HU-03`, `HU-04`, `HU-05`, `HU-06`, `HU-07` | 12 pts | Entregar una primera versión funcional que capture datos por teclado, los valide, permita elegir población o muestra, calcule la desviación estándar y muestre $n$, media y desviación. |
| **Iteración 2 (v1.1)** | 1 semana | 15 dic 2026 – 21 dic 2026 | `HU-01`, `HU-02`, `HU-09` | 8 pts | Incorporar carga de archivos `.csv`, selección de columna numérica y mensajes de error detallados con número de registro y valor inválido. |
| **Iteración 3 (v1.2)** | 1 semana | 22 dic 2026 – 28 dic 2026 | `HU-08`, `HU-10` | 5 pts | Agregar vista previa de datos (CSV y captura manual), reinicio limpio de sesión para múltiples análisis y cierre del proyecto. |
| **Total** | **3 semanas** | **8 dic – 28 dic 2026** | **10 historias** | **25 pts** | **Aplicación completa validada con pruebas automatizadas.** |

A continuación se presenta la **Planeación detallada de la Iteración 1 (Primera versión)** utilizando la plantilla oficial de XP.

---

# Plantilla para la Planeación de una Iteración con Extreme Programming (XP)

## 1. Datos generales de la iteración

**Proyecto:** Calculadora de Desviación Estándar en Java (`calculadora-desviacion-estandar`)

**Equipo:** Desarrollo de Sistemas III — Equipo XP

**Número de iteración:** Iteración 1 (Primera versión / MVP)

**Fecha de inicio:** 8 de diciembre de 2026

**Fecha de término:** 14 de diciembre de 2026

**Duración de la iteración:** 1 semana (5 días hábiles de desarrollo + revisión y retrospectiva)

**Cliente / Product Owner:** Docente René Francisco Navarro Hernandez

**Integrantes del equipo:**

| Integrante | Rol o responsabilidad principal |
| --- | --- |
| Tirado Lam José Carlos (225213509) | Desarrollador XP (Driver / Navigator), diseño de pruebas TDD e integración en GitHub |
| *[Integrante 2 — completar si aplica]* | Desarrollador XP (Driver / Navigator), validación y revisión de código |
| *[Integrante 3 — completar si aplica]* | Desarrollador XP (Driver / Navigator), pruebas de aceptación y documentación |

---

## 2. Objetivo de la iteración

**Objetivo:**

Entregar una primera versión funcional y ejecutable en Java que permita al usuario capturar manualmente un conjunto de $N$ valores numéricos, validar la integridad de los datos antes del cálculo, elegir entre desviación estándar poblacional ($N$) o muestral ($n - 1$), calcular el resultado con precisión verificada mediante pruebas automatizadas y visualizar el número de observaciones, la media y la desviación estándar.

---

## 3. Situación actual del proyecto

### Funcionalidades disponibles al inicio de la iteración

- Proyecto nuevo desde cero (sin código productivo previo).
- Entorno de desarrollo configurado con Java JDK 17+ y Git/GitHub.
- Backlog inicial definido con 10 historias de usuario (`HU-01` a `HU-10`) y criterios de aceptación principales.

### Problemas o restricciones conocidas

- Tiempo acotado a iteraciones de 1 semana; no es viable implementar las 10 historias en la primera iteración sin comprometer calidad y pruebas.
- En el cálculo de desviación estándar muestral ($n - 1$), un conjunto con menos de 2 datos provocaría división entre cero, por lo que debe validarse estrictamente antes de calcular.
- La configuración regional del sistema operativo puede formatear decimales con coma o punto; el programa debe aceptar y formatear decimales de manera consistente (`Locale.US`).

### Deuda técnica identificada

- Ninguna al inicio del proyecto (repositorio nuevo). Se buscará mantenerla en cero mediante TDD, estándares de codificación (Google Java Style Guide) y refactorización continua.

---

# 4. Historias de usuario candidatas

| ID | Historia de usuario | Prioridad | Estimación (pts) | Dependencias |
| --- | --- | --- | ---: | --- |
| HU-01 | Como usuario, quiero cargar un archivo CSV que contenga un conjunto de datos numéricos, para calcular su desviación estándar sin capturar los valores manualmente. | Alta | 3 | HU-04 |
| HU-02 | Como usuario, quiero seleccionar la columna del archivo CSV que contiene los datos a analizar, para calcular la desviación estándar únicamente sobre la variable de interés. | Alta | 3 | HU-01 |
| HU-03 | Como usuario, quiero introducir manualmente un conjunto de valores numéricos, para calcular la desviación estándar cuando no disponga de un archivo CSV. | Alta | 2 | Ninguna |
| HU-04 | Como usuario, quiero que el sistema valide los datos antes de realizar el cálculo, para evitar resultados incorrectos. | Alta | 3 | Ninguna |
| HU-05 | Como usuario, quiero indicar si los datos representan una población o una muestra, para que el sistema aplique la fórmula correcta de desviación estándar. | Alta | 2 | Ninguna |
| HU-06 | Como usuario, quiero calcular la desviación estándar del conjunto de datos seleccionado, para conocer el grado de dispersión de los valores respecto a su media. | Alta | 3 | HU-04, HU-05 |
| HU-07 | Como usuario, quiero visualizar la media y el número de observaciones utilizadas junto con la desviación estándar, para interpretar mejor el resultado. | Alta | 2 | HU-06 |
| HU-08 | Como usuario, quiero ver los datos que serán utilizados antes del cálculo, para verificar que el conjunto seleccionado o capturado es correcto. | Media | 3 | HU-01, HU-03 |
| HU-09 | Como usuario, quiero recibir mensajes claros cuando existan datos inválidos, para poder corregirlos antes de realizar el cálculo. | Media | 2 | HU-04 |
| HU-10 | Como usuario, quiero limpiar los datos actuales y comenzar un nuevo cálculo, para analizar diferentes conjuntos de datos durante una misma sesión. | Baja | 2 | HU-03, HU-06 |

---

# 5. Selección de historias para la iteración

| ID | Historia | Prioridad | Estimación (pts) | Seleccionada |
| --- | --- | --- | ---: | :---: |
| HU-03 | Captura manual de valores numéricos por teclado | Alta | 2 | ☑ |
| HU-04 | Validación de datos antes del cálculo | Alta | 3 | ☑ |
| HU-05 | Selección de tipo de datos: Población ($N$) o Muestra ($n-1$) | Alta | 2 | ☑ |
| HU-06 | Cálculo de la desviación estándar | Alta | 3 | ☑ |
| HU-07 | Visualización de número de observaciones, media y desviación estándar | Alta | 2 | ☑ |
| HU-01 | Carga de archivo CSV | Alta | 3 | ☐ *(Iteración 2)* |
| HU-02 | Selección de columna en archivo CSV | Alta | 3 | ☐ *(Iteración 2)* |
| HU-09 | Mensajes detallados de error con registro/valor | Media | 2 | ☐ *(Iteración 2)* |
| HU-08 | Vista previa de los datos antes del cálculo | Media | 3 | ☐ *(Iteración 3)* |
| HU-10 | Limpiar datos y reiniciar cálculo en la misma sesión | Baja | 2 | ☐ *(Iteración 3)* |

### Capacidad estimada del equipo

**Capacidad disponible:** 12 puntos de historia (1 semana de trabajo con TDD, Pair Programming y revisión de código).

**Esfuerzo total comprometido:** 12 puntos de historia (5 historias prioritarias).

¿El trabajo comprometido corresponde razonablemente con la capacidad del equipo?

☑ Sí  
☐ No

**Justificación:**

Las 5 historias seleccionadas (`HU-03`, `HU-04`, `HU-05`, `HU-06` y `HU-07`) conforman un **Producto Mínimo Viable (MVP)** completo y verificable al cierre de la semana 1: el usuario puede ingresar datos por teclado, el sistema valida los valores, permite seleccionar población o muestra, ejecuta el cálculo matemático exacto y entrega los estadísticos clave ($n$, media y desviación estándar). Dejar la lectura y selección de columnas CSV (`HU-01`, `HU-02`) para la Iteración 2 reduce el riesgo técnico inicial y permite reutilizar directamente el motor de validación y cálculo ya probado.

---

# 6. Detalle de historias de usuario

## Historia HU-03

### Historia

**Como** usuario,

**quiero** introducir manualmente un conjunto de valores numéricos,

**para** calcular la desviación estándar cuando no disponga de un archivo CSV.

### Criterios de aceptación

1. El sistema debe permitir introducir múltiples valores numéricos a través del teclado.
2. Debe aceptar tanto números enteros como decimales (positivos, negativos y cero).
3. Debe rechazar entradas no numéricas solicitando nuevamente o informando el error sin terminar abruptamente.
4. Debe ofrecer un mecanismo claro para indicar que el usuario terminó de capturar los datos (por ejemplo, comando `fin` o línea de término).

### Casos de prueba iniciales

| Caso | Entrada / Condición | Resultado esperado |
| --- | --- | --- |
| CP-01 | Valores enteros: `10`, `20`, `30`, `40`, `50`, `fin` | Se registran 5 valores en orden: `[10.0, 20.0, 30.0, 40.0, 50.0]` |
| CP-02 | Valores decimales y negativos: `-2.5`, `0`, `4.75`, `fin` | Se registran 3 valores: `[-2.5, 0.0, 4.75]` |
| CP-03 | Entrada no numérica `abc` entre valores válidos `10`, `abc`, `20`, `fin` | Se rechaza `abc` con aviso y se conservan `[10.0, 20.0]` |

### Tareas técnicas

| ID | Tarea | Responsable / Pareja | Estado |
| --- | --- | --- | --- |
| T-01 | Diseñar interfaz `FuenteDatos` o método de lectura manual con `Scanner` | Pareja 1 | Pendiente |
| T-02 | Implementar conversión segura con `Double.parseDouble` y manejo de `NumberFormatException` | Pareja 1 | Pendiente |
| T-03 | Escribir pruebas unitarias para parseo de enteros, decimales y texto inválido | Pareja 1 | Pendiente |

### Consideraciones técnicas

Desacoplar el parseo de cadenas del flujo interactivo `System.in` para facilitar pruebas automatizadas sin depender de entrada manual por consola.

---

## Historia HU-04

### Historia

**Como** usuario,

**quiero** que el sistema valide los datos antes de realizar el cálculo,

**para** evitar resultados incorrectos.

### Criterios de aceptación

1. Debe detectar entradas o conjuntos vacíos.
2. Debe detectar valores no numéricos, `NaN` o infinitos.
3. Debe detectar conjuntos insuficientes (menos de 1 dato para población o menos de 2 datos para muestra).
4. Debe informar claramente los errores encontrados e impedir que el cálculo se ejecute con datos inválidos.

### Casos de prueba iniciales

| Caso | Entrada / Condición | Resultado esperado |
| --- | --- | --- |
| CP-01 | Lista vacía `[]` | Lanza excepción / error indicando que no existen datos para calcular |
| CP-02 | Un solo dato `[15.0]` con tipo `MUESTRA` | Lanza excepción indicando que se requieren al menos 2 datos para muestra |
| CP-03 | Cadena vacía `""` o texto `"xyz"` | Se detecta como valor inválido antes de llegar al cálculo |

### Tareas técnicas

| ID | Tarea | Responsable / Pareja | Estado |
| --- | --- | --- | --- |
| T-01 | Crear clase `ValidadorDatos` y excepciones específicas (`DatosInsuficientesException`) | Pareja 1 | Pendiente |
| T-02 | Implementar reglas de validación para vacíos, no finitos y tamaño mínimo según tipo | Pareja 1 | Pendiente |
| T-03 | Implementar pruebas unitarias TDD para cada regla y casos frontera | Pareja 1 | Pendiente |

### Consideraciones técnicas

Centralizar las validaciones en `com.estadistica.util.ValidadorDatos` para reutilizarlas exactamente igual cuando se incorporen archivos CSV en la Iteración 2.

---

## Historia HU-05

### Historia

**Como** usuario,

**quiero** indicar si los datos representan una población o una muestra,

**para** que el sistema aplique la fórmula correcta de desviación estándar.

### Criterios de aceptación

1. El sistema debe ofrecer de forma explícita las opciones **“Población”** y **“Muestra”**.
2. Debe utilizar el denominador $N$ cuando se seleccione “Población”.
3. Debe utilizar el denominador $n - 1$ cuando se seleccione “Muestra”.
4. Debe rechazar opciones inválidas y solicitar una selección válida.

### Casos de prueba iniciales

| Caso | Entrada / Condición | Resultado esperado |
| --- | --- | --- |
| CP-01 | Selección `1` (Población) con `[10, 20, 30, 40, 50]` | Aplica denominador $N = 5$ → resultado `14.1421` |
| CP-02 | Selección `2` (Muestra) con `[10, 20, 30, 40, 50]` | Aplica denominador $n - 1 = 4$ → resultado `15.8114` |
| CP-03 | Selección inválida `"3"` o `"x"` | Muestra error y solicita elegir entre Población o Muestra |

### Tareas técnicas

| ID | Tarea | Responsable / Pareja | Estado |
| --- | --- | --- | --- |
| T-01 | Crear enumeración `TipoCalculo { POBLACION, MUESTRA }` | Pareja 1 | Pendiente |
| T-02 | Integrar selección de `TipoCalculo` en el menú interactivo de consola | Pareja 1 | Pendiente |
| T-03 | Verificar comportamiento con pruebas unitarias para ambos tipos | Pareja 1 | Pendiente |

### Consideraciones técnicas

Usar un `enum` (`TipoCalculo`) en lugar de cadenas o booleanos sueltos para evitar ambigüedad y errores de escritura.

---

## Historia HU-06

### Historia

**Como** usuario,

**quiero** calcular la desviación estándar del conjunto de datos seleccionado,

**para** conocer el grado de dispersión de los valores respecto a su media.

### Criterios de aceptación

1. Al solicitar el cálculo debe mostrar un resultado numérico correcto con precisión de doble precisión (`double`).
2. El cálculo debe realizarse únicamente después de superar la validación de datos (`HU-04`).
3. Para un conjunto de valores idénticos debe retornar `0.0`.
4. Debe aplicar correctamente $\sigma = \sqrt{\frac{\sum (x_i - \mu)^2}{N}}$ para población y $s = \sqrt{\frac{\sum (x_i - \bar{x})^2}{n - 1}}$ para muestra.

### Casos de prueba iniciales

| Caso | Entrada / Condición | Resultado esperado |
| --- | --- | --- |
| CP-01 | `[10, 20, 30, 40, 50]`, `POBLACION` | `14.1421` (tolerancia `±0.0001`) |
| CP-02 | `[10, 20, 30, 40, 50]`, `MUESTRA` | `15.8114` (tolerancia `±0.0001`) |
| CP-03 | `[5, 5, 5, 5]`, `POBLACION` y `MUESTRA` | `0.0000` |
| CP-04 | `[42.0]`, `POBLACION` | `0.0000` |

### Tareas técnicas

| ID | Tarea | Responsable / Pareja | Estado |
| --- | --- | --- | --- |
| T-01 | Implementar `CalculadoraEstadistica.calcularMedia(List<Double>)` | Pareja 1 | Pendiente |
| T-02 | Implementar `CalculadoraEstadistica.calcularDesviacionEstandar(List<Double>, TipoCalculo)` | Pareja 1 | Pendiente |
| T-03 | Validar precisión y casos frontera mediante suite TDD | Pareja 1 | Pendiente |

### Consideraciones técnicas

Usar la fórmula centrada en la media $\sum (x_i - \bar{x})^2$ para mayor estabilidad numérica frente a errores de cancelación con números grandes.

---

## Historia HU-07

### Historia

**Como** usuario,

**quiero** visualizar la media y el número de observaciones utilizadas junto con la desviación estándar,

**para** interpretar mejor el resultado.

### Criterios de aceptación

1. La salida debe mostrar al menos: número de observaciones ($n$), media aritmética y desviación estándar.
2. Debe indicar claramente si la desviación corresponde a Población ($N$) o Muestra ($n - 1$).
3. Los resultados numéricos deben mostrarse con formato legible (4 decimales con punto decimal).

### Casos de prueba iniciales

| Caso | Entrada / Condición | Resultado esperado |
| --- | --- | --- |
| CP-01 | `[10, 20, 30, 40, 50]`, `POBLACION` | Muestra `Observaciones (N): 5`, `Media: 30.0000`, `Desviación estándar (Población): 14.1421` |
| CP-02 | `[10, 20, 30, 40, 50]`, `MUESTRA` | Muestra `Observaciones (n): 5`, `Media: 30.0000`, `Desviación estándar (Muestra): 15.8114` |
| CP-03 | `[2.5, 3.5, 4.5]`, `MUESTRA` | Muestra `Observaciones (n): 3`, `Media: 3.5000`, `Desviación estándar (Muestra): 1.0000` |

### Tareas técnicas

| ID | Tarea | Responsable / Pareja | Estado |
| --- | --- | --- | --- |
| T-01 | Crear registro inmutable `ResultadoEstadistico(int cantidad, double media, double desviacion, TipoCalculo tipo)` | Pareja 1 | Pendiente |
| T-02 | Implementar formateo de salida con `Locale.US` y 4 decimales | Pareja 1 | Pendiente |
| T-03 | Verificar el texto de salida mediante pruebas unitarias | Pareja 1 | Pendiente |

### Consideraciones técnicas

Encapsular el resultado en un `record` de Java (`ResultadoEstadistico`) facilita probar los valores y desacoplar el cálculo de la presentación en consola.

---

# 7. Planeación de Test-Driven Development (TDD)

| Historia | Prueba | Comportamiento esperado | Estado |
| --- | --- | --- | --- |
| HU-03 | `parsearValoresValidosYDecimales` | Convierte enteros, negativos y decimales en `List<Double>` sin pérdida | ☐ RED ☐ GREEN ☐ REFACTOR |
| HU-03 | `rechazarEntradaNoNumerica` | Lanza `NumberFormatException` ante cadenas como `"abc"` | ☐ RED ☐ GREEN ☐ REFACTOR |
| HU-04 | `validarConjuntoVacio` | Lanza `DatosInsuficientesException` si la lista está vacía | ☐ RED ☐ GREEN ☐ REFACTOR |
| HU-04 | `validarMuestraConUnSoloDato` | Lanza `DatosInsuficientesException` si $n < 2$ en modo `MUESTRA` | ☐ RED ☐ GREEN ☐ REFACTOR |
| HU-05 / HU-06 | `calcularDesviacionPoblacion` | Retorna `14.1421` para `[10, 20, 30, 40, 50]` con `POBLACION` | ☐ RED ☐ GREEN ☐ REFACTOR |
| HU-05 / HU-06 | `calcularDesviacionMuestra` | Retorna `15.8114` para `[10, 20, 30, 40, 50]` con `MUESTRA` | ☐ RED ☐ GREEN ☐ REFACTOR |
| HU-06 | `calcularDesviacionValoresIguales` | Retorna `0.0` para `[5, 5, 5, 5]` | ☐ RED ☐ GREEN ☐ REFACTOR |
| HU-07 | `generarResumenEstadistico` | Incluye `n`, `media`, `desviación` y tipo de cálculo correctamente formateados | ☐ RED ☐ GREEN ☐ REFACTOR |

### Ciclo esperado

**RED → GREEN → REFACTOR**

**RED:** escribir una prueba que inicialmente falle.

**GREEN:** implementar el código mínimo necesario para hacer pasar la prueba.

**REFACTOR:** mejorar el diseño del código sin modificar su comportamiento.

---

# 8. Planeación de Pair Programming

| Pareja | Driver | Navigator | Historia / tarea |
| --- | --- | --- | --- |
| 1 | Tirado Lam José Carlos | *[Integrante 2]* | `HU-04`, `HU-05`, `HU-06` (Validación y motor de cálculo) |
| 2 | *[Integrante 2]* | Tirado Lam José Carlos | `HU-03`, `HU-07` (Captura manual y presentación de resultados) |

### Frecuencia de cambio de roles

Cada **25** minutos (o al concluir cada ciclo RED → GREEN → REFACTOR).

### Frecuencia de rotación de parejas

Cada **1** día (al finalizar el bloque de trabajo diario, si el equipo cuenta con 3 o más integrantes).

---

# 9. Estándares de codificación

Durante la iteración el equipo utilizará los siguientes estándares (basados en **Google Java Style Guide**):

☑ Convenciones de nomenclatura (`UpperCamelCase` para clases, `lowerCamelCase` para métodos/variables, `UPPER_SNAKE_CASE` para constantes)

☑ Formato e indentación uniforme (2 espacios, máximo 100 caracteres por línea, llaves K&R)

☑ Métodos con una responsabilidad claramente definida

☑ Evitar duplicación

☑ Uso de constantes para valores significativos

☑ Manejo adecuado de excepciones (excepciones específicas, nunca capturar `Throwable`, `try-with-resources`)

☑ Documentación mediante Javadoc cuando corresponda (clases y métodos públicos con `@param`, `@return`, `@throws`)

☑ Pruebas automatizadas

☑ Estándar de commits

### Reglas adicionales

1. Organizar el código en paquetes claros: `com.estadistica.model`, `com.estadistica.service`, `com.estadistica.util`, `com.estadistica.app`.
2. Usar `Locale.US` en todo formateo numérico para garantizar consistencia del separador decimal.
3. No subir archivos compilados (`.class`, `out/`, `.idea/`) configurando `.gitignore` desde el primer commit.

---

# 10. Estrategia de control de versiones

**Repositorio:** `https://github.com/JoseLam4/calculadora-desviacion-estandar` *(por crear al iniciar la Iteración 1)*

**Rama principal:** `main` (siempre compilable y con pruebas en verde)

### Convención para ramas

- `feature/hu03-captura-manual`
- `feature/hu04-validacion-datos`
- `feature/hu05-hu06-calculo-desviacion`
- `feature/hu07-visualizacion-resultados`
- `fix/nombre-error`

### Convención para mensajes de commit

Los commits deberán:

- representar cambios pequeños y coherentes;
- utilizar mensajes descriptivos e imperativos;
- evitar mezclar funcionalidades no relacionadas.

Ejemplos:
- `TDD Red: agregar pruebas de desviación estándar poblacional y muestral`
- `TDD Green: implementar cálculo de media y desviación estándar`
- `TDD Refactor: extraer validación de tamaño mínimo a ValidadorDatos`

---

# 11. Integración continua

Antes de integrar cambios en `main` deberá verificarse:

☑ El proyecto compila correctamente (`javac -encoding UTF-8`).

☑ Todas las pruebas automatizadas pasan al 100%.

☑ No se introducen errores conocidos.

☑ El código cumple los estándares establecidos (Google Java Style Guide y `javadoc` sin advertencias).

☑ Se realizó revisión de código (mediante Pair Programming o Pull Request).

☑ La nueva funcionalidad satisface sus criterios de aceptación.

### Frecuencia de integración

Múltiples veces al día: al completar cada tarea o historia con sus pruebas en verde (al menos 1 integración diaria a `main`).

---

# 12. Refactoring previsto

| Componente | Problema identificado | Refactoring propuesto | Prioridad |
| --- | --- | --- | --- |
| `CalculadoraEstadistica` | Posible acoplamiento entre validación y fórmula matemática tras la fase Green | Extraer validaciones a `ValidadorDatos` y devolver un `record ResultadoEstadistico` | Alta |
| `LectorTeclado` | Entrada interactiva mezclada con lógica de parseo numérico | Separar parseo de líneas en método puro para facilitar pruebas y futura integración con CSV (`HU-01`) | Alta |
| `ConsolaApp` | Lógica de menú extensa en `main` | Dividir en métodos cortos por responsabilidad (`capturarDatos`, `seleccionarTipoCalculo`, `mostrarResultado`) | Media |

La refactorización deberá realizarse manteniendo exitosas las pruebas automatizadas.

---

# 13. Riesgos de la iteración

| Riesgo | Probabilidad | Impacto | Acción preventiva |
| --- | --- | --- | --- |
| Confusión entre fórmula poblacional ($N$) y muestral ($n - 1$) | Media | Alto | Definir casos de prueba con resultados verificados antes de codificar (`HU-05`, `HU-06`) |
| División entre cero al calcular desviación muestral con $n = 1$ | Media | Alto | Validar explícitamente $n \ge 2$ para `MUESTRA` en `HU-04` antes de calcular |
| Incompatibilidad de separador decimal por idioma del sistema operativo | Alta | Medio | Forzar `Locale.US` en formateo y documentar formato de entrada |
| Sobrecarga de trabajo si se intenta adelantar carga de CSV en la Semana 1 | Media | Alto | Respetar estrictamente el alcance comprometido (12 pts) y dejar CSV para la Iteración 2 |

---

# 14. Seguimiento diario

*(Plan de trabajo sugerido para los 5 días hábiles; las columnas de problemas y avance real se completan durante la ejecución de la iteración.)*

| Día | Trabajo planificado / realizado | Problemas encontrados | Próximo trabajo |
| --- | --- | --- | --- |
| 1 (8 dic) | Crear repositorio, estructura de paquetes, `.gitignore` y TDD de `HU-04` (validación) | *Pendiente de ejecución* | Pruebas y lógica de `HU-05` y `HU-06` |
| 2 (9 dic) | Implementar `HU-05` (`TipoCalculo`) y `HU-06` (cálculo de media y desviación con TDD) | *Pendiente de ejecución* | Refactorización del motor y comienzo de `HU-03` |
| 3 (10 dic) | Implementar `HU-03` (captura manual de datos) y pruebas de entradas inválidas | *Pendiente de ejecución* | Implementar `HU-07` (resumen estadístico) |
| 4 (11 dic) | Implementar `HU-07` (`ResultadoEstadistico` y salida en consola) e integración completa | *Pendiente de ejecución* | Pruebas integrales, Javadoc y revisión de estándares |
| 5 (12–14 dic) | Revisión con el cliente, verificación de criterios de aceptación y retrospectiva | *Pendiente de ejecución* | Inicio de Iteración 2 (`HU-01`, `HU-02`, `HU-09`) |

---

# 15. Cambios solicitados durante la iteración

*(Registro preparado para documentar cualquier cambio que solicite el cliente durante la semana.)*

| Fecha | Cambio solicitado | Historia afectada | Decisión |
| --- | --- | --- | --- |
| *Sin cambios al inicio* | — | — | — |

### Decisiones posibles

- Incorporar en la iteración actual.
- Intercambiar por otra historia.
- Posponer para la siguiente iteración.
- Rechazar por no aportar valor suficiente.

---

# 16. Criterios de finalización de una historia

Una historia podrá considerarse terminada (*Definition of Done*) cuando:

☑ Cumple todos los criterios de aceptación.

☑ Las pruebas automatizadas son satisfactorias.

☑ Se realizó refactoring cuando fue necesario.

☑ El código cumple los estándares acordados.

☑ El código fue integrado en la rama correspondiente (`main`).

☑ No existen errores conocidos críticos.

☑ El cliente o responsable funcional acepta el resultado.

---

# 17. Resultado de la iteración

*(Se completará al cierre de la Iteración 1 — 14 de diciembre de 2026.)*

## Historias terminadas

| Historia | Estado | Resultado |
| --- | --- | --- |
| *Por registrar al cierre* | — | — |

## Historias no terminadas

| Historia | Avance | Razón | Acción siguiente |
| --- | ---: | --- | --- |
| *Por registrar al cierre* | 0% | — | — |

---

# 18. Retroalimentación del cliente

*(Se completará tras la demostración de la v1.0 el 14 de diciembre de 2026.)*

**Funcionalidades presentadas:** *Pendiente de demostración (`HU-03`, `HU-04`, `HU-05`, `HU-06`, `HU-07`).*

**Comentarios del cliente:** *Pendiente.*

**Cambios solicitados:** *Pendiente.*

---

# 19. Métricas de la iteración

| Métrica | Meta / Comprometido | Resultado real *(al cierre)* |
| --- | ---: | ---: |
| Historias comprometidas | 5 | *Pendiente* |
| Historias terminadas | 5 | *Pendiente* |
| Puntos comprometidos | 12 | *Pendiente* |
| Puntos completados | 12 | *Pendiente* |
| Pruebas automatizadas | ≥ 8 | *Pendiente* |
| Pruebas exitosas | 100% | *Pendiente* |
| Defectos encontrados | — | *Pendiente* |
| Defectos corregidos | — | *Pendiente* |
| Commits realizados | ≥ 10 | *Pendiente* |
| Integraciones realizadas | ≥ 5 | *Pendiente* |

---

# 20. Retrospectiva

*(Se completará al finalizar la Iteración 1.)*

## ¿Qué funcionó bien?
1. *Pendiente de cierre de iteración.*

## ¿Qué problemas encontramos?
1. *Pendiente de cierre de iteración.*

## ¿Qué debemos mejorar en la siguiente iteración?
1. *Pendiente de cierre de iteración.*

## Acción de mejora prioritaria
*Por definir en retrospectiva de cierre.*

**Responsable:** Tirado Lam José Carlos

---

# 21. Planeación preliminar de las siguientes iteraciones

### Iteración 2 (Semana 2: 15 dic 2026 – 21 dic 2026) — Carga CSV y mensajes detallados (8 pts)

| ID | Historia | Prioridad | Estimación |
| --- | --- | --- | ---: |
| HU-01 | Carga de archivo `.csv` con lectura de datos numéricos y aviso si no puede procesarse | Alta | 3 pts |
| HU-02 | Selección de columna del CSV mostrando columnas disponibles y validando datos analizables | Alta | 3 pts |
| HU-09 | Mensajes claros ante datos inválidos señalando problema, valor y registro incorrecto | Media | 2 pts |

### Iteración 3 (Semana 3: 22 dic 2026 – 28 dic 2026) — Usabilidad y sesiones múltiples (5 pts)

| ID | Historia | Prioridad | Estimación |
| --- | --- | --- | ---: |
| HU-08 | Vista previa de los datos antes del cálculo (indicando columna en CSV o valores en captura manual) | Media | 3 pts |
| HU-10 | Opción para limpiar datos actuales, archivo seleccionado y resultados previos en una misma sesión | Baja | 2 pts |

### Deuda técnica pendiente
Ninguna al momento de la planeación; se revisará tras la Iteración 1 si el lector de consola requiere adaptaciones para integrarse limpiamente con el lector CSV bajo una abstracción común.

### Nuevas necesidades identificadas
Validar con el cliente durante la revisión de la Iteración 1 el delimitador esperado para los archivos CSV (coma, punto y coma) y si los archivos siempre incluyen encabezados en la primera fila, con el fin de refinar `HU-01` y `HU-02` antes de iniciar la Semana 2.

---

# Lista de verificación XP de la iteración

Prácticas de XP planificadas para aplicarse en la Iteración 1:

☑ Planning Game / planeación mediante historias

☑ User Stories

☑ Small Releases (entregas semanales: v1.0, v1.1, v1.2)

☑ Pair Programming

☑ Test-Driven Development

☑ Refactoring

☑ Simple Design

☑ Continuous Integration

☑ Collective Code Ownership

☑ Coding Standards

☑ Retroalimentación frecuente del cliente

### Reflexión final

**¿De qué manera las prácticas de XP ayudaron al equipo a responder a cambios y mantener la calidad del software durante esta iteración?**

*Planificación inicial:* Estructurar el proyecto en iteraciones cortas de una semana permite entregar valor desde la primera versión (v1.0 con las 5 historias de mayor prioridad) sin esperar a terminar toda la funcionalidad CSV ni las mejoras de usabilidad. Combinar *User Stories* pequeñas, *TDD*, *Simple Design* y *Refactoring* asegura que el núcleo estadístico quede validado desde el primer día y listo para extenderse en las Iteraciones 2 y 3 con bajo riesgo de regresión. *(Se complementará con los resultados reales al finalizar la Iteración 1.)*
