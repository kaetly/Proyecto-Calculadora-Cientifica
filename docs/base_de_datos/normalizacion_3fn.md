# Justificación de normalización

La propuesta de normalización del esquema se puede explicar así:

1. **Primera Forma Normal (1FN):** cada columna almacena un valor por fila; por ejemplo, los operandos se guardan en columnas separadas (`operando_a` y `operando_b`) y no como una lista dentro de una celda.
2. **Segunda Forma Normal (2FN):** las tablas usan claves primarias simples (`id`), por lo que no hay dependencias parciales respecto de una clave primaria compuesta.
3. **Tercera Forma Normal (3FN):** los datos descriptivos de la operación se mantienen en `operacion`, mientras que `calculo` y `serie` guardan una FK. Así se evita repetir nombre, tipo y lenguaje de la operación en cada registro.

La justificación es consistente con la estructura observada. Una demostración formal completa debe acompañarse de las dependencias funcionales que el equipo asuma para cada entidad.
