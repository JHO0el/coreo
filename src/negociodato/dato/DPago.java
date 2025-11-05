/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negociodato.dato;

import database.DBConeccion;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import negociodato.utils.DateString;

/**
 *
 * @author DAVID, ELMER
 */
public class DPago {

    public static final String[] HEADERS = {"ID","reservaId","permanenciaId","userId","planPagoId","monto" , "TIPO", "FECHA", "HORA", " ESTADO"};

    private final DBConeccion connection;

    public DPago() {
        connection = new DBConeccion("grupo21sc", "grup021grup021*", "mail.tecnoweb.org.bo", "5432", "db_grupo21sc");
    }

    public void guardar(int reservaId, int permanenciaId, int userId,int planPagoId, BigDecimal monto,  
            String tipo, String fecha, String hora, String estado) throws SQLException, ParseException {
        System.out.println(tipo);
        System.out.println(DateString.StringToDateSQL(fecha));
        System.out.println(hora);
        System.out.println(estado);
        System.out.println(permanenciaId);
        String query = "INSERT INTO pago(reservaId, permanenciaId, userId, planPagoId, monto, tipo, fecha, hora, estado) "
                + "values(?,?,?,?,?,?,?,?,?)";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, reservaId);
        ps.setInt(2, permanenciaId);
        ps.setInt(3, userId);
        ps.setInt(4, planPagoId);
        ps.setBigDecimal(5, monto.setScale(2, RoundingMode.HALF_UP));
        ps.setString(6, tipo);
        ps.setDate(7, DateString.StringToDateSQL(fecha));
        ps.setString(8, hora);
        ps.setString(9, estado);

        if (ps.executeUpdate() == 0) {
            System.err.println("Class DPago.java dice: "
                    + "Ocurrio un error al insertar un pago guardar()");
            throw new SQLException();
        }
    }

    public void modificar(int id, int reservaId, int permanenciaId, int userId, int planPagoId, BigDecimal monto,
                          String tipo, String fecha, String hora, String estado) throws SQLException, ParseException {

        String query = "UPDATE pago SET reservaId=?, permanenciaId=?, userId=?, planPagoId=?, monto=?, tipo=?, fecha=?, hora=?, estado=? WHERE id=?";

        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, reservaId);
        ps.setInt(2, permanenciaId);
        ps.setInt(3, userId);
        ps.setInt(4, planPagoId);
        ps.setBigDecimal(5, monto.setScale(2, RoundingMode.HALF_UP));
        ps.setString(6, tipo);
        ps.setDate(7, DateString.StringToDateSQL(fecha));
        ps.setString(8, hora);
        ps.setString(9, estado);
        ps.setInt(10, id);

        if (ps.executeUpdate() == 0) {
            System.err.println("Error al modificar el pago modificar()");
            throw new SQLException("No se actualizó ningún registro en pago");
        }
    }


    public void eliminar(int id) throws SQLException {
        String query = "DELETE FROM pago WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, id);
        if (ps.executeUpdate() == 0) {
            System.err.println("Class DPago.java dice: "
                    + "Ocurrio un error al eliminar un pago eliminar()");
            throw new SQLException();
        }
    }

    public List<String[]> listar() throws SQLException {
        List<String[]> pagos = new ArrayList<>();
        String query = "SELECT * FROM pago ORDER BY fecha DESC";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            pagos.add(new String[]{
                String.valueOf(rs.getInt("id")),
                String.valueOf(rs.getInt("reservaId")),
                String.valueOf(rs.getInt("permanenciaId")),
                String.valueOf(rs.getInt("userId")),
                String.valueOf(rs.getInt("planPagoId")),
                rs.getBigDecimal("monto").toString(),
                rs.getString("tipo"),
                rs.getString("fecha"),
                rs.getString("hora"),
                rs.getString("estado")
            });
        }
        return pagos;
    }

    public String[] ver(int id) throws SQLException {
        String[] pago = null;
        String query = "SELECT * FROM pago WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            pago = new String[]{
                String.valueOf(rs.getInt("id")),
                String.valueOf(rs.getInt("reservaId")),
                String.valueOf(rs.getInt("permanenciaId")),
                String.valueOf(rs.getInt("userId")),
                String.valueOf(rs.getInt("planPagoId")),
                rs.getBigDecimal("monto").toString(),
                rs.getString("tipo"),
                rs.getString("fecha"),
                rs.getString("hora"),
                rs.getString("estado")
            };
        }
        return pago;
    }


    public List<String[]> graficaTiposDePagoMasUtilizados() throws SQLException {
        List<String[]> pagos = new ArrayList<>();
        String query = "SELECT tipo, COUNT(*) AS cantidad FROM pago GROUP BY tipo ORDER BY cantidad DESC";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            pagos.add(new String[]{
                rs.getString("tipo"),
                String.valueOf(rs.getInt("cantidad"))
            });
        }
        return pagos;
    }

    public void desconectar() {
        if (connection != null) {
            connection.closeConnection();
        }
    }
}
