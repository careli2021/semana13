package modelo;   // <-- CAMBIA según tu proyecto

import conexion.SqlServerConexion;
import entidades.Cliente;
import interfaces.ClienteDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {

    private Connection cn;

    public ClienteDAOImpl() {
        cn = SqlServerConexion.getConexion();
    }

    @Override
    public Cliente buscarPorRuc(String ruc) {
        Cliente cli = null;
      System.out.println("======estoy en buscarruc======================");
      System.out.println(ruc);
      
        String sql = "SELECT idCliente, ruc, razonSocial, direccion, telefono "
                   + "FROM Cliente WHERE ruc = ? or razonSocial like ? ";

        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, ruc);
            ps.setString(2, "%" +ruc+ "%");

            System.out.println("======estoy en buscarruc===2==================");
            System.out.println(sql);
            
            ResultSet rs = ps.executeQuery();
            System.out.println("======estoy en buscarruc======3===============");
            System.out.println(ruc);
            
            if (rs.next()) {
                cli = new Cliente();
                cli.setIdCliente(rs.getInt("idCliente"));
                cli.setRuc(rs.getString("ruc"));
                cli.setRazonSocial(rs.getString("razonSocial"));
                cli.setDireccion(rs.getString("direccion"));
                cli.setTelefono(rs.getString("telefono"));
                System.out.println("======estoy en buscarruc=====4================");
                System.out.println(ruc);
                
            }

            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cli;
    }

    // ----------------------------------------------------------
    // OPCIONAL: Registrar cliente nuevo
    // (Útil si luego quieres permitir crear clientes en el sistema)
    // ----------------------------------------------------------
    public int registrar(Cliente c) {
        int filas = 0;
        String sql = "INSERT INTO Cliente (ruc, razonSocial, direccion, telefono) "
                   + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getRuc());
            ps.setString(2, c.getRazonSocial());
            ps.setString(3, c.getDireccion());
            ps.setString(4, c.getTelefono());

            filas = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return filas;
    }

	@Override
	public int createCliente(Cliente cliente) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<Cliente> listCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int actualizarCliente(Cliente cliente) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int eliminarCliente(int id) {
		// TODO Auto-generated method stub
		return 0;
	}
}
