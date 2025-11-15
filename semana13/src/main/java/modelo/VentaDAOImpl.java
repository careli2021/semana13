package modelo;

import conexion.SqlServerConexion;
import entidades.DetalleVenta;
import entidades.Venta;
import interfaces.VentaDAO;

import java.sql.*;
import java.util.List;

public class VentaDAOImpl implements VentaDAO {

    @Override
    public int registrar(Venta v) {
        int idVentaGenerado = 0;

        Connection cn = null;
        PreparedStatement psVenta = null;
        PreparedStatement psDetalle = null;
        ResultSet rs = null;

        try {
            // 1. Obtener conexión
            cn = SqlServerConexion.getConexion();
            cn.setAutoCommit(false); // ⚠ Iniciar transacción

            // 2. Insertar la cabecera de la venta
            String sqlVenta = "INSERT INTO Venta (idCliente, fecha, tipoComprobante, serie, numero, total) "
                    + "VALUES (?, GETDATE(), ?, ?, ?, ?)";

            psVenta = cn.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS);

            psVenta.setInt(1, v.getCliente().getIdCliente());
            psVenta.setString(2, v.getTipoComprobante());
            psVenta.setString(3, v.getSerie());
            psVenta.setString(4, v.getNumero());
            psVenta.setDouble(5, v.getTotal());

            psVenta.executeUpdate();

            // Obtener idVenta generado
            rs = psVenta.getGeneratedKeys();
            if (rs.next()) {
                idVentaGenerado = rs.getInt(1);
            }

            // 3. Insertar detalles de la venta
            String sqlDetalle = "INSERT INTO Detalle_Venta (idVenta, idProducto, cantidad, precioUnitario, subtotal) "
                    + "VALUES (?, ?, ?, ?, ?)";

            psDetalle = cn.prepareStatement(sqlDetalle);

            for (DetalleVenta d : v.getDetalles()) {
                psDetalle.setInt(1, idVentaGenerado);
                psDetalle.setInt(2, d.getProducto().getIdProducto());
                psDetalle.setInt(3, d.getCantidad());
                psDetalle.setDouble(4, d.getPrecioUnitario());
                psDetalle.setDouble(5, d.getSubtotal());
                psDetalle.addBatch();
            }

            psDetalle.executeBatch();

            // 4. Confirmar transacción
            cn.commit();

        } catch (Exception e) {
            e.printStackTrace();
            try {
                if (cn != null)
                    cn.rollback(); // ⚠ Revertir si hay error
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (rs != null) rs.close();
                if (psVenta != null) psVenta.close();
                if (psDetalle != null) psDetalle.close();
                if (cn != null) cn.setAutoCommit(true);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }

        return idVentaGenerado;
    }
}
