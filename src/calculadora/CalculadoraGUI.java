package calculadora;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class CalculadoraGUI extends JFrame {
    private final Calculadora calc;
    private final JTextField pantalla;
    private final JLabel lblExpresion;
    private final JComboBox<String> comboAngulo;
    private Double operandoA = null;
    private String operacionPendiente = null;
    private boolean limpiarEnSiguiente = false;

    private static final Color FONDO_VENTANA = new Color(248, 247, 252);
    private static final Color PANEL_IZQUIERDO = new Color(224, 212, 247);
    private static final Color BOTON_LILA = new Color(226, 214, 248);
    private static final Color BOTON_BLANCO = Color.WHITE;
    private static final Color BOTON_IGUAL = new Color(106, 61, 184);
    private static final Color TEXTO_OSCURO = new Color(46, 36, 74);

    public CalculadoraGUI(String rutaDB) {
        this.calc = new Calculadora(rutaDB);
        setTitle("Calculadora Cientifica");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(860, 520);
        setLocationRelativeTo(null);
        getContentPane().setBackground(FONDO_VENTANA);
        setLayout(new BorderLayout(16, 0));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(16, 16, 16, 16));

        JPanel panelIzq = new JPanel(new BorderLayout(8, 8));
        panelIzq.setBackground(PANEL_IZQUIERDO);
        panelIzq.setPreferredSize(new Dimension(310, 0));
        panelIzq.setBorder(new EmptyBorder(18, 18, 18, 22));

        JPanel filaAngulo = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filaAngulo.setOpaque(false);
        JLabel lblAngulo = new JLabel("Angulo");
        lblAngulo.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblAngulo.setForeground(BOTON_IGUAL);
        comboAngulo = new JComboBox<>(new String[]{"Grados", "Radianes"});
        comboAngulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        comboAngulo.setBackground(Color.WHITE);
        filaAngulo.add(lblAngulo);
        filaAngulo.add(comboAngulo);

        lblExpresion = new JLabel("", SwingConstants.RIGHT);
        lblExpresion.setFont(new Font("SansSerif", Font.PLAIN, 15));
        lblExpresion.setForeground(TEXTO_OSCURO);

        pantalla = new JTextField("0");
        pantalla.setEditable(false);
        pantalla.setOpaque(false);
        pantalla.setBorder(null);
        pantalla.setHorizontalAlignment(SwingConstants.RIGHT);
        pantalla.setFont(new Font("SansSerif", Font.BOLD, 44));
        pantalla.setForeground(TEXTO_OSCURO);

        JPanel centroDisplay = new JPanel(new GridLayout(2, 1));
        centroDisplay.setOpaque(false);
        centroDisplay.add(lblExpresion);
        centroDisplay.add(pantalla);

        panelIzq.add(filaAngulo, BorderLayout.NORTH);
        panelIzq.add(centroDisplay, BorderLayout.CENTER);
        add(panelIzq, BorderLayout.WEST);

        JPanel panelDer = new JPanel(new GridLayout(7, 4, 10, 10));
        panelDer.setOpaque(false);

        String[] labels = {
            "sin", "cos", "tan", "C",
            "asin", "acos", "atan", "DEL",
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "Hist", "+/-", "", ""
        };
        String[] visibles = {
            "sin", "cos", "tan", "C",
            "asin", "acos", "atan", "<-",
            "7", "8", "9", "÷",
            "4", "5", "6", "×",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "Hist", "+/-", "", ""
        };

        for (int i = 0; i < labels.length; i++) {
            if (labels[i].isEmpty()) { panelDer.add(new JLabel("")); continue; }
            JButton btn = new JButton(visibles[i]);
            btn.setActionCommand(labels[i]);
            btn.setFont(new Font("SansSerif", Font.BOLD, 16));
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setOpaque(true);
            if (labels[i].equals("=")) {
                btn.setBackground(BOTON_IGUAL);
                btn.setForeground(Color.WHITE);
            } else if (labels[i].matches("[0-9.]+")) {
                btn.setBackground(BOTON_BLANCO);
                btn.setForeground(TEXTO_OSCURO);
            } else {
                btn.setBackground(BOTON_LILA);
                btn.setForeground(BOTON_IGUAL);
            }
            btn.addActionListener(this::alPresionar);
            panelDer.add(btn);
        }

        add(panelDer, BorderLayout.CENTER);
    }
    private void alPresionar(ActionEvent e) {
        String cmd = e.getActionCommand();
        if (cmd.matches("[0-9]+")) digito(cmd);
        else if (cmd.equals(".")) punto();
        else if (cmd.equals("C")) limpiar();
        else if (cmd.equals("DEL")) borrar();
        else if (cmd.equals("+/-")) signo();
        else if (cmd.equals("+") || cmd.equals("-") || cmd.equals("*") || cmd.equals("/")) prepararBinaria(cmd);
        else if (cmd.equals("=")) calcularBinaria();
        else if (cmd.equals("sin") || cmd.equals("cos") || cmd.equals("tan") || cmd.equals("asin") || cmd.equals("acos") || cmd.equals("atan")) trig(cmd);
        else if (cmd.equals("Hist")) mostrarHistorial();
    }

    private void digito(String d) {
        if (limpiarEnSiguiente || pantalla.getText().equals("0")) { pantalla.setText(d); limpiarEnSiguiente = false; }
        else pantalla.setText(pantalla.getText() + d);
    }

    private void punto() {
        if (limpiarEnSiguiente) { pantalla.setText("0."); limpiarEnSiguiente = false; return; }
        if (!pantalla.getText().contains(".")) pantalla.setText(pantalla.getText() + ".");
    }

    private void limpiar() {
        operandoA = null; operacionPendiente = null; limpiarEnSiguiente = false;
        pantalla.setText("0"); lblExpresion.setText("");
    }

    private void borrar() {
        if (limpiarEnSiguiente) { pantalla.setText("0"); limpiarEnSiguiente = false; return; }
        String s = pantalla.getText();
        pantalla.setText(s.length() <= 1 ? "0" : s.substring(0, s.length() - 1));
    }

    private void signo() {
        String s = pantalla.getText();
        if (s.equals("0")) return;
        pantalla.setText(s.startsWith("-") ? s.substring(1) : "-" + s);
    }
    private void prepararBinaria(String op) {
        try {
            operandoA = Double.parseDouble(pantalla.getText());
            operacionPendiente = op;
            limpiarEnSiguiente = true;
            lblExpresion.setText(fmt(operandoA) + " " + op);
        } catch (NumberFormatException ex) { lblExpresion.setText("Numero invalido"); }
    }

    private void calcularBinaria() {
        if (operacionPendiente == null || operandoA == null) return;
        try {
            double b = Double.parseDouble(pantalla.getText());
            String expr = fmt(operandoA) + " " + operacionPendiente + " " + fmt(b);
            ResultadoCalculo res = calc.ejecutar(operacionPendiente, operandoA, b, null);
            aplicar(res, expr);
            operandoA = null; operacionPendiente = null; limpiarEnSiguiente = true;
        } catch (Exception ex) { pantalla.setText("Error"); lblExpresion.setText(ex.getMessage()); limpiarEnSiguiente = true; }
    }

    private void trig(String op) {
        try {
            double val = Double.parseDouble(pantalla.getText());
            String modo = ((String) comboAngulo.getSelectedItem()).toLowerCase();
            ResultadoCalculo res = calc.ejecutar(op, val, null, modo);
            aplicar(res, op + "(" + fmt(val) + ")");
            limpiarEnSiguiente = true;
        } catch (Exception ex) { pantalla.setText("Error"); lblExpresion.setText(ex.getMessage()); limpiarEnSiguiente = true; }
    }

    private void aplicar(ResultadoCalculo res, String expr) {
        if (res.isExito()) {
            pantalla.setText(fmt(res.getValor()));
            lblExpresion.setText(expr + " =");
        } else {
            pantalla.setText("Error");
            lblExpresion.setText(res.getMensajeError() != null ? res.getMensajeError() : "Error");
        }
    }

    private String fmt(double v) {
        return v == (long) v ? Long.toString((long) v) : Double.toString(v);
    }

    private void mostrarHistorial() {
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        java.io.PrintStream ps = new java.io.PrintStream(baos);
        java.io.PrintStream old = System.out;
        try { System.setOut(ps); calc.mostrarHistorial(); } finally { System.setOut(old); ps.flush(); }
        java.util.List<String> lineasLimpias = new java.util.ArrayList<>();
        for (String linea : baos.toString().split("\\r?\\n")) {
            String t = linea.trim();
            if (!t.startsWith("#")) continue;
            String[] partes = t.split("\\s*\\|\\s*");
            String op = partes.length > 1 ? partes[1].trim() : "";
            String valA = "", valB = "";
            if (partes.length > 2) {
                String ab = partes[2].trim();
                int ia = ab.indexOf("a=");
                int ib = ab.indexOf("b=");
                if (ia >= 0 && ib > ia) valA = ab.substring(ia + 2, ib).trim();
                if (ib >= 0) valB = ab.substring(ib + 2).trim();
            }
            String res = partes.length > 3 ? partes[3].replaceFirst("^Resultado:\\s*", "").trim() : "";
            String est = partes.length > 4 ? partes[4].trim() : "";
            String det = partes.length > 5 ? partes[5].trim() : "";
            boolean esTrig = op.equals("sin") || op.equals("cos") || op.equals("tan") || op.equals("asin") || op.equals("acos") || op.equals("atan");
            String expr = esTrig ? (op + "(" + valA + ")") : ((valB.isEmpty() || valB.equals("-")) ? (op + " " + valA) : (valA + " " + op + " " + valB));
            String fila = est.equals("OK") ? (expr + " = " + res) : (expr + " -> Error: " + det);
            lineasLimpias.add(fila);
        }
        JDialog dlg = new JDialog(this, "Historial", true);
        dlg.setSize(420, 340);
        dlg.setLocationRelativeTo(this);
        dlg.getContentPane().setBackground(FONDO_VENTANA);
        dlg.setLayout(new BorderLayout(10, 10));
        ((JComponent) dlg.getContentPane()).setBorder(new EmptyBorder(14, 14, 14, 14));
        JPanel lista = new JPanel();
        lista.setLayout(new BoxLayout(lista, BoxLayout.Y_AXIS));
        lista.setBackground(PANEL_IZQUIERDO);
        lista.setBorder(new EmptyBorder(12, 14, 12, 14));
        if (lineasLimpias.isEmpty()) {
            JLabel vacio = new JLabel("Sin calculos aun");
            vacio.setFont(new Font("SansSerif", Font.PLAIN, 15));
            vacio.setForeground(TEXTO_OSCURO);
            lista.add(vacio);
        } else {
            for (String item : lineasLimpias) {
                JLabel lbl = new JLabel(item);
                lbl.setFont(new Font("SansSerif", Font.BOLD, 16));
                lbl.setForeground(TEXTO_OSCURO);
                lbl.setBorder(new EmptyBorder(6, 4, 6, 4));
                lista.add(lbl);
            }
        }
        JScrollPane scroll = new JScrollPane(lista);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(PANEL_IZQUIERDO);
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnCerrar.setBackground(BOTON_IGUAL);
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorderPainted(false);
        btnCerrar.setOpaque(true);
        btnCerrar.addActionListener(ev -> dlg.dispose());
        JPanel pie = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pie.setOpaque(false);
        pie.add(btnCerrar);
        dlg.add(scroll, BorderLayout.CENTER);
        dlg.add(pie, BorderLayout.SOUTH);
        dlg.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculadoraGUI(args.length > 0 ? args[0] : "bd/calculadora.db").setVisible(true));
    }
}