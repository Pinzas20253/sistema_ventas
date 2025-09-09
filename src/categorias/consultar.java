/*
 * Clase para consultar todas las categorías en la base de datos sistema_ventas
 */
package categorias;

import conexion.conexion;   // tu clase de conexión
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class consultar {
    public static void main(String[] args) {
        // Crear el objeto de conexión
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
            // Abrir conexión y ejecutar la consulta
            cn = con.getConection();
            st = cn.createStatement();
            rs = st.executeQuery("SELECT * FROM categorias");

            System.out.println("📋 Lista de categorías en la tabla:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_categoria") + " : " +
                    rs.getString("nombre") + " - " +
                    rs.getString("descripcion")
                );
            }

        } catch (SQLException ex) {
            Logger.getLogger(consultar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
