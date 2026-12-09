package calculadora;

import calculadora.excepciones.CalculadoraException;

public interface Operacion {
    String getSimbolo();
    String getNombre();
    int getAridad();
    double calcular(double a, double b) throws CalculadoraException;
    double calcular(double a) throws CalculadoraException;
}