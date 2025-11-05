/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negociodato.negocio;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import negociodato.dato.DCliente;
import negociodato.dato.DUsuario;

/**
 *
 * @author David Cahuasiri 
 */
public class NCliente {
    private final DUsuario dUsuario;
    private final DCliente dCliente;
    
    public NCliente() {
        this.dUsuario = new DUsuario();
        this.dCliente = new DCliente();
    }
    
     public void guardar(List<String> parametros) throws SQLException {
         
        int idUsuario = dUsuario.getIdByEmail(parametros.get(0));
        
        // verifica que el email se encuentra disponible
         if (idUsuario == -1) {
            dUsuario.guardar(parametros.get(0), parametros.get(1), parametros.get(2),
                parametros.get(3), parametros.get(4));
            
            int idUsuarioGuardado = dUsuario.getIdByEmail(parametros.get(0));
            dCliente.guardar(idUsuarioGuardado, parametros.get(5));
         }

        dUsuario.desconectar();
        dCliente.desconectar();
    }
    
    public void modificar(List<String> parametros) throws SQLException, ParseException {

        int idUsuario = dUsuario.getIdByEmail(parametros.get(1));
        int idUsuarioParametro = Integer.parseInt(parametros.get(0)); //id
        
        // verifica que el email este disponible
        if (idUsuario == -1 || (idUsuario == idUsuarioParametro)) {
            dUsuario.modificar(idUsuarioParametro, parametros.get(1), 
                parametros.get(2), parametros.get(3), parametros.get(4), parametros.get(5));
            
            dCliente.modificar(idUsuarioParametro, parametros.get(6));
        }
        
        dUsuario.desconectar();
        dCliente.desconectar();
    }
    
    public void eliminar(List<String> parametros) throws SQLException {
        dCliente.eliminar(Integer.parseInt(parametros.get(0)));
        dUsuario.eliminar(Integer.parseInt(parametros.get(0)));
        
        dUsuario.desconectar();
        dCliente.desconectar();
    }
    
    public ArrayList<String[]> listar() throws SQLException {
        ArrayList<String[]> usuarios = (ArrayList<String[]>) dCliente.listar();
        dCliente.desconectar();
        return usuarios;
    }
    
}
