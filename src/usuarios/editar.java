package usuarios;

import conexion.conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase para editar usuarios en la tabla "usuarios"
 */
public class editar {
    
    public static void main (String[] args){
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        // ID del usuario que quieres editar
        int id_editar = 1;

        // Nuevos valores para el usuario
        String new_nombre = "Maria Lozano";
        String new_email = "Maria@gmail.com";
        String new_contrasena = "Mari12345";
        String new_rol = "vendedora";

        // Sentencia SQL de actualización
        String sql = "UPDATE usuarios SET " +
                     "nombre='" + new_nombre + "', " +
                     "email='" + new_email + "', " +
                     "contrasena='" + new_contrasena + "', " +
                     "rol='" + new_rol + "' " +
                     "WHERE id_usuario=" + id_editar;

        try {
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
                System.out.println("✔ Usuario con id " + id_editar + " actualizado correctamente.");
            } else {
                System.out.println("⚠ No se encontró usuario con id " + id_editar);
            }

            // Mostrar la lista de usuarios después de la actualización
            rs = st.executeQuery("SELECT * FROM usuarios");

            if (rs.next()) {
                System.out.println("\n📋 Lista de usuarios actualizada:");
                do {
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
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }   
}
