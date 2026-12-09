package calculadora.excepciones;

public class DivisionPorCeroException extends CalculadoraException {
    public DivisionPorCeroException() {
        super("Error: División por cero");
    }
}