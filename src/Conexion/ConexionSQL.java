/*
Hugo Hernandez Herrera
Conexion a la base de datos.
*/

package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQL {
    
    /*
    private static final String URL = "jdbc:mysql://sql5.freesqldatabase.com/sql5777397";
    private static final String USER = "sql5777397";
    private static final String PASSWORD = "sQx8Hr4Ej3";
    */
    
    private static final String URL = "jdbc:mysql://localhost:3306/ssbp";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    public Connection conectar(){
        Connection con = null;
        try{
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            
            if(con != null){
                System.out.println("Conexion Exitosa");

            }
        } catch (SQLException e){
            System.out.println("Error al conectar: " + e.getMessage());
        }
        return con;
    }
}