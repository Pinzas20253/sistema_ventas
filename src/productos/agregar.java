package productos;

import conexion.conexion;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase para agregar productos en la tabla "productos"
 */
public class agregar {
    
    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn;
        Statement st;

        // Datos del nuevo producto
String nombre = "Rompecabezas Familiar 1000 piezas";
String descripcion = "Rompecabezas de alta calidad para disfrutar en familia, fomenta la concentración y el trabajo en equipo";
double precio_venta = 85000.00;
int stock = 40;
int id_categoria = 10; // Todo






        // Sentencia SQL de inserción
        String sql = "INSERT INTO productos (nombre, descripcion, precio_venta, stock, id_categoria) VALUES (" +
                     "'" + nombre + "', " +
                     "'" + descripcion + "', " +
                     precio_venta + ", " +
                     stock + ", " +
                     id_categoria + ")";

        try {
            Class.forName("com.mysql.jdbc.Driver"); // se mantiene como en tus otras clases
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            int filas = st.executeUpdate(sql);

            if (filas > 0) {
                System.out.println("✅ Producto agregado correctamente: " + nombre);
            } else {
                System.out.println("⚠ No se pudo agregar el producto.");
            }

        } catch (SQLException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
