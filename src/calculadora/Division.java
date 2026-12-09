package calculadora;

import calculadora.excepciones.DivisionPorCeroException;

public class Division extends OperacionBasica {
    public Division() {
        super("/", "División");
    }

    @Override
    public double calcular(double a, double b) throws DivisionPorCeroException {
        if (b == 0) {
            throw new DivisionPorCeroException();
        }
        return a / b;
    }
}