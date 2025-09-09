/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios;

import conexion.conexion; // Importamos nuestra clase de conexión
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase para consultar todos los usuarios en la tabla "usuarios"
 * del sistema_ventas
 */
public class consultar {
    public static void main (String[] args){
        // Crear un objeto de la clase conexion (abre la conexión a la BD)
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(consultar.class.getName()).log(Level.SEVERE, null, ex);    
        }

        try {
            // Obtener conexión
            cn = con.getConection();

            // Crear Statement para ejecutar SQL
            st = cn.createStatement();

            // Ejecutar consulta: traer todos los registros de la tabla usuarios
            rs = st.executeQuery("SELECT * FROM usuarios");

            // Mover al primer registro
            if (rs.next()) {
                do {
                    // Imprimir los datos de cada usuario
                    System.out.println(
                        rs.getInt("id_usuario") + " : " +
                        rs.getString("nombre") + " - " +
                        rs.getString("email") + " - " +
                        rs.getString("rol")
                    );
                } while (rs.next());
            } else {
                System.out.println("⚠ No hay usuarios en la base de datos.");
            }

        } catch (SQLException ex) {
            Logger.getLogger(consultar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }   
}
