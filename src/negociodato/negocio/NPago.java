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
import negociodato.dato.DPago;

/**
 *
 * @author RAMIREZ PINEDA
 */
public class NPago {
    private final DPago dPago;
    
    public NPago() {
        this.dPago = new DPago();
    }
    
     public void guardar(List<String> parametros) throws SQLException, ParseException {
        if (parametros.size() < 9) {
            throw new SQLException("Faltan parámetros para guardar el pago. Se esperaban 9 valores.");
        }

        dPago.guardar(
            Integer.parseInt(parametros.get(0)), // reservaId
            Integer.parseInt(parametros.get(1)), // permanenciaId
            Integer.parseInt(parametros.get(2)), // userId
            Integer.parseInt(parametros.get(3)), // planPagoId
            new BigDecimal(parametros.get(4)),   // monto
            parametros.get(5),                   // tipo
            parametros.get(6),                   // fecha
            parametros.get(7),                   // hora
            parametros.get(8)                    // estado
        );

        dPago.desconectar();
    }
    
    public void modificar(List<String> parametros) throws SQLException, ParseException {
    if (parametros.size() < 10) {
        throw new SQLException("Faltan parámetros para modificar el pago. Se esperaban 10 valores.");
    }

    dPago.modificar(
        Integer.parseInt(parametros.get(0)), // id
        Integer.parseInt(parametros.get(1)), // reservaId
        Integer.parseInt(parametros.get(2)), // permanenciaId
        Integer.parseInt(parametros.get(3)), // userId
        Integer.parseInt(parametros.get(4)), // planPagoId
        new BigDecimal(parametros.get(5)),   // monto
        parametros.get(6),                   // tipo
        parametros.get(7),                   // fecha
        parametros.get(8),                   // hora
        parametros.get(9)                    // estado
    );

    dPago.desconectar();
}
    
    public void eliminar(List<String> parametros) throws SQLException {
        dPago.eliminar(Integer.parseInt(parametros.get(0)));
        dPago.desconectar();
    }
    
    public ArrayList<String[]> listar() throws SQLException {
        ArrayList<String[]> pagos = (ArrayList<String[]>) dPago.listar();
        dPago.desconectar();
        return pagos;
    }
    public void ver(List<String> parametros) throws SQLException {
        dPago.ver(Integer.parseInt(parametros.get(0)));
        dPago.desconectar();
    }
    
    
    public ArrayList<String[]> graficaTiposDePagoMasUtilizados() throws SQLException {
        ArrayList<String[]> pagos = (ArrayList<String[]>) dPago.graficaTiposDePagoMasUtilizados();
        dPago.desconectar();
        return pagos;
    }
}
