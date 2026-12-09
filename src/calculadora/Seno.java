package calculadora;

import calculadora.excepciones.CalculadoraException;
import calculadora.excepciones.DominioInvalidoException;

public class Seno extends OperacionTrigonometrica {
    public Seno() {
        super("sin", "Seno");
    }

    @Override
    public double calcular(double a) throws CalculadoraException {
        return invocarPython("sin", a, "grados");
    }

    public double calcular(double a, String modo) throws CalculadoraException {
        return invocarPython("sin", a, modo);
    }

    private double invocarPython(String fn, double valor, String modo) throws CalculadoraException {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                "python", "python/trig.py", fn, String.valueOf(valor), "--modo", modo
            );
            pb.redirectErrorStream(true);
            Process proceso = pb.start();

            String respuesta = new String(proceso.getInputStream().readAllBytes()).trim();
            proceso.waitFor();

            if (respuesta.startsWith("OK;")) {
                return Double.parseDouble(respuesta.substring(3));
            } else {
                throw new DominioInvalidoException(respuesta.replace("ERROR;", ""));
            }
        } catch (Exception e) {
            throw new CalculadoraException("Error al invocar Python: " + e.getMessage());
        }
    }
}