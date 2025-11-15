package entidades;

import java.sql.Date;
import java.util.List;

public class Venta {
    private int idVenta;
    private Cliente cliente;
    private Date fecha;
    private String tipoComprobante;
    private String serie;
    private String numero;
    private double total;
    private List<DetalleVenta> detalles;
    // getters y setters
	public Venta(int idVenta, Cliente cliente, Date fecha, String tipoComprobante, String serie, String numero,
			double total, List<DetalleVenta> detalles) {
		super();
		this.idVenta = idVenta;
		this.cliente = cliente;
		this.fecha = fecha;
		this.tipoComprobante = tipoComprobante;
		this.serie = serie;
		this.numero = numero;
		this.total = total;
		this.detalles = detalles;
	}
	public Venta() {
		super();
	}
	public int getIdVenta() {
		return idVenta;
	}
	public void setIdVenta(int idVenta) {
		this.idVenta = idVenta;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public String getTipoComprobante() {
		return tipoComprobante;
	}
	public void setTipoComprobante(String tipoComprobante) {
		this.tipoComprobante = tipoComprobante;
	}
	public String getSerie() {
		return serie;
	}
	public void setSerie(String serie) {
		this.serie = serie;
	}
	public String getNumero() {
		return numero;
	}
	public void setNumero(String numero) {
		this.numero = numero;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}
	public List<DetalleVenta> getDetalles() {
		return detalles;
	}
	public void setDetalles(List<DetalleVenta> detalles) {
		this.detalles = detalles;
	}
    
    
}
