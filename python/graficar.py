import sys
import sqlite3
import matplotlib.pyplot as plt

def main():
    if len(sys.argv) != 4:
        print('Uso: python graficar.py <ruta_db> <serie_id> <salida.png>')
        sys.exit(1)

    db_path = sys.argv[1]
    serie_id = int(sys.argv[2])
    salida = sys.argv[3]

    conn = sqlite3.connect(db_path)
    cursor = conn.cursor()
    cursor.execute('SELECT x, y FROM punto WHERE serie_id = ? ORDER BY x', (serie_id,))
    puntos = cursor.fetchall()
    conn.close()

    xs = [p[0] for p in puntos]
    ys = [p[1] if p[1] is not None else float('nan') for p in puntos]

    plt.figure(figsize=(10, 5))
    plt.plot(xs, ys, marker='o', markersize=3)
    plt.title(f'Serie ID: {serie_id}')
    plt.xlabel('x')
    plt.ylabel('y')
    plt.grid(True)
    plt.tight_layout()
    plt.savefig(salida)
    plt.close()
    print(f'Gráfica guardada en: {salida}')

if __name__ == '__main__':
    main()
