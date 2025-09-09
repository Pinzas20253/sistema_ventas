/*
 * Clase para agregar un usuario administrador a la tabla usuarios
 * en la base de datos sistema_ventas
 */
package usuarios;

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

        // Datos del administrador
        String nombre = "Nicolas Pinzon";
        String email = "Nico@gmail.com";
        String contrasena = "12349";
        String rol = "vendedor";

        try {
            // Cargar el driver moderno de MySQL
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            // Abrimos la conexión
            cn = con.getConection();
            st = cn.createStatement();

            // 1. Eliminar usuario si ya existe con ese correo
            String deleteSQL = "DELETE FROM usuarios WHERE email = '" + email + "'";
            st.executeUpdate(deleteSQL);

            // 2. Insertar nuevo usuario admin
            String insertSQL = "INSERT INTO usuarios (nombre, email, contrasena, rol) " +
                               "VALUES ('" + nombre + "','" + email + "','" + contrasena + "','" + rol + "')";
            st.executeUpdate(insertSQL);

            // 3. Consultar todos los usuarios existentes
            rs = st.executeQuery("SELECT * FROM usuarios");

            System.out.println("📋 Lista de usuarios en la tabla:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_usuario") + " : " +
                    rs.getString("nombre") + " - " +
                    rs.getString("email") + " - " +
                    rs.getString("rol")
                );
            }

        } catch (SQLException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
