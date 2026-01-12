<%-- 
    Document   : tecnico_index
    Created on : 11/07/2024, 20:41:20
    Author     : User
--%>

<%@page import="Modelo.Incidencia"%>
<%@page import="ModeloDAO.IncidenciaDAO"%>
<%@page import="Modelo.EstadosIncidencias"%>
<%@page import="ModeloDAO.EstadosIncidenciasDAO"%>
<%@page import="java.util.Iterator"%>
<%@page import="Modelo.CategoriasIncidencias"%>
<%@page import="java.util.List"%>
<%@page import="ModeloDAO.CategoriasIncidenciasDAO"%>
<%@page import="ModeloDAO.CategoriasIncidenciasDAO"%>
<%@page import="Modelo.Usuario"%>
<%@page import="ModeloDAO.UsuarioDAO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.Date"%>
<%@page import="java.text.SimpleDateFormat"%>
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
        <title>Pagina Tecnico</title>
        <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
        <link href="tecnico/styles_tecnico.css" rel="stylesheet">
        <link rel="icon" type="image/png" href="img/3cf01029-2f31-4ffe-93e0-3d750644ecb9.png">
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&display=swap" rel="stylesheet">
    </head>
    <body>
        <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
            <a class="navbar-brand" href="">
                <img src="img/maki.png" alt="Logo" style="height: 90px;">
            </a>
            <div class="navbar-text-container">
                <div class="navbar-text">
                    Hola, <%= session.getAttribute("nombreUsuarioSesion")%>
                </div>
            </div>
            <div class="ml-auto">
                <button class="btn btn-outline-light ml-2" type="button" data-toggle="modal" data-target="#editarPerfilModalUsuario">
                    Configuración de Perfil
                </button>
                <a class="btn btn-outline-light ml-2" href="Controlador?accion=CerrarSesion">
                    Cerrar Sesión
                </a>
            </div>
        </nav>

        <div class="container mt-4 mb-4" style="background-color: #37a4eb; border-radius: 20px; padding: 20px;">
            <h2 style="text-shadow: 2px 2px 5px rgba(0, 0, 0, 0.3);">
                Incidencias por Resolver
            </h2>
            <div class="container">
                <div class="row justify-content-center">
                    <div class="">
                        <form action="Controlador" method="GET" class="form-inline">
                            <label for="fechaInicio" class="mr-2">Fecha Desde:</label>
                            <input type="date" class="form-control mr-2" name="txtfechaInicio" id="fechaInicio">
                            <label for="fechaFin" class="mr-2">Fecha Hasta:</label>
                            <input type="date" class="form-control mr-2" name="txtfechaFin" id="fechaFin">
                            <input type="hidden" name="accion" value="buscarIncidenciaPorFechaTecnico">
                            <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                        </form>
                    </div>
                    <div class="col-auto mb-4">
                        <form action="Controlador" method="GET" class="form-inline">
                            <label for="Categoria" class="mr-2">Categoria:</label>
                            <select class="form-control" id="Categoria" name="txtCat">
                                <option value="" disabled selected>Escoge una opción</option>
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
                            <input type="hidden" name="accion"  value="buscarIncidenciaPorCategoriaTecnico">
                            <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                        </form>
                    </div>
                    <div class="col-auto mb-4">
                        <form action="Controlador" method="GET" class="form-inline">
                            <label for="UsuarioBuscar" class="mr-2">Usuario:</label>
                            <select class="form-control" id="UsuarioBuscar" name="txtUsu">
                                <option value="" disabled selected>Escoge una opción</option>
                                <%
                                    UsuarioDAO uuuxdaoo = new UsuarioDAO();
                                    List<Usuario> listaUUU = uuuxdaoo.buscarPorUsuario();
                                    Iterator<Usuario> tii = listaUUU.iterator();
                                    Usuario uoou = null;
                                    while (tii.hasNext()) {
                                        uoou = tii.next();
                                %>
                                <option value="<%= uoou.getUsu_id()%>"><%= uoou.getUsu_nombre()%> / <%= uoou.getUsu_correo()%> / <%= uoou.getUsu_estado_nombre()%></option>
                                <% }%>
                            </select>
                            <input type="hidden" name="accion"  value="buscarIncidenciaPorUsuarioTecnico">
                            <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                        </form>
                    </div>
                    <div class="col-auto mb-4">
                        <form action="Controlador" method="GET" class="form-inline">
                            <label for="TituloBuscar" class="mr-2">Titulo</label>
                            <input type="text" class="form-control mr-2" name="txtTitulo" id="TituloBuscar" placeholder="Buscar Coincidencias" style="width: 200px;">
                            <input type="hidden" name="accion" value="buscarIncidenciaPorTituloTecnico">
                            <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                        </form>
                    </div>
                    <div class="col-auto mb-4">
                        <form action="Controlador" method="GET" class="form-inline">
                            <input type="hidden" name="accion" value="verTodosIncidenciaTecnico">
                            <input type="hidden" name="txtTecnico" value="verTodosIncidenciaTecnico">
                            <button type="submit" class="btn btn-custom" style="background-color: #4CAF50; color: white;">Ver Todos</button>
                        </form>
                    </div>
                    <div class="col-auto mb-4">
                        <form action="Controlador" method="GET" class="form-inline">
                            <input type="hidden" name="accion" value="generarPDFIncidenciasPorResolverTecnico">
                            <input type="hidden" name="id" value="<%= session.getAttribute("id_usuario_sesion")%>">
                            <button type="submit" class="btn btn-custom" style="background-color: #4CAF50; color: white;">Generar PDF Incidencias Por Resolver</button>
                        </form>
                    </div>
                </div>
            </div>
            <div id="incidenciasCarousel" class="carousel slide" data-ride="false">
                <div class="carousel-inner">
                    <%
                        Integer tec_idd = (Integer) session.getAttribute("id_usuario_sesion");
                        String fecha_inicio = request.getParameter("txtfechaInicio");
                        String fecha_fin = request.getParameter("txtfechaFin");
                        String cat_idd = request.getParameter("txtCat");
                        String usu_idd = request.getParameter("txtUsu");
                        String titulo = request.getParameter("txtTitulo");
                        IncidenciaDAO iidao = new IncidenciaDAO();
                        List<Incidencia> listaI;

                        if (fecha_inicio != null && !fecha_inicio.isEmpty() && fecha_fin != null && !fecha_fin.isEmpty()) {
                            listaI = iidao.buscarIncidenciaPorFechaTecnico(fecha_inicio, fecha_fin, tec_idd);
                            fecha_fin = null;
                            fecha_inicio = null;
                        } else if (cat_idd != null && !cat_idd.isEmpty()) {
                            listaI = iidao.buscarIncidenciaPorCategoriaTecnico(cat_idd, tec_idd);
                            cat_idd = null;
                        } else if (usu_idd != null && !usu_idd.isEmpty()) {
                            listaI = iidao.buscarIncidenciaPorUsuarioTecnico(usu_idd, tec_idd);
                            usu_idd = null;
                        } else if (titulo != null && !titulo.isEmpty()) {
                            listaI = iidao.buscarIncidenciaPorTitulov(titulo, tec_idd);
                            titulo = null;
                        } else {
                            listaI = iidao.listarPorTecnico(tec_idd);
                        }
                        if (listaI.isEmpty()) {

                    %>
                    <div class="carousel-item active">
                        <div class="card mt-3">
                            <div class="card-body text-center">
                                <p><strong>No hay coincidencias</strong></p>
                            </div>
                        </div>
                    </div>
                    <%} else {
                        Iterator<Incidencia> iiter = listaI.iterator();
                        Incidencia iii = null;
                        int itemCount = 0;
                        while (iiter.hasNext()) {
                            iii = iiter.next();
                            String activeClass = (itemCount == 0) ? "active" : "";
                    %>
                    <div class="carousel-item <%= activeClass%>">
                        <div class="card mt-3">
                            <div class="card-header row">
                                <h5 class="card-title"><%= iii.getInc_titulo()%></h5>
                                <button type="button" class="btn btn-primary" data-toggle="modal" data-target="#solucionModal<%= iii.getInc_id()%>" data-incidencia="<%= iii.getInc_titulo()%>">Resolver Incidencia</button>
                            </div>
                            <div class="card-body">
                                <p><strong>Titulo:</strong> <%= iii.getInc_titulo()%></p>
                                <p><strong>Fecha de Reporte:</strong> <%= iii.getInc_fecha_crecaion()%></p>
                                <p><strong>Cliente:</strong> <%= iii.getNombre_usuario()%></p>
                                <p><strong>Equipo:</strong> <%= iii.getNombre_equipo()%> </p>
                                <p><strong>Tipo:</strong> <%= iii.getInc_tip_nombre()%></p>
                                <p><strong>Categoria:</strong> <%= iii.getInc_cat_nombre()%></p>
                                <p><strong>Descripción:</strong> <%= iii.getInc_descripcion()%></p>
                            </div>

                        </div>
                    </div>

                    <!-- Modal de Solución -->
                    <div class="modal fade" id="solucionModal<%= iii.getInc_id()%>" tabindex="-1" role="dialog" aria-labelledby="solucionModalLabel" aria-hidden="true">
                        <div class="modal-dialog" role="document">
                            <div class="modal-content">
                                <div class="modal-header">
                                    <h5 class="modal-title" id="solucionModalLabel">Solución de Incidencia</h5>
                                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                        <span aria-hidden="true">&times;</span>
                                    </button>
                                </div>
                                <div class="modal-body">
                                    <form action="Controlador" id="solucionForm">
                                        <input name="id" type="text" value="<%= iii.getInc_id()%>" hidden>
                                        <input name="tecnico" type="text" value="<%= iii.getInc_tec()%>" hidden>
                                        <%
                                            // Obtener la fecha actual del sistema
                                            Date fechaActual = new Date();
                                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // Formato de fecha compatible con el tipo "date" en HTML
                                            String fechaActualStr = sdf.format(fechaActual);
                                        %>
                                        <input type="date" name="fecha" value="<%= fechaActualStr%>" hidden>
                                        <p><strong>Titulo:</strong> <%= iii.getInc_titulo()%></p>
                                        <p><strong>Equipo:</strong> <%= iii.getNombre_equipo()%> </p>
                                        <p><strong>Tipo:</strong> <%= iii.getInc_tip_nombre()%></p>
                                        <p><strong>Categoria:</strong> <%= iii.getInc_cat_nombre()%></p>
                                        <p><strong>Descripción:</strong> <%= iii.getInc_descripcion()%></p>
                                        <div class="form-group">
                                            <label for="solucion"><strong>Solución:</strong></label>
                                            <textarea class="form-control" id="solucion" name="txtSolucion" rows="4"></textarea>
                                        </div>
                                        <input type="text" name="accion" value="mandarSolucionTecnico" hidden>
                                        <button type="submit" class="btn btn-primary">Guardar</button>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                    <%
                                itemCount++;
                            }
                        }
                    %>
                </div>
                <a class="carousel-control-prev" href="#incidenciasCarousel" role="button" data-slide="prev">
                    <span class="carousel-control-prev-icon" aria-hidden="true"></span>
                    <span class="sr-only">Anterior</span>
                </a>
                <a class="carousel-control-next" href="#incidenciasCarousel" role="button" data-slide="next">
                    <span class="carousel-control-next-icon" aria-hidden="true"></span>
                    <span class="sr-only">Siguiente</span>
                </a>
            </div>
        </div>

        <div class="container mt-4 mb-6" style="background-color: #ebc537; border-radius: 20px; padding: 20px;">
            <h2 style="text-shadow: 2px 2px 5px rgba(0, 0, 0, 0.3);">
                Incidencias Resueltas por Ti
            </h2>
            <div class="container">
                <div class="row justify-content-center">
                    <div>
                        <form action="Controlador" method="GET" class="form-inline">
                            <label for="fechaInicio" class="mr-2">Fecha Desde:</label>
                            <input type="date" class="form-control mr-2" name="txtfechaInicioo" id="fechaInicio">
                            <label for="fechaFin" class="mr-2">Fecha Hasta:</label>
                            <input type="date" class="form-control mr-2" name="txtfechaFinn" id="fechaFin">
                            <input type="hidden" name="accion" value="buscarIncidenciaPorFechaResuelta">
                            <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                        </form>
                    </div>
                    <div class="col-auto mb-4">
                        <form action="Controlador" method="GET" class="form-inline">
                            <label for="Categoria" class="mr-2">Categoria:</label>
                            <select class="form-control" id="Categoria" name="txtCatt">
                                <option value="" disabled selected>Escoge una opción</option>
                                <%
                                    CategoriasIncidenciasDAO ciiidaoo = new CategoriasIncidenciasDAO();
                                    List<CategoriasIncidencias> listae333 = ciiidaoo.listarCategoriasIncidentes();
                                    Iterator<CategoriasIncidencias> iiteratttt = listae333.iterator();
                                    CategoriasIncidencias tooooo = null;
                                    while (iiteratttt.hasNext()) {
                                        tooooo = iiteratttt.next();
                                %>
                                <option value="<%= tooooo.getCat_id()%>"><%= tooooo.getCat_nombre()%></option>
                                <% }%>
                            </select>
                            <input type="hidden" name="accion"  value="buscarIncidenciaPorCategoriaTecnicoResuelta">
                            <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                        </form>
                    </div>
                    <div class="col-auto mb-4">
                        <form action="Controlador" class="form-inline">
                            <label for="UsuarioBuscar" class="mr-2">Usuario:</label>
                            <select class="form-control" id="UsuarioBuscar" name="txtUsuu">
                                <option value="" disabled selected>Escoge una opción</option>
                                <%
                                    UsuarioDAO uuuxxdaoo = new UsuarioDAO();
                                    List<Usuario> listaUUUd = uuuxxdaoo.buscarPorUsuario();
                                    Iterator<Usuario> tiii = listaUUUd.iterator();
                                    Usuario uooua = null;
                                    while (tiii.hasNext()) {
                                        uooua = tiii.next();
                                %>
                                <option value="<%= uooua.getUsu_id()%>"><%= uooua.getUsu_nombre()%> / <%= uooua.getUsu_correo()%> / <%= uooua.getUsu_estado_nombre()%></option>
                                <% }%>
                            </select>
                            <input type="hidden" name="accion"  value="buscarIncidenciaPorUsuarioTecnicoResueltaa">
                            <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                        </form>
                    </div>
                    <div class="col-auto mb-4">
                        <form action="Controlador" method="GET" class="form-inline">
                            <label for="TituloBuscar" class="mr-2">Titulo</label>
                            <input type="text" class="form-control mr-2" name="txtTituloo" id="TituloBuscar" placeholder="Buscar Coincidencias" style="width: 200px;">
                            <input type="hidden" name="accion" value="buscarIncidenciaPorTituloTecnicoResuelta">
                            <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                        </form>
                    </div>
                    <div class="col-auto mb-4">
                        <form action="Controlador" method="GET" class="form-inline">
                            <input type="hidden" name="accion" value="verTodosIncidenciaTecnicoResuelta">
                            <button type="submit" class="btn btn-custom" style="background-color: #4CAF50; color: white;">Ver Todos</button>
                        </form>
                    </div>
                    <div class="mb-4">
                        <form action="Controlador" method="GET" class="form-inline">
                            <input type="hidden" name="accion" value="generarPDFTodasIncidencias">
                            <button type="submit" class="btn btn-custom" style="background-color: #4CAF50; color: white;">Generar PDF</button>
                        </form>
                    </div>
                    <div class="col-auto mb-4">
                        <form action="Controlador" method="GET" class="form-inline">
                            <input type="hidden" name="accion" value="generarPDFIncidenciasResueltasPorTecnico">
                            <input type="hidden" name="id" value="<%= session.getAttribute("id_usuario_sesion")%>">
                            <button type="submit" class="btn btn-custom" style="background-color: #4CAF50; color: white;">Generar PDF Incidencias Resueltas por mi</button>
                        </form>
                    </div>
                </div>
            </div>
            <div id="incidenciasCarouselporTi" class="carousel slide" data-ride="true">
                <div class="carousel-inner">
                    <%
                        Integer tec_iddd = (Integer) session.getAttribute("id_usuario_sesion");
                        String fecha_inicioo = request.getParameter("txtfechaInicioo");
                        String fecha_finn = request.getParameter("txtfechaFinn");
                        String usu_iddd = request.getParameter("txtUsuu");
                        String cat_iddd = request.getParameter("txtCatt");
                        String tituloo = request.getParameter("txtTituloo");
                        IncidenciaDAO iidaoo = new IncidenciaDAO();
                        List<Incidencia> listaII;

                        if (fecha_inicioo != null && !fecha_inicioo.isEmpty() && fecha_finn != null && !fecha_finn.isEmpty()) {
                            listaII = iidaoo.buscarIncidenciaPorFecha(fecha_inicioo, fecha_finn);
                            fecha_finn = null;
                            fecha_inicioo = null;
                        } else if (usu_iddd != null && !usu_iddd.isEmpty()) {
                            listaII = iidaoo.buscarIncidenciaPorUsuario(usu_iddd);
                            usu_iddd = null;
                        } else if (cat_iddd != null && !cat_iddd.isEmpty()) {
                            listaII = iidaoo.buscarIncidenciaPorCategoria(cat_iddd);
                            cat_iddd = null;
                        } else if (tituloo != null && !tituloo.isEmpty()) {
                            listaII = iidaoo.buscarIncidenciaPorTitulo(tituloo);
                            tituloo = null;
                        } else {
                            listaII = iidaoo.listarPorTenicoResueltas(tec_iddd);
                        }
                        if (listaII.isEmpty()) {
                    %>
                    <div class="carousel-item active">
                        <div class="card mt-3">
                            <div class="card-body text-center">
                                <p><strong>No has resuelto ninguna incidencia.</strong></p>
                            </div>
                        </div>
                    </div>
                    <%
                    } else {
                        Iterator<Incidencia> iiterrr = listaII.iterator();
                        Incidencia ii = null;
                        int itemCountss = 0;
                        while (iiterrr.hasNext()) {
                            ii = iiterrr.next();
                            String activeClasss = (itemCountss == 0) ? "active" : "";
                    %>
                    <div class="carousel-item <%= activeClasss%>">
                        <div class="card mt-3">
                            <div class="card-header row">
                                <h5 class="card-title"><%= ii.getInc_titulo()%></h5>
                            </div>
                            <div class="card-body">

                                <p><strong>Fecha de Reporte:</strong> <%= ii.getInc_fecha_crecaion()%></p>
                                <p><strong>Fecha de Resolucion</strong> <%= ii.getInc_fecha_resolucion()%></p>
                                <p><strong>Cliente:</strong> <%= ii.getNombre_usuario()%></p>
                                <p><strong>Equipo:</strong> <%= ii.getNombre_equipo()%> </p>
                                <p><strong>Tipo:</strong> <%= ii.getInc_tip_nombre()%></p>
                                <p><strong>Categoria:</strong> <%= ii.getInc_cat_nombre()%></p>
                                <p><strong>Descripción:</strong> <%= ii.getInc_descripcion()%></p>
                                <p><strong>Solución:</strong> <%= ii.getInc_solucion()%></p>
                            </div>

                        </div>
                    </div>
                    <%
                                itemCountss++;
                            }
                        }
                    %>
                </div>
                <a class="carousel-control-prev" href="#incidenciasCarouselporTi" role="button" data-slide="prev">
                    <span class="carousel-control-prev-icon" aria-hidden="true"></span>
                    <span class="sr-only">Anterior</span>
                </a>
                <a class="carousel-control-next" href="#incidenciasCarouselporTi" role="button" data-slide="next">
                    <span class="carousel-control-next-icon" aria-hidden="true"></span>
                    <span class="sr-only">Siguiente</span>
                </a>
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
                                <input type="password" class="form-control" id="contraseñaPerfil" name="usu_contrasenia" placeholder="Contraseña"required>
                            </div>

                            <div class="form-group">
                                <label for="dniPerfil">DNI</label>
                                <input type="text" class="form-control" value="<%= uD.getUsu_dni()%>" id="dniPerfil" name="usu_dni" placeholder="DNI" pattern="\d{10}" title="La cédula debe tener exactamente 10 dígitos." required>
                            </div>
                            <input name="accion" value="actualizarPerfilSesionTecnico" hidden>
                            <button type="submit" class="btn btn-primary">Guardar Cambios</button>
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

        <script src="tecnico/scripts_tecnico.js"></script>

    </body>
</html>
