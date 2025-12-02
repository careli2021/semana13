package entidades;

public class Rp_venta_mes {
	private String producto;
    private int cantidad;
    private double venta;
    private int cantidadVentas; 
    private double precio;
    private int stock;
	public Rp_venta_mes(String producto, int cantidad, double venta, int cantidadVentas, double precio, int stock) {
		super();
		this.producto = producto;
		this.cantidad = cantidad;
		this.venta = venta;
		this.cantidadVentas = cantidadVentas;
		this.precio = precio;
		this.stock = stock;
	}
	public Rp_venta_mes() {
		super();
	}
	public String getProducto() {
		return producto;
	}
	public void setProducto(String producto) {
		this.producto = producto;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public double getVenta() {
		return venta;
	}
	public void setVenta(double venta) {
		this.venta = venta;
	}
	public int getCantidadVentas() {
		return cantidadVentas;
	}
	public void setCantidadVentas(int cantidadVentas) {
		this.cantidadVentas = cantidadVentas;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
    
    
}
