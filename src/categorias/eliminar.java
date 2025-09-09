package categorias;

import conexion.conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase para eliminar una categoría en la tabla "categorias"
 */
public class eliminar {

    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        // Id de la categoría a eliminar
        int id_eliminar = 3;   // puedes cambiar este valor según el registro a borrar

        // Instrucción SQL para eliminar
        String sql = "DELETE FROM categorias WHERE id_categoria=" + id_eliminar;

        try {
            Class.forName("com.mysql.jdbc.Driver"); // Cargar driver
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            // Ejecutar la eliminación
            int filasAfectadas = st.executeUpdate(sql);

            if (filasAfectadas > 0) {
                System.out.println("✅ Categoría con id " + id_eliminar + " eliminada correctamente.");
            } else {
                System.out.println("⚠️ No se encontró categoría con id " + id_eliminar);
            }

            // Mostrar lista de categorías actualizada
            rs = st.executeQuery("SELECT * FROM categorias");

            System.out.println("\n📋 Lista de categorías actualizada:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_categoria") + " : " +
                    rs.getString("nombre") + " - " +
                    rs.getString("descripcion")
                );
            }

        } catch (SQLException ex) {
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
