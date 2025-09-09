package productos;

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

        // ID del producto que quieres eliminar
        int id_eliminar = 1;

        // Sentencia SQL para eliminar el producto
        String sql = "DELETE FROM productos WHERE id_producto=" + id_eliminar;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            int filasAfectadas = st.executeUpdate(sql);

            if (filasAfectadas > 0) {
                System.out.println("✅ Producto con id " + id_eliminar + " eliminado correctamente.");
            } else {
                System.out.println("⚠️ No se encontró producto con id " + id_eliminar);
            }

            // Mostrar lista actualizada de productos
            rs = st.executeQuery(
                "SELECT p.id_producto, p.nombre, p.descripcion, p.precio_venta, p.stock, c.nombre AS categoria " +
                "FROM productos p LEFT JOIN categorias c ON p.id_categoria = c.id_categoria"
            );

            System.out.println("\n📋 Lista de productos actualizada:");
            System.out.println("----------------------------------------------------");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_producto") + " | " +
                    rs.getString("nombre") + " | " +
                    rs.getString("descripcion") + " | $" +
                    rs.getDouble("precio_venta") + " | Stock: " +
                    rs.getInt("stock") + " | Categoria: " +
                    rs.getString("categoria")
                );
            }

        } catch (SQLException ex) {
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
