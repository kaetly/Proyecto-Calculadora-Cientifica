package calculadora;

import calculadora.excepciones.CalculadoraException;
import calculadora.excepciones.OperacionInexistenteException;

public abstract class OperacionTrigonometrica implements Operacion {
    private final String simbolo;
    private final String nombre;

    public OperacionTrigonometrica(String simbolo, String nombre) {
        this.simbolo = simbolo;
        this.nombre = nombre;
    }

    @Override
    public String getSimbolo() { return simbolo; }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public int getAridad() { return 1; }

    @Override
    public double calcular(double a, double b) throws CalculadoraException {
        throw new OperacionInexistenteException("Esta operación solo acepta un operando");
    }

    @Override
    public abstract double calcular(double a) throws CalculadoraException;
}