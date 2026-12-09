package calculadora;

import calculadora.excepciones.CalculadoraException;
import calculadora.excepciones.OperacionInexistenteException;

public abstract class OperacionBasica implements Operacion {
    private final String simbolo;
    private final String nombre;

    public OperacionBasica(String simbolo, String nombre) {
        this.simbolo = simbolo;
        this.nombre = nombre;
    }

    @Override
    public String getSimbolo() { return simbolo; }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public int getAridad() { return 2; }

    @Override
    public abstract double calcular(double a, double b) throws CalculadoraException;

    @Override
    public double calcular(double a) throws CalculadoraException {
        throw new OperacionInexistenteException("Esta operación requiere dos operandos");
    }
}