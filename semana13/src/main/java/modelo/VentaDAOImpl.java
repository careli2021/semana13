package modelo;

import conexion.SqlServerConexion;
import entidades.Venta;
import entidades.DetalleVenta;
import entidades.Producto;
import entidades.Rp_venta_mes;
import entidades.Venta;
import interfaces.VentaDAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VentaDAOImpl implements VentaDAO {
	private Connection cn;
	 public VentaDAOImpl() {
	        cn = SqlServerConexion.getConexion();
	    }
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
            String sqlVenta = "INSERT INTO Venta (idcliente, fecha, tipoComprobante, serie, numero, total) "
                    + "VALUES (?,GETDATE(), ?, ?, ?, ?)";

            System.out.println("====================================");
            System.out.println(sqlVenta);
            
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

	public String ultimonumventa(String doc) {
		 Venta ven = null;
	      System.out.println("======estoy en buscaultventa======================");
	      System.out.println(doc);
	      
	        String sql = "select right('000000' + cast( cast(max(numero) as int) + 1 as varchar(6) ), 6) as siguienteNumero "
	                   + "from venta where tipoComprobante = ?";

	        try (PreparedStatement ps = cn.prepareStatement(sql)) {

	            ps.setString(1, doc);

	            System.out.println("======estoy en buscarruc===2==================");
	            System.out.println(sql);
	            
	            ResultSet rs = ps.executeQuery();
	            System.out.println("======estoy en buscarruc======3===============");
	            System.out.println(doc);
	            
	            if (rs.next()) {
	                ven = new Venta();
	                ven.setNumero(rs.getString("siguienteNumero"));
	                System.out.println("======estoy en buscarruc=====4================");
	                System.out.println(doc);
	                
	            }

	            rs.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return ven.getNumero();
	}
	@Override
	public List<Rp_venta_mes> Listar_rp_venta_mes(int anno, int mes) {
	    List<Rp_venta_mes> lista = new ArrayList<>();
	    Connection cn = null;
	    PreparedStatement psm = null;
	    ResultSet rs = null;

	    try {
	        cn = SqlServerConexion.getConexion();
	        
	        // Llamada correcta al procedimiento
	        String sql = "{ call rp_venta(?, ?) }";
	        psm = cn.prepareCall(sql);
	        
	        // Parámetros
	        psm.setInt(1, anno);
	        psm.setInt(2, mes);

	        // Ejecutar
	        rs = psm.executeQuery();

	        while (rs.next()) {

	            Rp_venta_mes ventames = new Rp_venta_mes();

	            ventames.setProducto(rs.getString("producto"));
	            ventames.setCantidad(rs.getInt("cantidad"));
	            ventames.setVenta(rs.getDouble("venta"));
	            ventames.setCantidadVentas(rs.getInt("cantidad_ventas"));
	            ventames.setPrecio(rs.getDouble("precio"));
	            ventames.setStock(rs.getInt("stock"));

	            lista.add(ventames);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (psm != null) psm.close();
	            if (cn != null) cn.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    return lista;
	}


}
