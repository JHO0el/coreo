/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negociodato.dato;

import database.DBConeccion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DAVID, ELMER
 */
public class DProveedor {
    public static final String[] HEADERS = {"ID", "NIT", "EMPRESA"};

    private final DBConeccion connection;

    public DProveedor() {
        connection = new DBConeccion("grupo21sc", "grup021grup021*", "mail.tecnoweb.org.bo", "5432", "db_grupo21sc");
    }
    
    public void guardar(int id, String nit, String empresa) throws SQLException {

        String query = "INSERT INTO proveedor(id, nit, empresa)"
                + " values(?,?,?)";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, id);
        ps.setString(2, nit);
        ps.setString(3, empresa);

        if (ps.executeUpdate() == 0) {
            System.err.println("Class DProveedor.java dice: "
                    + "Ocurrio un error al insertar un proveedor guardar()");
            throw new SQLException();
        }
    }

    public void modificar(int id, String nit, String empresa) throws SQLException, ParseException {
        
        String query = "UPDATE proveedor SET nit=?, empresa=? WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setString(1, nit);
        ps.setString(2, empresa);
        ps.setInt(3, id);

        if (ps.executeUpdate() == 0) {
            System.err.println("Class DProveedor.java dice: "
                    + "Ocurrio un error al modificar un proveedor modificar()");
            throw new SQLException();
        }
    }

    public void eliminar(int id) throws SQLException {
        String query = "DELETE FROM proveedor WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, id);
        if (ps.executeUpdate() == 0) {
            System.err.println("Class DProveedor.java dice: "
                    + "Ocurrio un error al eliminar un proveedor eliminar()");
            throw new SQLException();
        }
    }

    public List<String[]> listar() throws SQLException {
        List<String[]> usuarios = new ArrayList<>();
        String query = "SELECT usuario.id, usuario.email, usuario.password, usuario.nombre,"
                + "usuario.telefono, usuario.direccion, proveedor.nit, proveedor.empresa"
                + " FROM usuario JOIN proveedor ON usuario.id = proveedor.id";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ResultSet set = ps.executeQuery();
        while (set.next()) {
            usuarios.add(new String[]{
                String.valueOf(set.getInt("id")),
                set.getString("email"),
                set.getString("password"),
                set.getString("nombre"),
                set.getString("telefono"),
                set.getString("direccion"),
                set.getString("nit"),
                set.getString("empresa"),
            });
        }
        return usuarios;
    }

    public String[] ver(int id) throws SQLException {
        String[] usuario = null;
        String query = "SELECT * FROM usuario WHERE id=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setInt(1, id);

        ResultSet set = ps.executeQuery();
        if (set.next()) {
            usuario = new String[]{
                String.valueOf(set.getInt("id")),
                set.getString("email"),
                set.getString("password"),
                set.getString("nombre"),
                set.getString("telefono"),
                set.getString("direccion"),
            };
        }
        return usuario;
    }

    public int getIdByEmail(String email) throws SQLException {
        int id = -1;
        String query = "SELECT * FROM usuario WHERE email=?";
        PreparedStatement ps = connection.connect().prepareStatement(query);
        ps.setString(1, email);

        ResultSet set = ps.executeQuery();
        if (set.next()) {
            id = set.getInt("id");
        }
        return id;
    }

    public void desconectar() {
        if (connection != null) {
            connection.closeConnection();
        }
    }
}
