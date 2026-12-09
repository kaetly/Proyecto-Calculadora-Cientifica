# Requisitos y entidades — esquema que usa el proyecto

## `operacion`

Catálogo de operaciones. Almacena `simbolo`, `nombre`, `tipo`, `lenguaje` y `aridad`. El catálogo permite asociar cada cálculo con una operación y registrar si se ejecuta en Java o Python.

## `calculo`

Historial de intentos. Registra la operación, los operandos, el modo angular, el resultado, el indicador de éxito, el mensaje de error y la fecha. La restricción CHECK exige resultado sin error para los exitosos y error sin resultado para los fallidos.

## `serie`

Guarda la definición de una serie: nombre, operación asociada, límites del intervalo, paso, modo angular y fecha de creación.

## `punto`

Guarda las coordenadas `x` e `y` de una serie. `y` admite NULL para representar puntos donde la función no está definida. Cada punto se relaciona con una serie mediante `serie_id`; al eliminar una serie, sus puntos se eliminan en cascada.
