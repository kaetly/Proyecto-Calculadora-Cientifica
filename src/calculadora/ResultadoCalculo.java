package calculadora;

public class ResultadoCalculo {
    private Double valor;
    private boolean exito;
    private String mensajeError;
    private Operacion operacion;
    private Double operandoA;
    private Double operandoB;
    private String modoAngulo;

    public ResultadoCalculo(Operacion operacion, Double operandoA, Double operandoB, String modoAngulo) {
        this.operacion = operacion;
        this.operandoA = operandoA;
        this.operandoB = operandoB;
        this.modoAngulo = modoAngulo;
    }

    // Getters y Setters
    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public boolean isExito() { return exito; }
    public void setExito(boolean exito) { this.exito = exito; }

    public String getMensajeError() { return mensajeError; }
    public void setMensajeError(String mensajeError) { this.mensajeError = mensajeError; }

    public Operacion getOperacion() { return operacion; }
    public Double getOperandoA() { return operandoA; }
    public Double getOperandoB() { return operandoB; }
    public String getModoAngulo() { return modoAngulo; }
}