package calculadora.excepciones;

public class OperacionInexistenteException extends CalculadoraException {
    public OperacionInexistenteException(String mensaje) {
        super(mensaje);
    }
}