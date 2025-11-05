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
 * Clase de gestión de los servicios consumidos durante la estancia.
 * Representa la tabla: estanciaServicio
 * 
 * @author jhoel
 */
public class DEstanciaServicio {

    public static final String[] HEADERS = {
        "ID", "idEstancia", "idServicio", "cantidad", "precioUnitario", "fechaConsumo", "observacion"
    };

    private final DBConeccion connection;

    public DEstanciaServicio() {
        connection = new DBConeccion("grupo21sc", "grup021grup021*", "mail.tecnoweb.org.bo", "5432", "db_grupo21sc");
    }

    /**
     * Guarda un nuevo registro de servicio consumido durante la estancia.
     * @param idEstancia
     * @param idServicio
     * @param cantidad
     * @param precioUnitario
     * @param fechaConsumo
     * @param observacion
     * @throws java.sql.SQLException
     * @throws java.text.ParseException
     */
    public void guardar(int idEstancia, int idServicio, int cantidad, BigDecimal precioUnitario,
                        String fechaConsumo, String observacion) throws SQLException, ParseException {

        String query = "INSERT INTO estanciaServicio(id_estancia, id_servicio, cantidad, precio_unitario, fecha_consumo, observacion) "
                     + "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, idEstancia);
        ps.setInt(2, idServicio);
        ps.setInt(3, cantidad);
        ps.setBigDecimal(4, precioUnitario.setScale(2, RoundingMode.HALF_UP));
        ps.setDate(5, DateString.StringToDateSQL(fechaConsumo));
        ps.setString(6, observacion);

        if (ps.executeUpdate() == 0) {
            System.err.println("Error al insertar estanciaServicio (guardar)");
            throw new SQLException("No se insertó ningún registro en estanciaServicio");
        }
    }

    /**
     * Modifica un servicio consumido ya existente.
     * @param id
     * @param idEstancia
     * @param idServicio
     * @param cantidad
     * @param precioUnitario
     * @param fechaConsumo
     * @param observacion
     * @throws java.sql.SQLException
     * @throws java.text.ParseException
     */
    public void modificar(int id, int idEstancia, int idServicio, int cantidad, BigDecimal precioUnitario,
                          String fechaConsumo, String observacion) throws SQLException, ParseException {

        String query = "UPDATE estanciaServicio "
                     + "SET id_estancia=?, id_servicio=?, cantidad=?, precio_unitario=?, fecha_consumo=?, observacion=? "
                     + "WHERE id=?";

        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, idEstancia);
        ps.setInt(2, idServicio);
        ps.setInt(3, cantidad);
        ps.setBigDecimal(4, precioUnitario.setScale(2, RoundingMode.HALF_UP));

        if (fechaConsumo != null && !fechaConsumo.isEmpty()) {
        ps.setDate(5, DateString.StringToDateSQL(fechaConsumo));
            } else {
        ps.setNull(5, java.sql.Types.DATE);
        }

        ps.setString(6, observacion);
        ps.setInt(7, id);

        if (ps.executeUpdate() == 0) {
            System.err.println("Error al modificar estanciaServicio (modificar)");
            throw new SQLException("No se actualizó ningún registro en estanciaServicio");
        }
    }

    /**
     * Elimina un registro de servicio consumido.
     * @param id
     * @throws java.sql.SQLException
     */
    public void eliminar(int id) throws SQLException {
        String query = "DELETE FROM estanciaServicio WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, id);

        if (ps.executeUpdate() == 0) {
            System.err.println("Error al eliminar estanciaServicio (eliminar)");
            throw new SQLException("No se eliminó ningún registro en estanciaServicio");
        }
    }

    /**
     * Lista todos los servicios consumidos, ordenados por fecha.
     * @return 
     * @throws java.sql.SQLException
     */
    public List<String[]> listar() throws SQLException {
        List<String[]> lista = new ArrayList<>();
        String query = "SELECT * FROM estanciaServicio ORDER BY fecha_consumo DESC";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            lista.add(new String[]{
                String.valueOf(rs.getInt("id")),
                String.valueOf(rs.getInt("id_estancia")),
                String.valueOf(rs.getInt("id_servicio")),
                String.valueOf(rs.getInt("cantidad")),
                rs.getBigDecimal("precio_unitario").toString(),
                rs.getString("fecha_consumo"),
                rs.getString("observacion")
            });
        }
        return lista;
    }

    /**
     * Lista los servicios consumidos por un ID de estancia.
     * @param idEstancia
     * @return 
     * @throws java.sql.SQLException
     */
    public List<String[]> listarPorEstancia(int idEstancia) throws SQLException {
        List<String[]> lista = new ArrayList<>();
        String query = "SELECT * FROM estanciaServicio WHERE id_estancia=? ORDER BY fecha_consumo DESC";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, idEstancia);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            lista.add(new String[]{
                String.valueOf(rs.getInt("id")),
                String.valueOf(rs.getInt("id_estancia")),
                String.valueOf(rs.getInt("id_servicio")),
                String.valueOf(rs.getInt("cantidad")),
                rs.getBigDecimal("precio_unitario").toString(),
                rs.getString("fecha_consumo"),
                rs.getString("observacion")
            });
        }
        return lista;
    }

    /**
     * Ver un servicio consumido específico por ID.
     * @param id
     * @return 
     * @throws java.sql.SQLException
     */
    public String[] ver(int id) throws SQLException {
        String[] registro = null;
        String query = "SELECT * FROM estanciaServicio WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            registro = new String[]{
                String.valueOf(rs.getInt("id")),
                String.valueOf(rs.getInt("id_estancia")),
                String.valueOf(rs.getInt("id_servicio")),
                String.valueOf(rs.getInt("cantidad")),
                rs.getBigDecimal("precio_unitario").toString(),
                rs.getString("fecha_consumo"),
                rs.getString("observacion")
            };
        }
        return registro;
    }

    /**
     * Cierra la conexión.
     */
    public void desconectar() {
        if (connection != null) {
            connection.closeConnection();
        }
    }
}
