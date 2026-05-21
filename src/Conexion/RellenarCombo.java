/*
Hugo Hernandez Herrera
Conexion a la base de datos.
*/

package Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

public class RellenarCombo {
    /* Conexion a la base de datos */
    ConexionSQL conecta = new ConexionSQL();
    Connection conec = (Connection) conecta.conectar();
    
    public void RellenarComboBox(String tabla, String valor, JComboBox combo){
        
        try{
            PreparedStatement ps = conec.prepareStatement("SELECT * FROM " + tabla);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                combo.addItem(rs.getString(valor));
            }
        } catch (SQLException e){
                JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
