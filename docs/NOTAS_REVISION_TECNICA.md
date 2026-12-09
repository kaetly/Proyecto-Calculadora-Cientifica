# Notas de revisión técnica de la integración

Estas notas registran hallazgos al revisar los archivos del ZIP. No se han modificado las clases Java originales; los puntos siguientes son recomendaciones o límites que conviene resolver antes de presentar el sistema como completamente terminado.

## Elementos presentes

- El código Java compila con `javac` usando el JAR JDBC incluido.
- El esquema y los datos de ejemplo se ejecutan en SQLite.
- Se comprobó el registro y consulta de una suma mediante el menú Java y el DAO.
- `trig.py` contiene funciones trigonométricas y un modo de salida de puntos para series.
- `graficar.py` consulta puntos de SQLite y genera una gráfica.

## Pendientes y riesgos detectados

1. **Operación desconocida:** `Calculadora.ejecutar` construye un `ResultadoCalculo` con `op == null` y luego llama al DAO. `CalculoDAO.guardar` intenta usar `resultado.getOperacion().getSimbolo()`. En ese caso puede producirse un `NullPointerException` y no guardarse el intento fallido. Se requiere decidir cómo registrar operaciones no reconocidas (por ejemplo, guardar el símbolo solicitado sin FK o usar una operación genérica).
2. **Modo angular:** las clases trigonométricas invocan Python con `"grados"` fijo. Aunque el script acepta grados y radianes, el flujo actual del menú no ofrece selección de modo angular ni pasa ese modo a las clases, salvo un método sobrecargado en `Seno` que no se utiliza desde `Calculadora`.
3. **Series:** `trig.py` puede emitir puntos en modo `serie`, y `graficar.py` puede dibujar puntos ya guardados, pero no se encontró código Java/DAO que inserte la serie y sus puntos en las tablas `serie` y `punto`.
4. **Script de gráficas:** requiere instalar Matplotlib (`python -m pip install matplotlib`).
5. **Rutas y entorno:** las invocaciones Java usan el comando `python` y rutas relativas como `python/trig.py`. La aplicación debe iniciarse desde la raíz del repositorio y el comando `python` debe estar disponible en PATH. En algunos Windows el ejecutable puede llamarse `py` o `python3`; habría que ajustar el `ProcessBuilder` según el equipo.
6. **Base de datos:** `PRAGMA foreign_keys = ON` se configura por conexión SQLite. La conexión que inserta o modifica datos debe activar las claves foráneas en esa conexión; conviene comprobarlo desde JDBC también.
7. **Archivo de base:** el ZIP recibido incluía `bd/calculadora.db` vacío (0 bytes). En esta entrega se generó una base de ejemplo ejecutando `create_schema.sql` y `seed.sql`; no contiene datos reales de uso, solo registros de demostración.

## Pruebas realizadas al preparar esta entrega

- Compilación de los archivos Java con el JAR JDBC incluido: correcta.
- Creación de tablas y carga de `seed.sql`: correcta.
- Consultas de validación: correctas.
- Ejecución de una suma desde el menú y consulta del historial: correcta.
- La prueba de llamada Java→Python trigonométrico no se considera validada en este entorno porque el intérprete Python disponible presentó un error de inicialización ajeno al código del proyecto. Debe repetirse en el computador del equipo.
