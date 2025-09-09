/*
 * Clase para consultar todos los productos
 * en la base de datos sistema_ventas
 */
package productos;

import conexion.conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class consultar {
    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(consultar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            // Consulta de todos los productos
            String sql = "SELECT p.id_producto, p.nombre, p.descripcion, p.precio_venta, p.stock, c.nombre AS categoria " +
                         "FROM productos p " +
                         "LEFT JOIN categorias c ON p.id_categoria = c.id_categoria";

            rs = st.executeQuery(sql);

            System.out.println("📦 Lista de productos registrados en la base de datos:");
            System.out.println("----------------------------------------------------");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_producto") + " | " +
                    rs.getString("nombre") + " | " +
                    rs.getString("descripcion") + " | $" +
                    rs.getBigDecimal("precio_venta") + " | Stock: " +
                    rs.getInt("stock") + " | Categoria: " +
                    rs.getString("categoria")
                );
            }

        } catch (SQLException ex) {
            Logger.getLogger(consultar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
