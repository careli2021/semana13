<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registro de Venta</title>

    <!-- AdminLTE & Bootstrap 4 -->
    <link rel="stylesheet" href="<c:url value='/plugins/fontawesome-free/css/all.min.css'/>">
    <link rel="stylesheet" href="<c:url value='/plugins/datatables-bs4/css/dataTables.bootstrap4.min.css'/>">
    <link rel="stylesheet" href="<c:url value='/plugins/datatables-responsive/css/responsive.bootstrap4.min.css'/>">
    <link rel="stylesheet" href="<c:url value='/plugins/datatables-buttons/css/buttons.bootstrap4.min.css'/>">
    <link rel="stylesheet" href="<c:url value='/dist/css/adminlte.min.css'/>">
</head>

<body class="hold-transition sidebar-mini">


 <p> ---------------------------------- </p>
     <table id="example2"  class="table table-bordered table-hover">
                    <thead class="table-blue">
                    <tr>
                        <th>Producto</th>
                        <th>Cantidad</th>
                        <th>Venta</th>
                                              
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="p" items="${maria}">
                        <tr>
                            <td>${p.producto}</td>
                            <td>${p.cantidad}</td>
                            <td>${p.venta}</td>
                            
                           
                        </tr>
                    </c:forEach>
                    </tbody>
       </table>
     
     

