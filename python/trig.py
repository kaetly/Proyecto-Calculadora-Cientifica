import sys
import math

def limpiar(valor):
    if abs(valor) < 1e-12:
        return 0.0
    return valor

def calcular(fn, valor, modo="grados"):
    try:
        if modo == "grados":
            rad = math.radians(valor)
        else:
            rad = valor

        if fn == "sin":
            return limpiar(math.sin(rad))
        elif fn == "cos":
            return limpiar(math.cos(rad))
        elif fn == "tan":
            if modo == "grados":
                ang = abs(valor) % 180
                if abs(ang - 90) < 1e-8:
                    return None
            return limpiar(math.tan(rad))
        elif fn == "asin":
            if valor < -1 or valor > 1:
                return None
            res = math.asin(valor)
            return math.degrees(res) if modo == "grados" else res
        elif fn == "acos":
            if valor < -1 or valor > 1:
                return None
            res = math.acos(valor)
            return math.degrees(res) if modo == "grados" else res
        elif fn == "atan":
            res = math.atan(valor)
            return math.degrees(res) if modo == "grados" else res
        else:
            return None
    except:
        return None

def main():
    if len(sys.argv) < 3:
        print("ERROR;Faltan argumentos")
        return

    if sys.argv[1] == "serie":
        fn = sys.argv[2]
        xmin = float(sys.argv[3])
        xmax = float(sys.argv[4])
        paso = float(sys.argv[5])
        modo = "grados"
        if len(sys.argv) > 6 and sys.argv[6] == "--modo":
            modo = sys.argv[7]

        x = xmin
        while x <= xmax + 1e-9:
            y = calcular(fn, x, modo)
            if y is None:
                print(f"{x};")
            else:
                print(f"{x};{y}")
            x += paso
    else:
        fn = sys.argv[1]
        valor = float(sys.argv[2])
        modo = "grados"
        if len(sys.argv) > 3 and sys.argv[3] == "--modo":
            modo = sys.argv[4]

        resultado = calcular(fn, valor, modo)
        if resultado is None:
            print("ERROR;Dominio inválido o función no definida")
        else:
            print(f"OK;{resultado}")

if __name__ == "__main__":
    main()