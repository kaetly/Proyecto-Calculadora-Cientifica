package calculadora;

public class Suma extends OperacionBasica {
    public Suma() {
        super("+", "Suma");
    }

    @Override
    public double calcular(double a, double b) {
        return a + b;
    }
}