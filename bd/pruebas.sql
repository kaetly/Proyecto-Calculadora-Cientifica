-- Ejecutar las consultas una por una en DB Browser for SQLite.

-- 1. Catálogo de operaciones.
SELECT id, simbolo, nombre, tipo, lenguaje, aridad
FROM operacion ORDER BY id;

-- 2. Historial completo.
SELECT c.id, o.simbolo AS operacion, c.operando_a, c.operando_b,
       c.resultado, c.exito, c.mensaje_error, c.creado_en
FROM calculo c
JOIN operacion o ON c.operacion_id = o.id
ORDER BY c.creado_en DESC;

-- 3. Solo cálculos fallidos.
SELECT c.id, o.simbolo AS operacion, c.operando_a, c.operando_b,
       c.mensaje_error, c.creado_en
FROM calculo c
JOIN operacion o ON c.operacion_id = o.id
WHERE c.exito = 0
ORDER BY c.creado_en DESC;

-- 4. Cálculos trigonométricos agrupados por lenguaje.
SELECT o.simbolo, o.lenguaje, COUNT(c.id) AS total
FROM operacion o
LEFT JOIN calculo c ON c.operacion_id = o.id
WHERE o.tipo = 'TRIGONOMETRICA'
GROUP BY o.id, o.simbolo, o.lenguaje
ORDER BY o.simbolo;

-- 5. Puntos de las series, incluidos los y NULL.
SELECT s.nombre AS serie, p.x, p.y
FROM serie s
JOIN punto p ON p.serie_id = s.id
ORDER BY s.id, p.x;

-- Conteos de control para los datos de ejemplo.
SELECT COUNT(*) AS total_operaciones FROM operacion; -- esperado: 10
SELECT COUNT(*) AS total_calculos FROM calculo;       -- esperado: 0 inicialmente
SELECT COUNT(*) AS total_series FROM serie;           -- esperado: 0 inicialmente
SELECT COUNT(*) AS total_puntos FROM punto;            -- esperado: 0 inicialmente
