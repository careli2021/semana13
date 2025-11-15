package interfaces;

import java.util.List;

import entidades.Producto;

public interface ProductoDAO {

    Producto buscarPorId(int id);
    List<Producto> listarProducto();

}
