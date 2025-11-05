/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negociodato.negocio;

import java.sql.SQLException;
import java.util.List;
import negociodato.dato.DReservaHabitacion;

/**
 * Clase de negocio para gestionar las relaciones entre reserva y habitación.
 * 
 * Métodos: guardar, modificar, eliminar
 * 
 * @author jhoel
 */
public class NReservaHabitacion {

    private final DReservaHabitacion dReservaHabitacion;

    public NReservaHabitacion() {
        this.dReservaHabitacion = new DReservaHabitacion();
    }

    /**
     * Guarda una nueva relación entre reserva y habitación.
     * 
     * @param parametros [reservaId, habitacionId, dias]
     * @throws SQLException 
     */
    public void guardar(List<String> parametros) throws SQLException {
        if (parametros == null || parametros.size() < 3) {
            throw new SQLException("Parámetros insuficientes para guardar reservaHabitacion.");
        }

        int reservaId = Integer.parseInt(parametros.get(0));
        int habitacionId = Integer.parseInt(parametros.get(1));
        int dias = Integer.parseInt(parametros.get(2));

        dReservaHabitacion.guardar(reservaId, habitacionId, dias);
        dReservaHabitacion.desconectar();
    }

    /**
     * Modifica una relación existente entre reserva y habitación.
     * 
     * @param parametros [id, reservaId, habitacionId, dias]
     * @throws SQLException 
     */
    public void modificar(List<String> parametros) throws SQLException {
        if (parametros == null || parametros.size() < 4) {
            throw new SQLException("Parámetros insuficientes para modificar reservaHabitacion.");
        }

        int id = Integer.parseInt(parametros.get(0));
        int reservaId = Integer.parseInt(parametros.get(1));
        int habitacionId = Integer.parseInt(parametros.get(2));
        int dias = Integer.parseInt(parametros.get(3));

        dReservaHabitacion.modificar(id, reservaId, habitacionId, dias);
        dReservaHabitacion.desconectar();
    }

    /**
     * Elimina una relación reserva-habitación.
     * 
     * @param parametros [id]
     * @throws SQLException 
     */
    public void eliminar(List<String> parametros) throws SQLException {
        if (parametros == null || parametros.isEmpty()) {
            throw new SQLException("Debe especificar el ID del registro a eliminar en reservaHabitacion.");
        }

        int id = Integer.parseInt(parametros.get(0));
        dReservaHabitacion.eliminar(id);
        dReservaHabitacion.desconectar();
    }
}
