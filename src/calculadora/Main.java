package calculadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Ruta de la base de datos (ajusta si es necesario)
        String rutaDB = "bd/calculadora.db";

        Calculadora calc = new Calculadora(rutaDB);
        Scanner sc = new Scanner(System.in);

        int opcion;
        do {
            System.out.println("\n========== CALCULADORA CIENTÍFICA ==========");
            System.out.println("1.  Suma (+)");
            System.out.println("2.  Resta (-)");
            System.out.println("3.  Multiplicación (*)");
            System.out.println("4.  División (/)");
            System.out.println("5.  Seno (sin)");
            System.out.println("6.  Coseno (cos)");
            System.out.println("7.  Tangente (tan)");
            System.out.println("8.  Arcoseno (asin)");
            System.out.println("9.  Arcocoseno (acos)");
            System.out.println("10. Arcotangente (atan)");
            System.out.println("11. Ver historial");
            System.out.println("12. Listar operaciones");
            System.out.println("0.  Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();

            try {
                switch (opcion) {
                    case 1, 2, 3, 4 -> {
                        System.out.print("Primer número: ");
                        double a = sc.nextDouble();
                        System.out.print("Segundo número: ");
                        double b = sc.nextDouble();

                        String simbolo = switch (opcion) {
                            case 1 -> "+";
                            case 2 -> "-";
                            case 3 -> "*";
                            case 4 -> "/";
                            default -> "";
                        };

                        ResultadoCalculo res = calc.ejecutar(simbolo, a, b, null);
                        mostrarResultado(res);
                    }
                    case 5, 6, 7, 8, 9, 10 -> {
                        System.out.print("Valor: ");
                        double valor = sc.nextDouble();

                        String simbolo = switch (opcion) {
                            case 5 -> "sin";
                            case 6 -> "cos";
                            case 7 -> "tan";
                            case 8 -> "asin";
                            case 9 -> "acos";
                            case 10 -> "atan";
                            default -> "";
                        };

                        ResultadoCalculo res = calc.ejecutar(simbolo, valor, null, "grados");
                        mostrarResultado(res);
                    }
                    case 11 -> calc.mostrarHistorial();
                    case 12 -> calc.listarOperaciones();
                    case 0 -> System.out.println("¡Hasta luego!");
                    default -> System.out.println("Opción no válida");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);

        sc.close();
    }

    private static void mostrarResultado(ResultadoCalculo res) {
        if (res.isExito()) {
            System.out.println("✅ Resultado: " + res.getValor());
        } else {
            System.out.println("❌ Error: " + res.getMensajeError());
        }
    }
}