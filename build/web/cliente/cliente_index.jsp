<%-- 
    Document   : cliente_index
    Created on : 11/07/2024, 20:41:44
    Author     : User
--%>

<%@page import="Modelo.TiposIncidencias"%>
<%@page import="ModeloDAO.TiposIncidenciasDAO"%>
<%@page import="Modelo.Equipo"%>
<%@page import="ModeloDAO.EquipoDAO"%>
<%@page import="Modelo.EstadosIncidencias"%>
<%@page import="ModeloDAO.EstadosIncidenciasDAO"%>
<%@page import="Modelo.CategoriasIncidencias"%>
<%@page import="ModeloDAO.CategoriasIncidenciasDAO"%>
<%@page import="ModeloDAO.IncidenciaDAO"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Iterator"%>
<%@page import="Modelo.Incidencia"%>
<%@page import="java.sql.Date"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="ModeloDAO.UsuarioDAO"%>
<%@page import="Modelo.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession sessionn = request.getSession(false); // Obtener la sesión si existe
    if (sessionn == null || sessionn.getAttribute("nombreUsuarioSesion") == null) {
        response.sendRedirect("login.jsp"); // Redirigir a la página de inicio de sesión
        return; // Terminar la ejecución de la página
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Panel de Usuario</title>
        <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
        <link href="cliente/styles_usuario.css" rel="stylesheet">
        <link rel="icon" type="image/png" href="img\3cf01029-2f31-4ffe-93e0-3d750644ecb9.png">
        <link href="styles_usuario.css" rel="stylesheet"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
        <style>
            .btn-custom {
                background-color: #4CAF50;
                color: white;
            }
            .form-inline {
                display: flex;
                flex-direction: column;
                align-items: center;
            }
            .form-inline small {
                margin-top: 0.5rem;
                text-align: center;
            }
        </style>
    </head>
    <body>

        <nav class="navbar navbar-expand-lg navbar-light bg-light">
            <a class="navbar-brand" href="" style="height: 90px;">
                <img src="img/maki.png" alt="Logo">
            </a>
            <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse d-flex justify-content-between" id="navbarNav">
                <div class="navbar-text-container">
                    <div class="navbar-text">
                        Hola, <%= session.getAttribute("nombreUsuarioSesion")%>
                    </div>
                </div>
                <ul class="navbar-nav mr-auto">
                    <li class="nav-item">
                        <a class="btn btn-outline-success my-2 my-sm-0 shake-on-hover" id="modalAgregarNuevaIncidencia" data-toggle="modal" data-target="#nuevaIncidenciaModal">
                            Agregar Incidencia
                        </a>
                    </li>
                </ul>
                <ul class="navbar-nav d-flex align-items-center justify-content-center">
                    <li class="nav-item text-center">
                        <form class="form-inline my-2 my-lg-0 d-inline-block" action="Controlador">
                            <input class="form-control mr-sm-2" type="text" placeholder="Buscar Incidencia" name="txtIncidenciasGeneral" aria-label="Search" style="width: 300px;">
                            <input type="hidden" name="accion" value="buscarIncidenciaPorTodasClienteWeb">
                            <button class="btn btn-outline-success my-2 my-sm-0 shake-on-hover" type="submit">Buscar</button>
                        </form>
                    </li>
                    <li class="nav-item text-center">
                        <button class="btn btn-outline-success my-2 my-sm-0 d-inline-block shake-on-hover" type="button" data-toggle="modal" data-target="#editarPerfilModalUsuario">
                            Configuración de Perfil
                        </button>
                    </li>
                    <li class="nav-item text-center">
                        <a class="btn btn-outline-success my-2 my-sm-0 d-inline-block shake-on-hover" href="Controlador?accion=CerrarSesion">
                            Cerrar Sesión
                        </a>
                    </li>
                </ul>
            </div>
        </nav>


        <div class="container-fluid mt-3">
            <!-- Filtros de búsqueda -->
            <div class="row mt-3 justify-content-center">
                <div class="col-md-3">      
                    <form action="Controlador" method="GET" class="form">
                        <div class="form-group">
                            <input type="text" class="form-control mb-2" placeholder="Buscar por Título de la Incidencia" name="txtTitulo">
                        </div>
                        <input type="hidden" name="accion" value="buscarIncidenciaPorTituloClienteWeb">
                        <button type="submit" class="btn btn-warning btn-block">Buscar</button>
                    </form>
                </div>
                <div class="col-md-3">
                    <form action="Controlador" method="GET" class="form">
                        <div class="form-group">
                            <select class="form-control" id="Categoria" name="txtCat">
                                <option value="" disabled selected>Buscar por Categoria de la Incidencia</option>
                                <%
                                    CategoriasIncidenciasDAO ciiidao = new CategoriasIncidenciasDAO();
                                    List<CategoriasIncidencias> listae33 = ciiidao.listarCategoriasIncidentes();
                                    Iterator<CategoriasIncidencias> iteratttt = listae33.iterator();
                                    CategoriasIncidencias too = null;
                                    while (iteratttt.hasNext()) {
                                        too = iteratttt.next();
                                %>
                                <option value="<%= too.getCat_id()%>"><%= too.getCat_nombre()%></option>
                                <% }%>
                            </select>
                        </div>
                        <input type="hidden" name="accion" value="buscarIncidenciaPorCategoriaClienteWeb">
                        <button type="submit" class="btn btn-warning btn-block">Buscar</button>
                    </form>
                </div>
                <div class="col-md-3">
                    <form action="Controlador" method="GET" class="form">
                        <div class="form-group">
                            <select class="form-control" id="EstadoBuscar" name="txtEstado" required>
                                <option value="" disabled selected>Buscar por Estado de la Incidencia</option>
                                <%
                                    EstadosIncidenciasDAO eeiidao = new EstadosIncidenciasDAO();
                                    List<EstadosIncidencias> listaeeiidao = eeiidao.listarEstadosIncidencias();
                                    Iterator<EstadosIncidencias> tiii = listaeeiidao.iterator();
                                    EstadosIncidencias eiei = null;
                                    while (tiii.hasNext()) {
                                        eiei = tiii.next();
                                %>
                                <option value="<%= eiei.getEst_inc_id()%>"><%= eiei.getEst_inc_tipo()%></option>
                                <% }%>
                            </select>
                        </div>
                        <input type="hidden" name="accion" value="buscarIncidenciaPorEstadoClienteWeb">
                        <button type="submit" class="btn btn-warning btn-block">Buscar</button>
                    </form>
                </div>
                <div class="col-md-3">
                    <form action="Controlador" method="GET" class="form">
                        <div class="form-group d-flex align-items-center">
                            <label for="fechaInicio" class="mr-2">Desde:</label>
                            <input type="date" class="form-control mb-2" placeholder="Fecha Inicio" name="txtfechaInicio">
                        </div>
                        <div class="form-group d-flex align-items-center">
                            <label for="fechaFin" class="mr-2">Hasta:</label>
                            <input type="date" class="form-control mb-2" placeholder="Fecha Fin" name="txtfechaFin">
                        </div>
                        <input type="hidden" name="accion" value="buscarIncidenciaPorFechaClienteWeb">
                        <button type="submit" class="btn btn-warning btn-block">Buscar</button>
                    </form>
                </div>
                <div class="mb-4">
                    <form action="Controlador" method="GET" class="form-inline">
                        <input type="hidden" name="accion" value="verTodosIncidenciaClienteWeb">
                        <button type="submit" class="btn btn-custom" style="background-color: #4CAF50; color: white;">Ver Todas Mis Incidencias</button>
                    </form>
                </div>
                <div class="container mt-0">
                    <div class="container mt-4">
                        <div class="row">
                            <!-- Primer formulario en columna -->
                            <div class="col-12 col-md-4 mb-3">
                                <div class="card">
                                    <form action="Controlador" method="GET" class="form-inline">
                                        <input type="hidden" name="accion" value="generarPDFTodasIncidenciasCliente">
                                        <input type="hidden" name="id" value="<%= session.getAttribute("id_usuario_sesion")%>">
                                        <button type="submit" class="btn btn-custom w-100 mb-2">Generar PDF</button>
                                        <small>Incidencias Culminadas</small>
                                    </form>
                                </div>
                            </div>
                            <!-- Segundo formulario en columna -->
                            <div class="col-12 col-md-4 mb-3">
                                <div class="card">
                                    <form action="Controlador" method="GET" class="form-inline">
                                        <input type="hidden" name="accion" value="generarPDFTodasIncidenciasClienteEnviadas">
                                        <input type="hidden" name="id" value="<%= session.getAttribute("id_usuario_sesion")%>">
                                        <button type="submit" class="btn btn-custom w-100 mb-2">Generar PDF</button>
                                        <small>Incidencias Enviadas</small>
                                    </form>
                                </div>
                            </div>
                            <!-- Tercer formulario en columna -->
                            <div class="col-12 col-md-4 mb-3">
                                <div class="card">
                                    <form action="Controlador" method="GET" class="form-inline">
                                        <input type="hidden" name="accion" value="generarPDFTodasIncidenciasClienteEspera">
                                        <input type="hidden" name="id" value="<%= session.getAttribute("id_usuario_sesion")%>">
                                        <button type="submit" class="btn btn-custom w-100 mb-2">Generar PDF</button>
                                        <small>Incidencias en Espera</small>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Tarjetas de incidencias -->
            <div class="row mt-3">
                <%
                    Integer cli_id = (Integer) session.getAttribute("id_usuario_sesion");
                    String inc = request.getParameter("txtIncidenciasGeneral");
                    String fecha_inicio = request.getParameter("txtfechaInicio");
                    String fecha_fin = request.getParameter("txtfechaFin");
                    String cat_idd = request.getParameter("txtCat");
                    String titulo = request.getParameter("txtTitulo");
                    String inc_est = request.getParameter("txtEstado");
                    IncidenciaDAO iidao = new IncidenciaDAO();
                    List<Incidencia> listaI;

                    if (fecha_inicio != null && !fecha_inicio.isEmpty() && fecha_fin != null && !fecha_fin.isEmpty()) {
                        listaI = iidao.buscarIncidenciaPorFechaCliente(fecha_inicio, fecha_fin, cli_id);
                        fecha_fin = null;
                        fecha_inicio = null;
                    } else if (cat_idd != null && !cat_idd.isEmpty()) {
                        listaI = iidao.buscarIncidenciaPorCategoriaCliente(cat_idd, cli_id);
                        cat_idd = null;
                    } else if (titulo != null && !titulo.isEmpty()) {
                        listaI = iidao.buscarIncidenciaPorTituloCliente(titulo, cli_id);
                        titulo = null;
                    } else if (inc_est != null && !inc_est.isEmpty()) {
                        listaI = iidao.buscarIncidenciaPorEstadoCliente(inc_est, cli_id);
                        inc_est = null;
                    } else if (inc != null && !inc.isEmpty()) {
                        listaI = iidao.buscarTodasLasIncidencias(inc);
                        inc = null;
                    } else {
                        listaI = iidao.IncidenciaCliente(cli_id);
                    }
                    if (listaI.isEmpty()) {
                %>
                <div class="col-lg-4 col-md-6 mb-4">
                    <div class="card shadow d-flex flex-column">
                        <div class="card-body text-center">
                            <h3>No Se Encontraron Incidencias</h3>
                        </div>
                    </div>
                </div>
                <%} else {
                    Iterator<Incidencia> iiter = listaI.iterator();
                    Incidencia iii = null;
                    while (iiter.hasNext()) {
                        iii = iiter.next();
                %>
                <div class="col-lg-4 col-md-6 mb-4">
                    <div class="card shadow">
                        <div class="card-body">
                            <div class="help-icon">
                                <i class="fas fa-info-circle"></i>
                                <div class="help-messages">
                                    <span class="help-message">El estado "en espera" quiere decir que su incidencia aún no fue asignada a ningún técnico.</span>
                                    <span class="help-message">El estado "enviada" quiere decir que su incidencia ya fue asignada a un técnico y debe esperar su respuesta.</span>
                                    <span class="help-message">El estado "realizada" quiere decir que su incidencia ya fue solucionada por un técnico.</span>
                                </div>
                            </div>
                            <p><strong>Titulo:</strong> <%= iii.getInc_titulo()%></p>
                            <p><strong>Fecha de Creacion:</strong> <%= iii.getInc_fecha_crecaion()%></p>
                            <p><strong>Cliente:</strong> <%= iii.getNombre_usuario()%></p>
                            <p><strong>Estado:</strong> <%= iii.getInc_est_nombre()%></p>
                            <% if (iii.getInc_tec() > 0) {%>
                            <p><strong>Técnico:</strong> <%= iii.getNombre_tecnico()%></p>
                            <% } else { %>
                            <p><strong>Técnico:</strong> No asignado</p>
                            <% }%>
                            <% if (iii.getInc_solucion() != null) {%>
                            <p><strong>Solución:</strong> <%= iii.getInc_solucion()%></p>
                            <% }%>
                            <p><strong>Equipo:</strong> <%= iii.getNombre_equipo()%> </p>
                            <p><strong>Tipo:</strong> <%= iii.getInc_tip_nombre()%></p>
                            <p><strong>Categoria:</strong> <%= iii.getInc_cat_nombre()%></p>
                            <p><strong>Descripción:</strong> <%= iii.getInc_descripcion()%></p>
                            <%
                                Integer cli_idd = (Integer) session.getAttribute("id_usuario_sesion");
                                Integer calificacion = iii.getInc_calificacion();
                                if (iii.getEst_inc_id() != 2 && iii.getEst_inc_id() != 1 && (calificacion == null || calificacion == 0) && (iii.getInc_usu() == cli_idd)) {
                            %>
                            <button type="button" class="btn btn-warning my-2 my-sm-0" data-toggle="modal" data-target="#calificarIncidenciaModal<%= iii.getInc_id()%>" data-incidencia="<%= iii.getInc_titulo()%>" >Calificar</button>
                            <%
                            } else if ((iii.getEst_inc_id() == 3) && (calificacion != null || calificacion != 0)) {
                            %>
                            <div class="star-rating">
                                <p><strong>:Calificacion</strong></p>
                                <div class="stars-outer">
                                    <div class="stars-inner" style="width: <%= (calificacion * 20)%>%;"></div>
                                </div>
                            </div>
                            <%
                            } else if ((iii.getEst_inc_id() == 3) && (iii.getInc_usu() != cli_idd) && (calificacion == null)) {
                            %>
                            <div class="">
                                <p><strong>Calificacion:</strong></p>
                                <div class="">
                                    <p>El usuario no ha calificado todavia.</p>
                                </div>
                            </div>
                            <%
                            } else if ((iii.getEst_inc_id() != 3) && (iii.getInc_usu() == cli_idd)) {
                            %>
                            <button type="button" class="btn btn-outline-success my-2 my-sm-0" data-toggle="modal" data-target="#editarIncidenciaModal<%= iii.getInc_id()%>" data-incidencia="<%= iii.getInc_titulo()%>" >Editar Incidencia</button>
                            <%
                                }
                            %>

                        </div>
                    </div>
                </div>
                <!-- Modal de Edición de Incidencia -->
                <div class="modal fade" id="editarIncidenciaModal<%= iii.getInc_id()%>" tabindex="-1" role="dialog" aria-labelledby="editarIncidenciaModalLabel" aria-hidden="true">
                    <div class="modal-dialog" role="document">
                        <div class="modal-content">
                            <div class="modal-header">
                                <h5 class="modal-title" id="editarIncidenciaModalLabel">Editar Incidencia</h5>
                                <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                    <span aria-hidden="true">&times;</span>
                                </button>
                            </div>
                            <div class="modal-body">
                                <form id="editarIncidenciaForm" action="Controlador" method="GET">
                                    <input type="hidden" name="idInc" value="<%= iii.getInc_id()%>">
                                    <div class="form-group">
                                        <label for="editarTitulo">Título de la Incidencia</label>
                                        <input type="text" class="form-control" id="editarTitulo" name="editarTitulo" value="<%= iii.getInc_titulo()%>">
                                    </div>
                                    <div class="form-group">
                                        <label for="editarDescripcion">Descripción de la Incidencia</label>
                                        <textarea class="form-control" id="editarDescripcion" name="editarDescripcion" rows="3"><%= iii.getInc_descripcion()%></textarea>
                                    </div>
                                    <div class="form-group">
                                        <label for="equipoEditar">Equipo</label>
                                        <select class="form-control" id="equipoEditar<%= iii.getEqu_id()%>" name="txtEquii">
                                            <%
                                                EquipoDAO eqdao = new EquipoDAO();
                                                List<Equipo> listaeq = eqdao.listarEquipo();
                                                Iterator<Equipo> iteratorrr = listaeq.iterator();
                                                Equipo eq = null;
                                                int equipoSeleccionadoId = iii.getEqu_id(); // Obtén el ID del equipo seleccionado
                                                while (iteratorrr.hasNext()) {
                                                    eq = iteratorrr.next();
                                            %>
                                            <option value="<%= eq.getEqu_id()%>" <%= eq.getEqu_id() == equipoSeleccionadoId ? "selected" : ""%>><%= eq.getEqu_nombre()%></option>
                                            <% }%>
                                        </select>
                                    </div>
                                    <div class="form-group">
                                        <label for="estadoEditar">Tipo de Incidencia</label>
                                        <select class="form-control" id="tipoEditar" value="<%= iii.getEst_inc_id()%>" name="txtTipp">
                                            <%
                                                TiposIncidenciasDAO tidao = new TiposIncidenciasDAO();
                                                List<TiposIncidencias> listae2 = tidao.listarTiposIncidencias();
                                                Iterator<TiposIncidencias> iteratt = listae2.iterator();
                                                TiposIncidencias tt = null;
                                                while (iteratt.hasNext()) {
                                                    tt = iteratt.next();
                                            %>
                                            <option value="<%= tt.getTip_id()%>" <%= tt.getTip_id() == iii.getTip_id() ? "selected" : ""%>><%= tt.getTip_nombre()%></option>
                                            <% }%>
                                        </select>
                                    </div>
                                    <div class="form-group">
                                        <label for="categoriaEditar">Categoria de Incidencia</label>
                                        <select class="form-control" id="categoriaEditar<%= iii.getEst_inc_id()%>" name="txtCatt">
                                            <%
                                                CategoriasIncidenciasDAO ciidao = new CategoriasIncidenciasDAO();
                                                List<CategoriasIncidencias> listae3 = ciidao.listarCategoriasIncidentes();
                                                Iterator<CategoriasIncidencias> iterattt = listae3.iterator();
                                                CategoriasIncidencias to = null;
                                                int categoriaSeleccionadoId = iii.getCat_id();
                                                while (iterattt.hasNext()) {
                                                    to = iterattt.next();
                                            %>
                                            <option value="<%= to.getCat_id()%>" <%= to.getCat_id() == categoriaSeleccionadoId ? "selected" : ""%>><%= to.getCat_nombre()%></option>
                                            <% }%>
                                        </select>
                                    </div>
                                    <input type="hidden" name="accion" value="editarIncidenciasClienteWeb">
                                    <button type="submit" class="btn btn-primary">Guardar Cambios</button>
                                </form>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Modal Calificar Incidencia -->
                <div class="modal fade" id="calificarIncidenciaModal<%= iii.getInc_id()%>" tabindex="-1" role="dialog" aria-labelledby="calificarIncidenciaModalLabel<%= iii.getInc_id()%>" aria-hidden="true">
                    <div class="modal-dialog" role="document">
                        <div class="modal-content">
                            <div class="modal-header">
                                <h5 class="modal-title" id="calificarIncidenciaModalLabel<%= iii.getInc_id()%>">Calificar Incidencia</h5>
                                <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                    <span aria-hidden="true">&times;</span>
                                </button>
                            </div>
                            <form action="Controlador" method="GET">
                                <input type="hidden" name="id" value="<%= iii.getInc_id()%>" readonly>
                                <div class="modal-body">
                                    <div class="star-rating">
                                        <input type="radio" id="star5-<%= iii.getInc_id()%>" name="rating" value="5" required />
                                        <label for="star5-<%= iii.getInc_id()%>" title="5 estrellas">&#9733;</label>

                                        <input type="radio" id="star4-<%= iii.getInc_id()%>" name="rating" value="4" />
                                        <label for="star4-<%= iii.getInc_id()%>" title="4 estrellas">&#9733;</label>

                                        <input type="radio" id="star3-<%= iii.getInc_id()%>" name="rating" value="3" />
                                        <label for="star3-<%= iii.getInc_id()%>" title="3 estrellas">&#9733;</label>

                                        <input type="radio" id="star2-<%= iii.getInc_id()%>" name="rating" value="2" />
                                        <label for="star2-<%= iii.getInc_id()%>" title="2 estrellas">&#9733;</label>

                                        <input type="radio" id="star1-<%= iii.getInc_id()%>" name="rating" value="1" />
                                        <label for="star1-<%= iii.getInc_id()%>" title="1 estrella">&#9733;</label>
                                    </div>
                                </div>
                                <div class="modal-footer">
                                    <input type="hidden" name="accion" value="CalificarIncidencia">
                                    <button type="submit" class="btn btn-primary">Enviar Calificación</button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>


                <% }
                    } %>
            </div>
        </div>



        <!-- Modal de Configuración de Perfil -->
        <div class="modal fade" id="editarPerfilModalUsuario" tabindex="-1" role="dialog" aria-labelledby="editarPerfilModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="editarPerfilModalLabel">Configuración de Perfil</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <%
                            UsuarioDAO cado = new UsuarioDAO();
                            Integer idUsuario = (Integer) session.getAttribute("id_usuario_sesion");
                            Usuario uD = (Usuario) cado.listUsuarioId(idUsuario);
                        %>
                        <form id="editarPerfilForm" action="Controlador">
                            <input type="text" name="usu_id" id="usu_id"  value="<%= uD.getUsu_id()%>" hidden>
                            <div class="form-group">
                                <label for="nombrePerfil">Nombre</label>
                                <input type="text" class="form-control" value="<%= uD.getUsu_nombre()%>" id="nombrePerfil" name="usu_nombre" placeholder="Nombre"required>
                            </div>

                            <div class="form-group">
                                <label for="telefonoPerfil">Teléfono</label>
                                <input type="tel" class="form-control" value="<%= uD.getUsu_telefono()%>" id="telefonoPerfil" name="usu_telefono" placeholder="Teléfono" required pattern="\d+">
                            </div>

                            <div class="form-group">
                                <label for="direccionPerfil">Dirección</label>
                                <input type="text" class="form-control" value="<%= uD.getUsu_direccion()%>" id="direccionPerfil" name="usu_direccion" placeholder="Dirección"required>
                            </div>

                            <div class="form-group">
                                <label for="correoPerfil">Correo</label>
                                <input type="email" class="form-control" value="<%= uD.getUsu_correo()%>" id="correoPerfil" name="usu_correo" placeholder="Correo"required>
                            </div>

                            <div class="form-group">
                                <label for="contraseñaPerfil">Contraseña</label>
                                <input type="password" class="form-control" id="contraseñaPerfil" name="usu_contrasenia" placeholder="Contraseña" pattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}" 
                                       title="La contraseña debe tener al menos 8 caracteres e incluir al menos un número, una letra mayúscula, una letra minúscula y un carácter especial."   required>
                            </div>

                            <div class="form-group">
                                <label for="dniPerfil">DNI</label>
                                <input type="text" class="form-control" value="<%= uD.getUsu_dni()%>" id="dniPerfil" name="usu_dni" placeholder="DNI" pattern="\d{10}" title="La cédula debe tener exactamente 10 dígitos." required>
                            </div>
                            <input name="accion" value="actualizarPerfilSesionCliente" hidden>
                            <button type="submit" class="btn btn-primary">Guardar Cambios</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>


        <!-- Modal para agregar nueva Incidencia -->
        <div class="modal fade" id="nuevaIncidenciaModal" tabindex="-1" role="dialog" aria-labelledby="agregarIncidenciaModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="agregarIncidenciaModalLabel">Agregar Nueva Incidencia</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <%
                            UsuarioDAO ccado = new UsuarioDAO();
                            Integer idUsuarioo = (Integer) session.getAttribute("id_usuario_sesion");
                            Usuario usua = (Usuario) ccado.listUsuarioId(idUsuarioo);
                        %>
                        <form action="Controlador">
                            <input type="hidden" name="txtUsu_id" value="<%= usua.getUsu_id()%>" required>
                            <div class="form-group">
                                <label for="tituloNueva">Titulo</label>
                                <input type="text" class="form-control" id="tituloNueva" name="txtTituloo" required>
                            </div>
                            <div class="form-group">
                                <label for="descripcionNueva">Descripción</label>
                                <textarea class="form-control" id="descripcionNueva" rows="3" placeholder="Descripción de la Incidencia" name="txtDescripcionn" required></textarea>
                            </div>
                            <%
                                // Obtener la fecha actual del sistema
                                java.util.Date fechaActual = new java.util.Date(); // Use fully qualified class name
                                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // Formato de fecha compatible con el tipo "date" en HTML
                                String fechaActualStr = sdf.format(fechaActual);
                            %>
                            <input type="hidden" name="txtFechaa" value="<%= fechaActualStr%>">
                            <div class="form-group">
                                <label for="equipoNueva">Equipo</label>
                                <select class="form-control" id="equipoNueva" name="txtEquii">
                                    <%
                                        EquipoDAO eqdaoo = new EquipoDAO();
                                        List<Equipo> listaeq = eqdaoo.listarEquipo();
                                        Iterator<Equipo> iteratorrrr = listaeq.iterator();
                                        Equipo equii = null;
                                        while (iteratorrrr.hasNext()) {
                                            equii = iteratorrrr.next();
                                    %>
                                    <option value="<%= equii.getEqu_id()%>"><%= equii.getEqu_nombre()%></option>
                                    <% }%>
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="tipoNuevo">Tipo de Incidencia</label>
                                <select class="form-control" id="tipoNuevo" name="txtTipp" required>
                                    <%
                                        TiposIncidenciasDAO tiidao = new TiposIncidenciasDAO();
                                        List<TiposIncidencias> listae2 = tiidao.listarTiposIncidencias();
                                        for (TiposIncidencias tt : listae2) {
                                    %>
                                    <option value="<%= tt.getTip_id()%>"><%= tt.getTip_nombre()%></option>
                                    <% } %>
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="categoriaNueva">Categoría de Incidencia</label>
                                <select class="form-control" id="categoriaNueva" name="txtCatt" required>
                                    <%
                                        CategoriasIncidenciasDAO ciiiidao = new CategoriasIncidenciasDAO();
                                        List<CategoriasIncidencias> listae3 = ciiiidao.listarCategoriasIncidentes();
                                        for (CategoriasIncidencias ci : listae3) {
                                    %>
                                    <option value="<%= ci.getCat_id()%>"><%= ci.getCat_nombre()%></option>
                                    <% }%>
                                </select>
                            </div>
                            <input name="accion" value="agregarIncidenciaClienteWeb" hidden>
                            <button type="submit" class="btn btn-primary">Agregar Incidencia</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>

        <footer class="bg-light text-center text-lg-start mt-5">
            <div class="container p-4">
                <div class="row">
                    <div class="col-lg-12">
                        <h5 class="text-uppercase">Contacto</h5>
                        <p>Teléfono: <a href="tel:+593978722376">0978722376</a></p>
                        <p>Email: <a href="mailto:maxisrael98manzana@gmail.com">maki@solutions.com</a></p>
                    </div>
                </div>
            </div>
            <div class="container p-4">
                <div class="row">
                    <div class="col-lg-12">
                        <p class="text-muted mb-0">Powered by MAKI Solutions © 2024</p>
                    </div>
                </div>
            </div>
        </footer>
        <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.3/dist/umd/popper.min.js"></script>
        <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
        <script src="cliente/scripts_usuario.js"></script>
    </body>
</html>
