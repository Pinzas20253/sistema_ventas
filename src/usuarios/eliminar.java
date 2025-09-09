package usuarios;

import conexion.conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class eliminar {

    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        // Id del usuario a eliminar
        int id_eliminar = 9;

        // Instrucción SQL
        String sql = "DELETE FROM usuarios WHERE id_usuario=" + id_eliminar;

        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            int filasAfectadas = st.executeUpdate(sql);

            if (filasAfectadas > 0) {
                System.out.println("✅ Usuario con id " + id_eliminar + " eliminado correctamente.");
            } else {
                System.out.println("⚠️ No se encontró usuario con id " + id_eliminar);
            }

            // Mostrar la lista actualizada de usuarios
            rs = st.executeQuery("SELECT * FROM usuarios");

            System.out.println("\n📋 Lista de usuarios actualizada:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_usuario") + " : " +
                    rs.getString("nombre") + " - " +
                    rs.getString("email") + " - " +
                    rs.getString("rol")
                );
            }

        } catch (SQLException ex) {
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
