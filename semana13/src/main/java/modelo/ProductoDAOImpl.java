package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException;

import conexion.SqlServerConexion;
import entidades.Producto;
import interfaces.ProductoDAO;

public class ProductoDAOImpl implements ProductoDAO{
    Connection cn = SqlServerConexion.getConexion();
	@Override
	public Producto buscarPorId(int id) {
		Producto p = null;
	    Connection cn = null;
	    PreparedStatement psm = null;
	    ResultSet rs = null;

	    try {
	        cn = SqlServerConexion.getConexion();
	        String sql = "SELECT * FROM Producto WHERE idProducto = ?";
	        psm = cn.prepareStatement(sql);
	        psm.setInt(1, id);

	        rs = psm.executeQuery();

	        if (rs.next()) {
	            p = new Producto();
	            p.setIdProducto(rs.getInt("idProducto"));
	            p.setNombre(rs.getString("nombre"));
	            p.setPrecio(rs.getDouble("precio"));
	            p.setStock(rs.getInt("stock"));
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

	    return p; // retorna null si no existe
	}

	@Override
		
	public List<Producto> listarProducto() {
		
		 List<Producto> lista = new ArrayList<>();
		    Connection cn = null;
		    PreparedStatement psm = null;
		    ResultSet rs = null;

		    try {
		        cn = SqlServerConexion.getConexion();
		        String sql = "SELECT * FROM Producto";
		        psm = cn.prepareStatement(sql);
		        rs = psm.executeQuery();

		        while (rs.next()) {
		        	Producto p = new Producto();
		            p.setIdProducto(rs.getInt(1));
		            p.setNombre(rs.getString(2));
		            p.setPrecio(rs.getDouble(3));
		            p.setStock(rs.getInt(4));
		            lista.add(p);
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

