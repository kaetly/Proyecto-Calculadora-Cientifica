package calculadora;

import calculadora.excepciones.CalculadoraException;
import calculadora.excepciones.DominioInvalidoException;

public class Arcocoseno extends OperacionTrigonometrica {
    public Arcocoseno() {
        super("acos", "Arcocoseno");
    }

    @Override
    public double calcular(double a) throws CalculadoraException {
        return invocarPython("acos", a, "grados");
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