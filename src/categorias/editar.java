package categorias;

import conexion.conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase para editar categorías en la tabla "categorias"
 */
public class editar {
    
    public static void main (String[] args){
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        // ID de la categoría que quieres editar
        int id_editar = 1;

        // Nuevos valores para la categoría
        String new_nombre = "Educativos";
        String new_descripcion = "Juguetes modernos que incorporan tecnología avanzada para la diversión y el aprendizaje";

        // Sentencia SQL de actualización
        String sql = "UPDATE categorias SET " +
                     "nombre='" + new_nombre + "', " +
                     "descripcion='" + new_descripcion + "' " +
                     "WHERE id_categoria=" + id_editar;

        try {
            // Cargar el driver (aunque ya se registra automáticamente en MySQL 8+)
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);    
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            // Ejecutar la actualización
            int filas = st.executeUpdate(sql);

            if (filas > 0) {
                System.out.println("✔ Categoría con id " + id_editar + " actualizada correctamente.");
            } else {
                System.out.println("⚠ No se encontró categoría con id " + id_editar);
            }

            // Mostrar la lista de categorías después de la actualización
            rs = st.executeQuery("SELECT * FROM categorias");

            if (rs.next()) {
                System.out.println("\n📋 Lista de categorías actualizada:");
                do {
                    System.out.println(
                        rs.getInt("id_categoria") + " : " +
                        rs.getString("nombre") + " - " +
                        rs.getString("descripcion")
                    );
                } while (rs.next());
            } else {
                System.out.println("⚠ No hay categorías en la base de datos.");
            }

        } catch (SQLException ex) {
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }   
}
