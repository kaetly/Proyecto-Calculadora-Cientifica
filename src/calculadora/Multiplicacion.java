package calculadora;

public class Multiplicacion extends OperacionBasica {
    public Multiplicacion() {
        super("*", "Multiplicación");
    }

    @Override
    public double calcular(double a, double b) {
        return a * b;
    }
}