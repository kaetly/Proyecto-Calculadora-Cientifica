
import os
import sys
import shutil
import subprocess
import ctypes
from pathlib import Path


def alerta(mensaje):
    ctypes.windll.user32.MessageBoxW(
        0, str(mensaje), "Error Calculadora", 0x10
    )


try:
    # 1. Encontrar dónde está ubicado el lanzador
    if getattr(sys, "frozen", False):
        exe_dir = Path(sys.executable).resolve().parent
    else:
        exe_dir = Path(__file__).resolve().parent

    # 2. Si el ejecutable está dentro de dist,
    # la raíz del proyecto es la carpeta anterior.
    if exe_dir.name.lower() == "dist":
        base = exe_dir.parent
    else:
        base = exe_dir

    # 3. Comprobar que existen las carpetas necesarias
    if not (base / "bd").is_dir():
        raise FileNotFoundError(
            "No se encontró la carpeta bd del proyecto."
        )

    if not (base / "python" / "trig.py").is_file():
        raise FileNotFoundError(
            "No se encontró python/trig.py."
        )

    # 4. Buscar el archivo JAR
    jar = exe_dir / "CalculadoraCientifica.jar"

    if not jar.is_file():
        jar = base / "dist" / "CalculadoraCientifica.jar"

    if not jar.is_file():
        raise FileNotFoundError(
            "No se encontró CalculadoraCientifica.jar."
        )

    # 5. Buscar Java en el equipo
    java_exe = shutil.which("java")

    if not java_exe:
        java_home = os.environ.get("JAVA_HOME")

        if java_home:
            candidato = Path(java_home) / "bin" / "java.exe"
            if candidato.is_file():
                java_exe = str(candidato)

    if not java_exe:
        raise FileNotFoundError(
            "No se encontró Java. Instala un JDK 17 o superior."
        )


    # 6. Localizar el controlador JDBC de SQLite
    driver = base / "lib" / "sqlite-jdbc-3.54.1.0.jar"

    if not driver.is_file():
        raise FileNotFoundError(
            "No se encontró el controlador JDBC de SQLite:\n"
            + str(driver)
        )

    # 7. Incluir el programa y el controlador en el classpath
    classpath = os.pathsep.join([
        str(jar),
        str(driver)
    ])

    # 8. Ejecutar Java desde la raíz del proyecto
    subprocess.Popen(
    [
        java_exe,
        "--enable-native-access=ALL-UNNAMED",
        "-cp",
        classpath,
        "calculadora.CalculadoraGUI"
    ],
    cwd=str(base)
    )


except Exception as e:
    alerta("No se pudo iniciar la calculadora:\n" + str(e))
