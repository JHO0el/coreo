/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negociodato.negocio;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import negociodato.dato.DPlanPagos;

/**
 *
 * @author JHOEL
 */
public class NPlanPagos {
    
    private final DPlanPagos dplanPagos;

    public NPlanPagos() {
        this.dplanPagos = new DPlanPagos();
    }

    public void guardar(List<String> parametros) throws SQLException {
       if (parametros == null || parametros.size() < 2) {
            throw new SQLException("Parámetros insuficientes para guardar un plan de pago.");
        }

        String planNombre = parametros.get(0);
        int cuota = Integer.parseInt(parametros.get(1));

        dplanPagos.guardar(planNombre, cuota);
        dplanPagos.desconectar();
    }

    /**
     * Modifica un plan de pago existente.
     * 
     * @param parametros [id, planNombre, cuota]
     * @throws SQLException 
     */
    public void modificar(List<String> parametros) throws SQLException {
        if (parametros == null || parametros.size() < 3) {
            throw new SQLException("Parámetros insuficientes para modificar un plan de pago.");
        }

        int id = Integer.parseInt(parametros.get(0));
        String planNombre = parametros.get(1);
        int cuota = Integer.parseInt(parametros.get(2));

        dplanPagos.modificar(id, planNombre, cuota);
        dplanPagos.desconectar();
    }
     /**
     * Elimina un plan de pago por ID.
     * 
     * @param parametros [id]
     * @throws SQLException 
     */
    public void eliminar(List<String> parametros) throws SQLException {
        if (parametros == null || parametros.isEmpty()) {
            throw new SQLException("Debe especificar el ID del plan de pago a eliminar.");
        }

        int id = Integer.parseInt(parametros.get(0));
        dplanPagos.eliminar(id);
        dplanPagos.desconectar();
    }

     /**
     * Lista todos los planes de pago.
     * 
     * @return Lista de arreglos con los datos de cada plan
     * @throws SQLException 
     */
    public ArrayList<String[]> listar() throws SQLException {
        ArrayList<String[]> lista = (ArrayList<String[]>) dplanPagos.listar();
        dplanPagos.desconectar();
        return lista;
    }

     /**
     * Ver un plan de pago específico por ID.
     * 
     * @param id Identificador del plan de pago
     * @return Arreglo con los datos del plan o null si no existe
     * @throws SQLException 
     */
    public String[] ver(int id) throws SQLException {
        String[] plan = dplanPagos.ver(id);
        dplanPagos.desconectar();

        if (plan == null) {
            throw new SQLException("No se encontró ningún plan de pago con ID: " + id);
        }

        return plan;
    }
}