<div class="container mt-4 mb-5">







    <h2 class="text-center mb-4">Registro de Venta</h2>

    <!-- MENSAJES -->
    <c:if test="${not empty mensaje}">
        <div class="alert alert-success">${mensaje}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <!-- FORMULARIO PRINCIPAL -->
    <form action="VentaServlet" method="post">

        <!-- DATOS DEL CLIENTE -->
        <fieldset class="border p-3 mb-3 bg-white">
            <legend class="w-auto px-2">Datos del Cliente</legend>

            <div class="row mb-2">
                <div class="col-md-4">
                    <label class="form-label">RUC</label>
                    <div class="input-group">
                        <input type="text" name="ruc" class="form-control"
                               value="<c:out value='${cliente.ruc}'/>">
                        <button type="submit" class="btn btn-primary"
                                name="accion" value="buscarCliente">
                            Buscar
                        </button>
                    </div>
                </div>
            </div>

            <div class="row mb-2">
                <div class="col-md-6">
                    <label class="form-label">Razón Social</label>
                    <input type="text" name="razonSocial" class="form-control"
                           value="<c:out value='${cliente.razonSocial}'/>">
                </div>
                <div class="col-md-6">
                    <label class="form-label">Dirección</label>
                    <input type="text" name="direccion" class="form-control"
                           value="<c:out value='${cliente.direccion}'/>">
                </div>
            </div>
        </fieldset>

        <!-- DATOS GENERALES DE LA VENTA -->
        <fieldset class="border p-3 mb-3 bg-white">
            <legend class="w-auto px-2">Datos del Comprobante</legend>
            <div class="row">
                <div class="col-md-3">
                    <label class="form-label">Tipo</label>
                    <select name="tipoComprobante" class="form-select">
                        <option value="BOLETA"
                            <c:if test="${venta.tipoComprobante == 'BOLETA'}">selected</c:if>>BOLETA</option>
                        <option value="FACTURA"
                            <c:if test="${venta.tipoComprobante == 'FACTURA'}">selected</c:if>>FACTURA</option>
                    </select>
                </div>
                <div class="col-md-3">
                    <label class="form-label">Serie</label>
                    <input type="text" name="serie" class="form-control"
                           value="<c:out value='${venta.serie}'/>">
                </div>
                <div class="col-md-3">
                    <label class="form-label">Número</label>
                    <input type="text" name="numero" class="form-control"
                           value="<c:out value='${venta.numero}'/>">
                </div>
            </div>
        </fieldset>

        <!-- SECCIÓN PRODUCTOS -->
        <fieldset class="border p-3 mb-3 bg-white">
            <legend class="w-auto px-2">Productos</legend>

            <div class="row mb-2">
                <div class="col-md-2">
                    <label class="form-label">Código</label>
                    <input type="text" id="idProducto" name="idProducto"
                           class="form-control" readonly>
                </div>
                <div class="col-md-4">
                    <label class="form-label">Producto</label>
                    <input type="text" id="nombreProducto" class="form-control" readonly>
                </div>
                <div class="col-md-2">
                    <label class="form-label">Precio</label>
                    <input type="text" id="precioProducto" class="form-control" readonly>
                </div>
                <div class="col-md-2">
                    <label class="form-label">Stock</label>
                    <input type="text" id="stockProducto" class="form-control" readonly>
                </div>
                <div class="col-md-2 d-flex align-items-end">
                    <!-- Botón que abre el modal -->
                    <button type="button" class="btn btn-secondary w-100"
                            data-bs-toggle="modal" data-bs-target="#modalProductos">
                        Buscar producto
                    </button>
                </div>
            </div>

            <div class="row mb-2">
                <div class="col-md-2">
                    <label class="form-label">Cantidad</label>
                    <input type="number" name="cantidad" class="form-control"
                           min="1" value="1">
                </div>
                <div class="col-md-2 d-flex align-items-end">
                    <button type="submit" class="btn btn-primary"
                            name="accion" value="agregarDetalle">
                        Agregar al detalle
                    </button>
                </div>
            </div>
        </fieldset>

        <!-- DETALLE DE LA VENTA -->
        <fieldset class="border p-3 mb-3 bg-white">
            <legend class="w-auto px-2">Detalle de la Venta</legend>

            <table class="table table-bordered table-sm align-middle">
                <thead class="table-light">
                <tr>
                    <th>#</th>
                    <th>Producto</th>
                    <th>Precio</th>
                    <th>Cant.</th>
                    <th>Subtotal</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="d" items="${carrito}" varStatus="st">
                    <tr>
                        <td>${st.index + 1}</td>
                        <td>${d.producto.nombre}</td>
                        <td>${d.precioUnitario}</td>
                        <td>${d.cantidad}</td>
                        <td>${d.subtotal}</td>
                        <td>
                            <a href="VentaServlet?accion=eliminarDetalle&index=${st.index}"
                               class="btn btn-danger btn-sm">
                                X
                            </a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty carrito}">
                    <tr>
                        <td colspan="6" class="text-center text-muted">
                            No se han agregado productos.
                        </td>
                    </tr>
                </c:if>
                </tbody>
                <tfoot>
                <tr>
                    <th colspan="4" class="text-end">TOTAL</th>
                    <th colspan="2">${total}</th>
                </tr>
                </tfoot>
            </table>
        </fieldset>

        <!-- BOTÓN GRABAR VENTA -->
        <div class="text-end">
            <button type="submit" class="btn btn-success btn-lg"
                    name="accion" value="grabarVenta">
                Grabar Venta
            </button>
        </div>
        
        <div class="text-end">
            <button type="submit" class="btn btn-success btn-lg"
                    name="accion" value="grabarVenta">
                Grabar Venta
            </button>
        </div>

    </form>
</div>

<!-- MODAL DE PRODUCTOS -->
<div class="modal fade" id="modalProductos" tabindex="-1"
     aria-labelledby="modalProductosLabel" aria-hidden="true">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="modalProductosLabel">Seleccionar Producto</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"
                        aria-label="Cerrar"></button>
            </div>
            <div class="modal-body">

                <table class="table table-striped table-hover table-sm">
                    <thead class="table-light">
                    <tr>
                        <th>Código</th>
                        <th>Nombre</th>
                        <th>Precio</th>
                        <th>Stock</th>
                        <th></th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="p" items="${listaProductos}">
                        <tr>
                            <td>${p.idProducto}</td>
                            <td>${p.nombre}</td>
                            <td>${p.precio}</td>
                            <td>${p.stock}</td>
                            <td>
                                <button type="button"
                                        class="btn btn-sm btn-success btn-seleccionar-producto"
                                        data-id="${p.idProducto}"
                                        data-nombre="${p.nombre}"
                                        data-precio="${p.precio}"
                                        data-stock="${p.stock}">
                                    Seleccionar
                                </button>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>

            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary"
                        data-bs-dismiss="modal">Cerrar</button>
            </div>
        </div>
        
        
    </div>
    
    
