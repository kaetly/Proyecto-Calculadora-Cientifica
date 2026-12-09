package calculadora.excepciones;

public class DominioInvalidoException extends CalculadoraException {
    public DominioInvalidoException(String mensaje) {
        super(mensaje);
    }
}