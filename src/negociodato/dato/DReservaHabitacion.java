/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negociodato.dato;

import database.DBConeccion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de acceso a datos para la tabla reservaHabitacion.
 * Gestiona la relación entre una reserva y las habitaciones asignadas.
 * 
 * Atributos: id, reservaId, habitacionId, dias
 * 
 * @author jhoel
 */
public class DReservaHabitacion {

    public static final String[] HEADERS = {"ID", "RESERVA_ID", "HABITACION_ID", "DIAS"};

    private final DBConeccion connection;

    public DReservaHabitacion() {
        connection = new DBConeccion("grupo21sc", "grup021grup021*", "mail.tecnoweb.org.bo", "5432", "db_grupo21sc");
    }

    /**
     * Inserta una nueva relación reserva-habitación.
     * 
     * @param reservaId ID de la reserva
     * @param habitacionId ID de la habitación
     * @param dias Número de días reservados para esa habitación
     * @throws SQLException 
     */
    public void guardar(int reservaId, int habitacionId, int dias) throws SQLException {
        String query = "INSERT INTO reservaHabitacion(reservaId, habitacionId, dias) VALUES(?, ?, ?)";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, reservaId);
        ps.setInt(2, habitacionId);
        ps.setInt(3, dias);

        if (ps.executeUpdate() == 0) {
            System.err.println("Class DReservaHabitacion.java dice: Error al insertar reservaHabitacion (guardar)");
            throw new SQLException("No se insertó ningún registro en reservaHabitacion.");
        }
    }

    /**
     * Modifica una relación existente reserva-habitación.
     * 
     * @param id ID del registro
     * @param reservaId ID de la reserva
     * @param habitacionId ID de la habitación
     * @param dias Número de días reservados
     * @throws SQLException 
     */
    public void modificar(int id, int reservaId, int habitacionId, int dias) throws SQLException {
        String query = "UPDATE reservaHabitacion SET reservaId=?, habitacionId=?, dias=? WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, reservaId);
        ps.setInt(2, habitacionId);
        ps.setInt(3, dias);
        ps.setInt(4, id);

        if (ps.executeUpdate() == 0) {
            System.err.println("Class DReservaHabitacion.java dice: Error al modificar reservaHabitacion (modificar)");
            throw new SQLException("No se actualizó ningún registro en reservaHabitacion.");
        }
    }

    /**
     * Elimina una relación reserva-habitación.
     * 
     * @param id ID del registro a eliminar
     * @throws SQLException 
     */
    public void eliminar(int id) throws SQLException {
        String query = "DELETE FROM reservaHabitacion WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, id);

        if (ps.executeUpdate() == 0) {
            System.err.println("Class DReservaHabitacion.java dice: Error al eliminar reservaHabitacion (eliminar)");
            throw new SQLException("No se eliminó ningún registro en reservaHabitacion.");
        }
    }

    /**
     * Lista todas las relaciones reserva-habitación.
     * 
     * @return Lista de registros (cada registro es un String[])
     * @throws SQLException 
     */
    public List<String[]> listar() throws SQLException {
        List<String[]> lista = new ArrayList<>();
        String query = "SELECT * FROM reservaHabitacion ORDER BY id ASC";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            lista.add(new String[]{
                String.valueOf(rs.getInt("id")),
                String.valueOf(rs.getInt("reservaId")),
                String.valueOf(rs.getInt("habitacionId")),
                String.valueOf(rs.getInt("dias"))
            });
        }
        return lista;
    }

    /**
     * Devuelve un registro específico por ID.
     * 
     * @param id ID del registro
     * @return Arreglo con los datos del registro o null si no existe
     * @throws SQLException 
     */
    public String[] ver(int id) throws SQLException {
        String[] registro = null;
        String query = "SELECT * FROM reservaHabitacion WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            registro = new String[]{
                String.valueOf(rs.getInt("id")),
                String.valueOf(rs.getInt("reservaId")),
                String.valueOf(rs.getInt("habitacionId")),
                String.valueOf(rs.getInt("dias"))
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
