# Proyecto Integrado: Calculadora Científica

**Java · Python · SQLite**

## 1. Descripción del proyecto

La Calculadora Científica es una aplicación de escritorio desarrollada como proyecto académico, que integra diferentes tecnologías para realizar operaciones matemáticas y gestionar un historial de cálculos.

El sistema utiliza Java como tecnología principal para la interfaz gráfica y la lógica de la aplicación, Python para funcionalidades matemáticas complementarias y SQLite para almacenar la información y conservar el historial de operaciones.

El proyecto integra los avances realizados en programación y bases de datos.

## 2. Funcionalidades

La versión actual del proyecto cuenta con:

- Interfaz gráfica desarrollada en Java.
- Ejecución de operaciones matemáticas desde la aplicación.
- Integración con Python para funcionalidades trigonométricas.
- Conexión con SQLite mediante JDBC.
- Registro y consulta del historial de cálculos.
- Persistencia de los registros después de cerrar la aplicación.
- Lanzador ejecutable para Windows.
- Detección de las rutas del proyecto para facilitar su ejecución desde diferentes ubicaciones.

## 3. Tecnologías utilizadas

| Tecnología | Utilización |
|---|---|
| Java | Interfaz gráfica y lógica principal. |
| Python | Funcionalidades matemáticas complementarias. |
| SQLite | Almacenamiento de datos e historial. |
| SQLite JDBC | Conexión entre Java y SQLite. |
| PyInstaller | Generación del lanzador ejecutable. |
| Matplotlib | Generación de gráficas mediante Python. |

## 4. Estructura del proyecto

```text
Proyecto-Calculadora-Cientifica/
│
├── bd/
│   ├── calculadora.db
│   ├── create_schema.sql
│   └── seed.sql
│
├── bin/
│   └── Clases compiladas
│
├── dist/
│   ├── lanzador_calc.exe
│   └── CalculadoraCientifica.jar
│
├── docs/
│   ├── arquitectura/
│   └── base_de_datos/
│
├── lib/
│   └── sqlite-jdbc-3.54.1.0.jar
│
├── python/
│   ├── trig.py
│   └── graficar.py
│
├── src/
│   └── calculadora/
│       └── Código fuente Java
│
├── lanzador_calc.py
├── lanzador_calc.spec
├── requirements.txt
└── README.md
```

## 5. Requisitos de ejecución

Para ejecutar la aplicación se requiere:

- Windows.
- Java instalado y disponible desde la consola mediante el comando `java`.
- Python 3 instalado para las funcionalidades que ejecutan scripts Python.
- Matplotlib para utilizar el script de generación de gráficas.

Para instalar Matplotlib:

```bash
python -m pip install matplotlib
```

La biblioteca SQLite JDBC ya se encuentra incluida en la carpeta `lib`.

## 6. Cómo ejecutar la aplicación

La versión distribuida incluye un lanzador ejecutable para Windows.

Pasos:

1. Descargar el repositorio o su versión comprimida.
2. Extraer todos los archivos en una carpeta.
3. Mantener la estructura original de directorios.
4. Entrar en la carpeta `dist`.
5. Ejecutar `lanzador_calc.exe`.
6. Esperar a que se abra la interfaz gráfica.

El lanzador localiza los archivos necesarios para iniciar la aplicación Java y establecer la conexión con SQLite.

**Importante:** No se debe mover el ejecutable fuera de la estructura del proyecto, ya que necesita acceder a las carpetas y dependencias incluidas.

## 7. Base de datos

El proyecto utiliza SQLite como sistema de almacenamiento.

El archivo principal se encuentra en:

```text
bd/calculadora.db
```

La conexión desde Java se realiza mediante SQLite JDBC.

La base de datos permite almacenar y consultar el historial de cálculos, conservando los registros después de cerrar la aplicación.

También se incluyen scripts SQL para la creación de la estructura y la inserción de datos iniciales:

- `create_schema.sql`: creación de las tablas.
- `seed.sql`: inserción de datos iniciales.

**Advertencia:** El script `create_schema.sql` elimina y vuelve a crear las tablas. No debe ejecutarse sobre una base de datos que contenga información que se desee conservar.

### Independencia de los historiales

Cada copia del proyecto utiliza su propio archivo de base de datos.

Se comprobó que, al ejecutar la aplicación desde otra ubicación, los historiales permanecen independientes y no se mezclan entre las distintas copias.

## 8. Código fuente y documentación

El repositorio contiene los archivos necesarios para consultar el desarrollo del proyecto:

- `src/`: código fuente Java.
- `python/`: scripts Python.
- `bd/`: base de datos y scripts SQL.
- `lib/`: bibliotecas externas.
- `docs/`: documentación técnica.

La documentación incluye materiales relacionados con:

- Arquitectura del sistema.
- Diagrama de componentes.
- Requisitos y entidades.
- Diagrama entidad-relación.
- Modelo relacional.
- Normalización de la base de datos.

## 9. Estado actual del proyecto

La versión actual cuenta con una interfaz gráfica funcional, conexión con SQLite, almacenamiento del historial y un lanzador ejecutable para Windows.

Se realizó una prueba de ejecución desde una ubicación diferente a la original, verificando que la aplicación inicia correctamente y que las copias mantienen historiales independientes.

El repositorio reúne el código fuente, los recursos de ejecución, las dependencias y la documentación académica del proyecto.

---

**Proyecto académico integrado: Java + Python + SQLite.**