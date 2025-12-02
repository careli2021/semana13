package interfaces;

import java.sql.Date;
import java.util.List;

import entidades.Rp_venta_mes;
import entidades.Venta;

public interface VentaDAO {

    int registrar(Venta v);
	
    String   ultimonumventa(String doc);  
    
    List<Rp_venta_mes> Listar_rp_venta_mes(int anno , int mes);
}
