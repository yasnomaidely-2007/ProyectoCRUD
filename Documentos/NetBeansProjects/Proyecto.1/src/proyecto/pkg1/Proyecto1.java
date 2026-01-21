/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package proyecto.pkg1;

/**
 *
 */
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Proyecto1{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String usuario="root";
        String password="";
        String url="jdbc:mysql://localhost:3306/hinmayaclientes?useSSL=false&serverTimezone=UTC";

        Connection conexion;
        Statement statement;
        ResultSet rs;
                
        try {
            // TODO code application logic here
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Proyecto1.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        try {
            conexion=DriverManager.getConnection(url,usuario,password);
            statement=conexion.createStatement();//Creo la conexion
            rs=statement.executeQuery("SELECT* FROM Usuarios");// Si encuentro la conexión me permita realizar consulta
            rs.next();//usar metodo para ver el contenido de la BD
            do{
                System.out.println(rs.getInt("id")+":"+rs.getString("Nombre")+" "+rs.getString("Apellido"));//Que muestre la informacion de la tabla
            }while (rs.next());
            
            //INSERTAR DATOS
            statement.executeUpdate("INSERT INTO Usuarios VALUES(id,'Camilo','Cifuentes')");//sentencia para insertar en SQL
            System.out.println("");
            rs=statement.executeQuery("SELECT* FROM Usuarios");// Si encuentro la conexión me permita realizar consulta
            rs.next();//usar metodo para ver el contenido de la BD
            do{
                System.out.println(rs.getInt("id")+":"+rs.getString("Nombre")+" "+rs.getString("Apellido"));//Que muestre la informacion de la tabla
            }while (rs.next());
            
            //ACTUALIZAR DATOS
            statement.executeUpdate("UPDATE Usuarios SET Nombre='Hiraida' WHERE id=99" );//sentencia para insertar en SQL
            System.out.println("");
            rs=statement.executeQuery("SELECT* FROM Usuarios");// Si encuentro la conexión me permita realizar consulta
            rs.next();//usar metodo para ver el contenido de la BD
            do{
                System.out.println(rs.getInt("id")+":"+rs.getString("Nombre")+" "+rs.getString("Apellido"));//Que muestre la informacion de la tabla
            }while (rs.next());
            
            //ELIMINAR DATOS
            statement.executeUpdate("DELETE FROM Usuarios WHERE id=235");//sentencia para insertar en SQL
            System.out.println("");
            rs=statement.executeQuery("SELECT* FROM Usuarios");// Si encuentro la conexión me permita realizar consulta
            rs.next();//usar metodo para ver el contenido de la BD
            do{
                System.out.println(rs.getInt("id")+":"+rs.getString("Nombre")+" "+rs.getString("Apellido"));//Que muestre la informacion de la tabla
            }while (rs.next());
            
        } catch (SQLException ex) {
            Logger.getLogger(Proyecto1.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}