package servlet;

import entidades.Cliente;
import entidades.DetalleVenta;
import entidades.Producto;
import entidades.Rp_venta_mes;
import entidades.Venta;
import interfaces.ClienteDAO;
import interfaces.ProductoDAO;
import interfaces.VentaDAO;
import modelo.ClienteDAOImpl;
import modelo.ProductoDAOImpl;
import modelo.VentaDAOImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/VentaServlet")
public class VentaServlet extends HttpServlet {

    private ClienteDAO clienteDAO = new ClienteDAOImpl();
    private ProductoDAO productoDAO = new ProductoDAOImpl();
    private VentaDAO ventaDAO = new VentaDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        procesar(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        procesar(req, resp);
    }

    private void procesar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String accion = req.getParameter("accion");
        if (accion == null) {
            accion = "inicio";
        }

        HttpSession sesion = req.getSession();

        // Carrito en sesión
        @SuppressWarnings("unchecked")
        List<DetalleVenta> carrito = (List<DetalleVenta>) sesion.getAttribute("carrito");
        if (carrito == null) {
            carrito = new ArrayList<>();
        }

        try {
            switch (accion) {

                case "buscarCliente":
                    buscarCliente(req, sesion);
                    break;

                case "agregarDetalle":
                    agregarDetalle(req, carrito, sesion);
                    break;

                case "eliminarDetalle":
                    eliminarDetalle(req, carrito, sesion);
                    break;

                case "grabarVenta":
                    grabarVenta(req, sesion, carrito);
                    // después de grabar, limpiamos carrito en grabarVenta()
                    carrito = (List<DetalleVenta>) sesion.getAttribute("carrito");
                    if (carrito == null) carrito = new ArrayList<>();
                    break;

                case "inicio":
                default:
                    // no hace nada especial, solo muestra el formulario vacío
                    break;
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Ocurrió un error: " + e.getMessage());
        }

        // Total de la venta (para el JSP)
        double total = 0.0;
        for (DetalleVenta d : carrito) {
            total += d.getSubtotal();
        }

        // Volver a guardar carrito en sesión
        sesion.setAttribute("carrito", carrito);

        // Atributos para la vista
        req.setAttribute("total", total);
        req.setAttribute("carrito", carrito);

        // Cliente actual (si existe en sesión)
        Cliente clienteActual = (Cliente) sesion.getAttribute("clienteActual");
        if (clienteActual != null) {
            req.setAttribute("cliente", clienteActual);
        }

        // Lista de productos para el modal
        req.setAttribute("listaProductos", productoDAO.listarProducto());

        VentaDAOImpl objdao = new VentaDAOImpl();
        List<Rp_venta_mes> objdata = objdao.Listar_rp_venta_mes(2025, 11);
        
        
        
       List<Cliente> data1 = new ArrayList<>();
        
       Cliente objcli = new Cliente();
       objcli.setIdCliente(1);
       objcli.setRuc("101010101012");
       objcli.setRazonSocial("Carlos cueto");
       
       data1.add(objcli);
       Cliente objcli2 = new Cliente();
       objcli2.setIdCliente(2);
       objcli2.setRuc("20202020202");
       objcli2.setRazonSocial("Manuel Prada");
       
       data1.add(objcli2); 
        
        req.setAttribute("maria",objdata);
        // Redirigir siempre a venta.jsp
        req.getRequestDispatcher("principal.jsp").forward(req, resp);
    }

    // ==================== ACCIONES ====================

    private void buscarCliente(HttpServletRequest req, HttpSession sesion) {
        String ruc = req.getParameter("ruc");
        if (ruc == null || ruc.trim().isEmpty()) {
            req.setAttribute("error", "Ingrese un RUC para buscar.");
            return;
        }
        System.out.println("===========================================");
       System.out.println(ruc);
        Cliente cli = clienteDAO.buscarPorRuc(ruc);
        if (cli == null) {
            req.setAttribute("error", "Cliente no encontrado. Debe estar registrado en la BD.");
        } else {
            // Guardamos el cliente en sesión y request
            sesion.setAttribute("clienteActual", cli);
            req.setAttribute("cliente", cli);
        }
        String bol = req.getParameter("tipoComprobante");
        String nroven = ventaDAO.ultimonumventa(bol);
        Venta ven = new Venta();
        ven.setTipoComprobante(bol);
        ven.setNumero(nroven);
        req.setAttribute("venta", ven);
        
    }

    private void agregarDetalle(HttpServletRequest req, List<DetalleVenta> carrito, HttpSession sesion) {

        String idProdStr = req.getParameter("idProducto");
        String cantStr = req.getParameter("cantidad");

        if (idProdStr == null || idProdStr.isEmpty()) {
            req.setAttribute("error", "Seleccione un producto desde el botón 'Buscar producto'.");
            return;
        }

        int idProducto = Integer.parseInt(idProdStr);
        int cantidad = 1;

        try {
            cantidad = Integer.parseInt(cantStr);
        } catch (NumberFormatException e) {
            cantidad = 1;
        }

        if (cantidad <= 0) {
            req.setAttribute("error", "La cantidad debe ser mayor a cero.");
            return;
        }

        Producto p = productoDAO.buscarPorId(idProducto);
        //ejemplo cambio 
        
        if (p == null) {
            req.setAttribute("error", "Producto no encontrado en la base de datos.");
            return;
        }

        // Crear detalle
        DetalleVenta d = new DetalleVenta();
        d.setProducto(p);
        d.setCantidad(cantidad);
        d.setPrecioUnitario(p.getPrecio());
        d.setSubtotal(p.getPrecio() * cantidad);

        carrito.add(d);
        sesion.setAttribute("carrito", carrito);
    }

    private void eliminarDetalle(HttpServletRequest req, List<DetalleVenta> carrito, HttpSession sesion) {

        String indexStr = req.getParameter("index");
        if (indexStr == null) return;

        int index = Integer.parseInt(indexStr);
        if (index >= 0 && index < carrito.size()) {
            carrito.remove(index);
        }

        sesion.setAttribute("carrito", carrito);
    }

    private void grabarVenta(HttpServletRequest req, HttpSession sesion, List<DetalleVenta> carrito) {

        // Validar cliente
        Cliente clienteActual = (Cliente) sesion.getAttribute("clienteActual");
        if (clienteActual == null) {
            req.setAttribute("error", "Primero busque y seleccione un cliente.");
            return;
        }

        // Validar carrito
        if (carrito == null || carrito.isEmpty()) {
            req.setAttribute("error", "Debe agregar al menos un producto al detalle.");
            return;
        }

        // Datos de cabecera
        String tipoComprobante = req.getParameter("tipoComprobante");
        String serie = req.getParameter("serie");
        String numero = req.getParameter("numero");

        // Calcular total
        double total = 0.0;
        for (DetalleVenta d : carrito) {
            total += d.getSubtotal();
        }

        // Crear objeto Venta
        Venta v = new Venta();
        v.setCliente(clienteActual);
        v.setTipoComprobante(tipoComprobante);
        v.setSerie(serie);
        v.setNumero(numero);
        v.setTotal(total);
        v.setDetalles(new ArrayList<>(carrito));  // copiamos la lista

        // Registrar en BD
        int idVenta = ventaDAO.registrar(v);

        if (idVenta > 0) {
            req.setAttribute("mensaje", "Venta registrada correctamente. Código: " + idVenta);
            // Limpiar carrito y cliente de sesión
            sesion.removeAttribute("carrito");
            sesion.removeAttribute("clienteActual");
        } else {
            req.setAttribute("error", "No se pudo registrar la venta.");
        }
    }
}
