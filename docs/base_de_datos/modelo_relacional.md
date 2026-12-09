# Modelo relacional — esquema actual

- `operacion` (**id**, simbolo UNIQUE, nombre, tipo, lenguaje, aridad)
- `calculo` (**id**, operacion_id FK, operando_a, operando_b, modo_angulo, resultado, exito, mensaje_error, creado_en)
- `serie` (**id**, nombre, operacion_id FK, x_min, x_max, paso, modo_angulo, creado_en)
- `punto` (**id**, serie_id FK, x, y)

## Relaciones y cardinalidades

- `operacion` 1:N `calculo`: una operación puede aparecer en muchos registros de historial.
- `operacion` 1:N `serie`: una operación puede ser graficada en distintas series.
- `serie` 1:N `punto`: una serie agrupa los puntos que se dibujan.

## Restricciones relevantes

- `operacion.simbolo` es único.
- `tipo` solo admite `BASICA` o `TRIGONOMETRICA`.
- `lenguaje` solo admite `JAVA` o `PYTHON`.
- `aridad` solo admite 1 o 2.
- `calculo.exito` solo admite 0 o 1.
- El CHECK de `calculo` mantiene coherencia entre `resultado`, `mensaje_error` y `exito`.
- `serie.x_min` debe ser menor que `serie.x_max`; `paso` debe ser positivo.
- `punto.y` permite NULL para representar discontinuidades.
- La FK de `punto` usa `ON DELETE CASCADE`.

Este modelo se transcribió del archivo `bd/create_schema.sql` incluido en el progreso del equipo.
