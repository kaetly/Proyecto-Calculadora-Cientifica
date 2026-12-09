package calculadora;

import calculadora.dao.CalculoDAO;
import calculadora.excepciones.CalculadoraException;
import java.util.HashMap;
import java.util.Map;

public class Calculadora {
    private final Map<String, Operacion> operaciones = new HashMap<>();
    private final CalculoDAO dao;

    public Calculadora(String rutaDB) {
        this.dao = new CalculoDAO(rutaDB);
        registrarOperaciones();
    }

    private void registrarOperaciones() {
        registrar(new Suma());
        registrar(new Resta());
        registrar(new Multiplicacion());
        registrar(new Division());
        registrar(new Seno());
        registrar(new Coseno());
        registrar(new Tangente());
        registrar(new Arcoseno());
        registrar(new Arcocoseno());
        registrar(new Arcotangente());
    }

    public void registrar(Operacion op) {
        operaciones.put(op.getSimbolo(), op);
    }

    public ResultadoCalculo ejecutar(String simbolo, Double a, Double b, String modo) {
        Operacion op = operaciones.get(simbolo);
        ResultadoCalculo resultado = new ResultadoCalculo(op, a, b, modo);

        if (op == null) {
            resultado.setExito(false);
            resultado.setMensajeError("Operación no encontrada: " + simbolo);
            dao.guardar(resultado);
            return resultado;
        }

        try {
            double valor;
            if (op.getAridad() == 2) {
                valor = op.calcular(a, b);
            } else {
                valor = op.calcular(a);
            }
            resultado.setValor(valor);
            resultado.setExito(true);
        } catch (CalculadoraException e) {
            resultado.setExito(false);
            resultado.setMensajeError(e.getMessage());
        }

        dao.guardar(resultado);
        return resultado;
    }

    public void mostrarHistorial() {
        dao.mostrarHistorial();
    }

    public void listarOperaciones() {
        System.out.println("\nOperaciones disponibles:");
        for (Operacion op : operaciones.values()) {
            System.out.printf("  %s → %s (%s)%n", op.getSimbolo(), op.getNombre(),
                    op.getAridad() == 2 ? "2 operandos" : "1 operando");
        }
    }
}