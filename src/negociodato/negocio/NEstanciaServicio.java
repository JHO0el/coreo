/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negociodato.negocio;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import negociodato.dato.DEstanciaServicio;

/**
 * Clase de negocio para manejar la lógica de los servicios consumidos
 * durante una estancia.
 * 
 * Interactúa con la clase DEstanciaServicio (capa de datos).
 * 
 * @author jhoel
 */
public class NEstanciaServicio {
    private final DEstanciaServicio dEstanciaServicio;

    public NEstanciaServicio() {
        this.dEstanciaServicio = new DEstanciaServicio();
    }

    /**
     * Guarda un nuevo registro de servicio consumido.
     * 
     * @param parametros [idEstancia, idServicio, cantidad, precioUnitario, fechaConsumo, observacion]
     */
    public void guardar(List<String> parametros) throws SQLException, ParseException {
        if (parametros == null || parametros.size() < 6) {
            throw new SQLException("Parámetros insuficientes para guardar estancia_servicio.");
        }

        dEstanciaServicio.guardar(
            Integer.parseInt(parametros.get(0)),      // idEstancia
            Integer.parseInt(parametros.get(1)),      // idServicio
            Integer.parseInt(parametros.get(2)),      // cantidad
            new BigDecimal(parametros.get(3)),        // precioUnitario
            parametros.get(4),                        // fechaConsumo
            parametros.get(5)                         // observacion
        );

        dEstanciaServicio.desconectar();
    }

    /**
     * Modifica un registro existente.
     * 
     * @param parametros [id, idEstancia, idServicio, cantidad, precioUnitario, fechaConsumo, observacion]
     */
    public void modificar(List<String> parametros) throws SQLException, ParseException {
        if (parametros == null || parametros.size() < 7) {
            throw new SQLException("Parámetros insuficientes para modificar estancia_servicio.");
        }

        dEstanciaServicio.modificar(
            Integer.parseInt(parametros.get(0)),      // id
            Integer.parseInt(parametros.get(1)),      // idEstancia
            Integer.parseInt(parametros.get(2)),      // idServicio
            Integer.parseInt(parametros.get(3)),      // cantidad
            new BigDecimal(parametros.get(4)),        // precioUnitario
            parametros.get(5),                        // fechaConsumo
            parametros.get(6)                         // observacion
        );

        dEstanciaServicio.desconectar();
    }

    /**
     * Elimina un registro por ID.
     */
    public void eliminar(List<String> parametros) throws SQLException {
        if (parametros == null || parametros.isEmpty()) {
            throw new SQLException("Debe especificar el ID del registro a eliminar.");
        }

        dEstanciaServicio.eliminar(Integer.parseInt(parametros.get(0)));
        dEstanciaServicio.desconectar();
    }

    /**
     * Lista todos los registros de servicios consumidos.
     * @return 
     * @throws java.sql.SQLException
     */
    public ArrayList<String[]> listar() throws SQLException {
        ArrayList<String[]> lista = (ArrayList<String[]>) dEstanciaServicio.listar();
        dEstanciaServicio.desconectar();
        return lista;
    }

    /**
     * Lista los servicios consumidos por una estancia específica.
     * @param idEstancia
     * @return 
     * @throws java.sql.SQLException
     */
    public ArrayList<String[]> listarPorEstancia(int idEstancia) throws SQLException {
        ArrayList<String[]> lista = (ArrayList<String[]>) dEstanciaServicio.listarPorEstancia(idEstancia);
        dEstanciaServicio.desconectar();
        return lista;
    }

    /**
     * Ver un registro específico por su ID.
     * @param id
     * @return 
     * @throws java.sql.SQLException
     */
    public String[] ver(int id) throws SQLException {
        String[] registro = dEstanciaServicio.ver(id);
        dEstanciaServicio.desconectar();

        if (registro == null) {
            throw new SQLException("No se encontró el registro con ID: " + id);
        }

        return registro;
    }
}
