# Arquitectura del sistema — basada en el progreso actual

## 1. Vista general

El proyecto implementa una calculadora científica de consola que combina Java, Python y SQLite. Java contiene el menú, la coordinación de operaciones, las clases de dominio y el acceso al historial. Python resuelve las funciones trigonométricas y dispone de un script separado para graficar puntos almacenados en SQLite.

## 2. Componentes observados en el código

| Componente | Archivos | Responsabilidad observada |
|---|---|---|
| Interfaz de consola | `src/calculadora/Main.java` | Menú, lectura de opciones y presentación de resultados |
| Coordinador | `src/calculadora/Calculadora.java` | Registro de operaciones, ejecución y envío al DAO |
| Contrato de operación | `Operacion.java` | Define símbolo, nombre, aridad y métodos de cálculo |
| Operaciones básicas | `Suma.java`, `Resta.java`, `Multiplicacion.java`, `Division.java` | Ejecutan operaciones aritméticas en Java |
| Operaciones trigonométricas | `Seno.java`, `Coseno.java`, `Tangente.java`, `Arcoseno.java`, `Arcocoseno.java`, `Arcotangente.java` | Invocan el script Python mediante `ProcessBuilder` |
| Excepciones | `src/calculadora/excepciones/` | Representan errores de cálculo |
| Persistencia | `src/calculadora/dao/CalculoDAO.java` | Guarda y consulta historial usando JDBC |
| Cálculos trigonométricos | `python/trig.py` | Calcula funciones y puede producir puntos para una serie |
| Gráficas | `python/graficar.py` | Consulta `punto` en SQLite y genera una imagen |
| Base de datos | `bd/create_schema.sql`, `bd/seed.sql` | Define y carga el modelo SQLite |

## 3. Flujo de un cálculo

1. `Main` solicita la operación y los valores.
2. `Calculadora` busca la operación en el mapa de operaciones registradas.
3. La operación concreta calcula en Java o invoca Python.
4. Se construye un `ResultadoCalculo` con éxito o mensaje de error.
5. `CalculoDAO` inserta el intento en `calculo`.
6. `Main` muestra el resultado o el mensaje de error.

## 4. Flujo de gráficas previsto por los scripts actuales

1. `python/trig.py` admite un modo `serie` que imprime pares `x;y` (y vacío cuando la función no está definida).
2. El esquema de SQLite dispone de las tablas `serie` y `punto`.
3. `python/graficar.py` consulta los puntos de una serie y guarda una imagen.

**Límite actual:** en los archivos Java entregados no se encontró un servicio o DAO que conecte el modo `serie` de `trig.py` con la inserción de filas en `serie` y `punto`. Por tanto, la ruta completa de creación y guardado de series aún debe integrarse o demostrarse por separado.

## 5. Diagrama de componentes

El archivo `diagrama_componentes.mmd` representa la arquitectura observada y diferencia las conexiones implementadas de la parte de series que todavía requiere integración.
