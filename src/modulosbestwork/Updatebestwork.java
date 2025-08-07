/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modulosbestwork;

/**
 *
 * @author frank
 */
import java.sql.*;
public class Updatebestwork {
    
    public static void main(String[] args) {
        
        String usuario = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/prueba";
        Connection conexion;
        Statement statement;
        ResultSet rs;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            conexion = DriverManager.getConnection(url,usuario,password);
            statement = conexion.createStatement();
            
            //cambiado: utilizar DELETE para eliminar un registro
            statement.executeUpdate("UPDATE USUARIO SET NAME = 'Lina marcela' WHERE NAME = 'Mario'");
            
            rs = statement.executeQuery("SELECT * FROM USUARIO");
            
            //correcion:Mover el bloque do-while dentro del bloque try
            while (rs.next()) {
                //correcion :Usar las columnas correctas en la impresion
                System.out.println(rs.getInt("id")+":"+ rs.getString("name")+ ":"+rs.getString("password"));
            }
            
        }catch (ClassNotFoundException | SQLException ex) {  
            ex.printStackTrace();
        } 
    }
}