</div>
    <!-- jQuery -->
<script src="<c:url value='/plugins/jquery/jquery.min.js'/>"></script>
<!-- Bootstrap 4 -->
<script src="<c:url value='/plugins/bootstrap/js/bootstrap.bundle.min.js'/>"></script>

<!-- DataTables & plugins -->
<script src="<c:url value='/plugins/datatables/jquery.dataTables.min.js'/>"></script>
<script src="<c:url value='/plugins/datatables-bs4/js/dataTables.bootstrap4.min.js'/>"></script>
<script src="<c:url value='/plugins/datatables-responsive/js/dataTables.responsive.min.js'/>"></script>
<script src="<c:url value='/plugins/datatables-responsive/js/responsive.bootstrap4.min.js'/>"></script>
<script src="<c:url value='/plugins/datatables-buttons/js/dataTables.buttons.min.js'/>"></script>
<script src="<c:url value='/plugins/datatables-buttons/js/buttons.bootstrap4.min.js'/>"></script>
<script src="<c:url value='/plugins/jszip/jszip.min.js'/>"></script>
<script src="<c:url value='/plugins/pdfmake/pdfmake.min.js'/>"></script>
<script src="<c:url value='/plugins/pdfmake/vfs_fonts.js'/>"></script>
<script src="<c:url value='/plugins/datatables-buttons/js/buttons.html5.min.js'/>"></script>
<script src="<c:url value='/plugins/datatables-buttons/js/buttons.print.min.js'/>"></script>
<script src="<c:url value='/plugins/datatables-buttons/js/buttons.colVis.min.js'/>"></script>

<!-- AdminLTE App -->
<script src="<c:url value='/dist/js/adminlte.min.js'/>"></script>


   
   <script>
document.addEventListener("DOMContentLoaded", function () {

    // Delegamos el click para todos los botones "Seleccionar"
    const tabla = document.querySelector("#modalProductos");
    
    tabla.addEventListener("click", function (e) {
        const btn = e.target;
        
        // Verificamos que se haya hecho click en un botón con la clase correcta
        if (btn.classList.contains("btn-seleccionar-producto")) {
            const id = btn.getAttribute("data-id");
            const nombre = btn.getAttribute("data-nombre");
            const precio = btn.getAttribute("data-precio");
            const stock = btn.getAttribute("data-stock");

            // Asignamos a los inputs del formulario principal
            document.getElementById("idProducto").value = id;
            document.getElementById("nombreProducto").value = nombre;
            document.getElementById("precioProducto").value = precio;
            document.getElementById("stockProducto").value = stock;

            // Ocultar el modal después de seleccionar (opcional)
            const modalElement = document.getElementById("modalProductos");
            const modalInstance = bootstrap.Modal.getInstance(modalElement);
            modalInstance.hide();
        }
    });

});
</script>

<script>
  $(function () {
    $("#example1").DataTable({
      "responsive": true, "lengthChange": false, "autoWidth": false,
      "buttons": ["copy", "csv", "excel", "pdf", "print", "colvis"]
    }).buttons().container().appendTo('#example1_wrapper .col-md-6:eq(0)');
    $('#example2').DataTable({
      "paging": true,
      "lengthChange": false,
      "searching": false,
      "ordering": true,
      "info": true,
      "autoWidth": false,
      "responsive": true,
    });
  });
</script>



   
   
   </body>  
   
   </html>
   
   