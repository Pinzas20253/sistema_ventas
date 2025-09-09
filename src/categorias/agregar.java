/*
 * Clase para agregar una categoría a la tabla categorias
 * en la base de datos sistema_ventas
 */
package categorias;

import conexion.conexion;   // tu clase de conexión
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class agregar {
    public static void main(String[] args) {
        // Crear el objeto para manejar la conexión
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        // Datos de la categoría a insertar
        String nombre = "Todo";
        String descripcion = "Categoría general con una amplia variedad de productos y regalos disponibles para todas las edades y gustos";

        try {
            // Driver moderno (puedes incluso omitir esta línea en MySQL 8.x)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            // Abrimos la conexión
            cn = con.getConection();
            st = cn.createStatement();

            // 1) Insertar nueva categoría
            String insertSQL = "INSERT INTO categorias (nombre, descripcion) " +
                               "VALUES ('" + nombre + "','" + descripcion + "')";
            st.executeUpdate(insertSQL);

            // 2) Listar categorías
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
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
