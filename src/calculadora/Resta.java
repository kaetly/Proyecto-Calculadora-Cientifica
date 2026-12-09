package calculadora;

public class Resta extends OperacionBasica {
    public Resta() {
        super("-", "Resta");
    }

    @Override
    public double calcular(double a, double b) {
        return a - b;
    }
}