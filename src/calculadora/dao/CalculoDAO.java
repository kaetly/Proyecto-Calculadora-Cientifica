package calculadora.dao;

import calculadora.ResultadoCalculo;
import java.sql.*;

public class CalculoDAO {
    private final String url;

    public CalculoDAO(String rutaDB) {
        this.url = "jdbc:sqlite:" + rutaDB;
    }

    public void guardar(ResultadoCalculo resultado) {
        String sql = """
            INSERT INTO calculo 
            (operacion_id, operando_a, operando_b, modo_angulo, resultado, exito, mensaje_error)
            VALUES (
                (SELECT id FROM operacion WHERE simbolo = ?),
                ?, ?, ?, ?, ?, ?
            )
            """;

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, resultado.getOperacion().getSimbolo());
            ps.setObject(2, resultado.getOperandoA());
            ps.setObject(3, resultado.getOperandoB());
            ps.setString(4, resultado.getModoAngulo());
            ps.setObject(5, resultado.getValor());
            ps.setInt(6, resultado.isExito() ? 1 : 0);
            ps.setString(7, resultado.getMensajeError());

            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al guardar en BD: " + e.getMessage());
        }
    }

    public void mostrarHistorial() {
        String sql = """
            SELECT c.id, o.simbolo, c.operando_a, c.operando_b, 
                   c.resultado, c.exito, c.mensaje_error, c.creado_en
            FROM calculo c
            JOIN operacion o ON c.operacion_id = o.id
            ORDER BY c.creado_en DESC
            LIMIT 20
            """;

        try (Connection conn = DriverManager.getConnection(url);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n===== HISTORIAL DE CÁLCULOS =====");
            while (rs.next()) {
                String estado = rs.getInt("exito") == 1 ? "OK" : "ERROR";
                System.out.printf("#%d | %s | a=%.2f b=%s | Resultado: %s | %s | %s%n",
                        rs.getInt("id"),
                        rs.getString("simbolo"),
                        rs.getDouble("operando_a"),
                        rs.getObject("operando_b") != null ? String.format("%.2f", rs.getDouble("operando_b")) : "-",
                        rs.getObject("resultado") != null ? String.format("%.4f", rs.getDouble("resultado")) : "-",
                        estado,
                        rs.getString("mensaje_error") != null ? rs.getString("mensaje_error") : ""
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar historial: " + e.getMessage());
        }
    }
}
