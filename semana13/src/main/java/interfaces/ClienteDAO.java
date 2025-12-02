package interfaces;

import java.util.List;

import entidades.Cliente;
import entidades.Producto;

public interface ClienteDAO {
	
	Cliente buscarPorRuc(String ruc);
	
    public int createCliente(Cliente cliente); 
	
	public List<Cliente> listCliente();
	
	public int   actualizarCliente(Cliente cliente); // actualiza  retorna 0 o 1
	
	public int eliminarCliente(int id );  // eliminarProducto(2);  esto retorna  1
	
	
	
}
