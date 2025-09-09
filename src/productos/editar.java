package productos;

import conexion.conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class editar {

    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        // Producto que quieres editar (cambiar según necesidad)
        int id_producto = 1; // ejemplo: Carro de Control Remoto

        // Nuevos valores para actualizar
        String nuevoNombre = "Carro monstertrucks";
        String nuevaDescripcion = "Carro coleccionable de hotwheels.";
        double nuevoPrecio = 10;
        int nuevoStock = 10;
        int nuevaCategoria = 5; // ejemplo: Hombres

        // Consulta SQL UPDATE
        String sql = "UPDATE productos SET " +
                "nombre='" + nuevoNombre + "', " +
                "descripcion='" + nuevaDescripcion + "', " +
                "precio_venta=" + nuevoPrecio + ", " +
                "stock=" + nuevoStock + ", " +
                "id_categoria=" + nuevaCategoria +
                " WHERE id_producto=" + id_producto;

        try {
            cn = con.getConection();
            st = cn.createStatement();

            int filasAfectadas = st.executeUpdate(sql);

            if (filasAfectadas > 0) {
                System.out.println("✅ Producto con id " + id_producto + " actualizado correctamente.");
            } else {
                System.out.println("⚠️ No se encontró producto con id " + id_producto);
            }

            // Mostrar la lista actualizada de productos
            rs = st.executeQuery(
                "SELECT p.id_producto, p.nombre, p.descripcion, p.precio_venta, p.stock, c.nombre AS categoria " +
                "FROM productos p " +
                "LEFT JOIN categorias c ON p.id_categoria = c.id_categoria"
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
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
