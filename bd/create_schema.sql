PRAGMA foreign_keys = ON;

DROP TABLE IF EXISTS punto;
DROP TABLE IF EXISTS serie;
DROP TABLE IF EXISTS calculo;
DROP TABLE IF EXISTS operacion;

CREATE TABLE operacion (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    simbolo     TEXT NOT NULL UNIQUE,
    nombre      TEXT NOT NULL,
    tipo        TEXT NOT NULL CHECK (tipo IN ('BASICA', 'TRIGONOMETRICA')),
    lenguaje    TEXT NOT NULL CHECK (lenguaje IN ('JAVA', 'PYTHON')),
    aridad      INTEGER NOT NULL CHECK (aridad IN (1, 2))
);

CREATE TABLE calculo (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    operacion_id    INTEGER NOT NULL REFERENCES operacion(id),
    operando_a      REAL,
    operando_b      REAL,
    modo_angulo     TEXT CHECK (modo_angulo IN ('grados', 'radianes') OR modo_angulo IS NULL),
    resultado       REAL,
    exito           INTEGER NOT NULL CHECK (exito IN (0, 1)),
    mensaje_error   TEXT,
    creado_en       TEXT NOT NULL DEFAULT (datetime('now', 'localtime')),
    CHECK (
        (exito = 1 AND resultado IS NOT NULL AND mensaje_error IS NULL) OR
        (exito = 0 AND resultado IS NULL AND mensaje_error IS NOT NULL)
    )
);

CREATE TABLE serie (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre          TEXT NOT NULL,
    operacion_id    INTEGER NOT NULL REFERENCES operacion(id),
    x_min           REAL NOT NULL,
    x_max           REAL NOT NULL,
    paso            REAL NOT NULL CHECK (paso > 0),
    modo_angulo     TEXT NOT NULL CHECK (modo_angulo IN ('grados', 'radianes')),
    creado_en       TEXT NOT NULL DEFAULT (datetime('now', 'localtime')),
    CHECK (x_min < x_max)
);

CREATE TABLE punto (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    serie_id    INTEGER NOT NULL REFERENCES serie(id) ON DELETE CASCADE,
    x           REAL NOT NULL,
    y           REAL
);

CREATE INDEX idx_calculo_operacion ON calculo(operacion_id);
CREATE INDEX idx_calculo_exito ON calculo(exito);
CREATE INDEX idx_calculo_fecha ON calculo(creado_en);
CREATE INDEX idx_punto_serie ON punto(serie_id);