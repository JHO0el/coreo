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
 * Clase de acceso a datos para la tabla planPagos.
 * Contiene las operaciones CRUD: guardar, modificar, eliminar, listar y ver.
 * 
 * @author jhoel
 */
public class DPlanPagos {

    public static final String[] HEADERS = {"ID", "PLAN_NOMBRE", "CUOTA"};

    private final DBConeccion connection;

    public DPlanPagos() {
        connection = new DBConeccion("grupo21sc", "grup021grup021*", "mail.tecnoweb.org.bo", "5432", "db_grupo21sc");
    }

    /**
     * Inserta un nuevo plan de pago.
     * 
     * @param planNombre Nombre del plan (ej: Contado, 2 cuotas, etc.)
     * @param cuota Número de cuotas
     * @throws SQLException 
     */
    public void guardar(String planNombre, int cuota) throws SQLException {
        String query = "INSERT INTO planPagos(planNombre, cuota) VALUES(?, ?)";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setString(1, planNombre);
        ps.setInt(2, cuota);

        if (ps.executeUpdate() == 0) {
            System.err.println("Class DPlanPagos.java dice: Ocurrió un error al insertar planPagos (guardar)");
            throw new SQLException("No se insertó ningún registro en planPagos.");
        }
    }

    /**
     * Modifica un plan de pago existente.
     * 
     * @param id ID del plan
     * @param planNombre Nombre del plan
     * @param cuota Número de cuotas
     * @throws SQLException 
     */
    public void modificar(int id, String planNombre, int cuota) throws SQLException {
        String query = "UPDATE planPagos SET planNombre=?, cuota=? WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setString(1, planNombre);
        ps.setInt(2, cuota);
        ps.setInt(3, id);

        if (ps.executeUpdate() == 0) {
            System.err.println("Class DPlanPagos.java dice: Ocurrió un error al modificar planPagos (modificar)");
            throw new SQLException("No se actualizó ningún registro en planPagos.");
        }
    }

    /**
     * Elimina un plan de pago por su ID.
     * 
     * @param id ID del plan a eliminar
     * @throws SQLException 
     */
    public void eliminar(int id) throws SQLException {
        String query = "DELETE FROM planPagos WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, id);

        if (ps.executeUpdate() == 0) {
            System.err.println("Class DPlanPagos.java dice: Ocurrió un error al eliminar planPagos (eliminar)");
            throw new SQLException("No se eliminó ningún registro en planPagos.");
        }
    }

    /**
     * Lista todos los planes de pago.
     * 
     * @return Lista de registros (cada registro como String[])
     * @throws SQLException 
     */
    public List<String[]> listar() throws SQLException {
        List<String[]> planes = new ArrayList<>();
        String query = "SELECT * FROM planPagos ORDER BY id ASC";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            planes.add(new String[]{
                String.valueOf(rs.getInt("id")),
                rs.getString("planNombre"),
                String.valueOf(rs.getInt("cuota"))
            });
        }
        return planes;
    }

    /**
     * Obtiene un plan de pago específico por ID.
     * 
     * @param id ID del plan
     * @return Arreglo con los datos del plan o null si no existe
     * @throws SQLException 
     */
    public String[] ver(int id) throws SQLException {
        String[] plan = null;
        String query = "SELECT * FROM planPagos WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            plan = new String[]{
                String.valueOf(rs.getInt("id")),
                rs.getString("planNombre"),
                String.valueOf(rs.getInt("cuota"))
            };
        }
        return plan;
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
