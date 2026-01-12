<%-- 
    Document   : adminstador_index
    Created on : 11/07/2024, 20:42:27
    Author     : User
--%>

<%@page import="Modelo.CategoriasIncidencias"%>
<%@page import="ModeloDAO.CategoriasIncidenciasDAO"%>
<%@page import="Modelo.EstadosUsuarios"%>
<%@page import="ModeloDAO.EstadosUsuariosDAO"%>
<%@page import="Modelo.Equipo"%>
<%@page import="ModeloDAO.EquipoDAO"%>
<%@page import="Modelo.TiposIncidencias"%>
<%@page import="ModeloDAO.TiposIncidenciasDAO"%>
<%@page import="Modelo.EstadosIncidencias"%>
<%@page import="ModeloDAO.EstadosIncidenciasDAO"%>
<%@page import="Modelo.Incidencia"%>
<%@page import="ModeloDAO.IncidenciaDAO"%>
<%@page import="Modelo.Perfil"%>
<%@page import="ModeloDAO.PerfilDAO"%>
<%@page import="java.util.Iterator"%>
<%@page import="Modelo.Usuario"%>
<%@page import="java.util.List"%>
<%@page import="ModeloDAO.UsuarioDAO"%>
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
        <meta http-equiv="Cache-Control" content="no-cache, no-store, must-revalidate">
        <meta http-equiv="Pragma" content="no-cache">
        <meta http-equiv="Expires" content="0">
        <title>Panel de Administrador</title>
        <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
        <link href="administrador/styles_admin.css" rel="stylesheet">
        <link rel="icon" type="image/png" href="img/3cf01029-2f31-4ffe-93e0-3d750644ecb9.png">
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&display=swap" rel="stylesheet">
    </head>
    <body>
        <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
            <div class="container">
                <img src="img/maki.png" alt="Logo"  style="height: 90px !important;">
                <div class="navbar-text-container" >
                    <div class="navbar-text">
                        Hola, <%= session.getAttribute("nombreUsuarioSesion")%>
                    </div>
                </div>
                <div class="collapse navbar-collapse">
                    <div class="row w-100">
                        <div class="col-md-6 d-flex align-items-center">
                            <%
                                Integer est_mantenimiento = (Integer) session.getAttribute("estadoMantenimiento");
                                if (est_mantenimiento == 2) {
                            %>
                            <button type="button" class="btn btn-outline-danger shake" id="mantenimientoButton" data-toggle="modal" data-target="#mantenimientoModal">
                                Iniciar mantenimiento
                            </button>
                            <%
                            } else {
                            %>
                            <button type="button" class="btn btn-outline-success shake" id="mantenimientoButton" data-toggle="modal" data-target="#mantenimientoModal">
                                Terminar mantenimiento
                            </button>
                            <%
                                }
                            %>
                            <div class="modal fade" id="mantenimientoModal" tabindex="-1" role="dialog" aria-labelledby="mantenimientoModalLabel" aria-hidden="true">
                                <div class="modal-dialog" role="document">
                                    <div class="modal-content">
                                        <div class="modal-header">
                                            <%
                                                if (est_mantenimiento == 2) {
                                            %>
                                            <h5 class="modal-title" id="mantenimientoModalLabel">Confirmar Mantenimiento</h5>
                                            <% } else { %>
                                            <h5 class="modal-title" id="mantenimientoModalLabel">Terminar Mantenimiento</h5>
                                            <% } %>
                                            <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                                <span aria-hidden="true">&times;</span>
                                            </button>
                                        </div>
                                        <div class="modal-body">
                                            <%
                                                if (est_mantenimiento == 2) {
                                            %>
                                            ¿Estás seguro que deseas activar un mantenimiento del sistema? Ningún usuario podrá acceder al sistema hasta que se levante el mantenimiento.
                                            <% } else { %>
                                            ¿Estás seguro que deseas desactivar el mantenimiento del sistema? Todos los usuarios podrán acceder al sistema.
                                            <% } %>
                                        </div>
                                        <div class="modal-footer">
                                            <form action="Controlador" method="get">
                                                <%
                                                    if (est_mantenimiento == 2) {
                                                %>
                                                <input name="accion" value="iniciarMantenimiento" hidden>
                                                <% } else { %>
                                                <input name="accion" value="terminarMantenimiento" hidden>
                                                <% } %>
                                                <button type="button" class="btn btn-secondary" data-dismiss="modal">Cancelar</button>
                                                <button type="submit" class="btn btn-primary">Confirmar</button>
                                            </form>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col-md-6 d-flex justify-content-end align-items-center">
                            <button class="btn btn-outline-light ml-2" type="button" data-toggle="modal" data-target="#editarPerfilModalUsuarioo">
                                Configuración de Perfil
                            </button>
                            <a class="btn btn-outline-light ml-2" href="Controlador?accion=CerrarSesion">
                                Cerrar Sesión
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </nav>
        <!-- Modal de Configuración de Perfil -->
        <div class="modal fade" id="editarPerfilModalUsuarioo" tabindex="-1" role="dialog" aria-labelledby="editarPerfilModalLabel" aria-hidden="true">
            <div class="modal-dialog">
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
                            if (uD != null) {
                        %>
                        <form id="editarPerfilFormm" action="Controlador">
                            <input type="text" name="usu_id" id="usu_id"  value="<%= uD.getUsu_id()%>"hidden>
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
                                       title="La contraseña debe tener al menos 8 caracteres e incluir al menos un número, una letra mayúscula, una letra minúscula y un carácter especial."  required>
                            </div>

                            <div class="form-group">
                                <label for="dniPerfil">DNI</label>
                                <input type="text" class="form-control" value="<%= uD.getUsu_dni()%>" id="dniPerfil" name="usu_dni" placeholder="DNI" pattern="\d{10}" title="La cédula debe tener exactamente 10 dígitos." required>
                            </div>
                            <input name="accion" value="actualizarPerfilSesion" hidden>
                            <button type="submit" class="btn btn-primary">Guardar Cambios</button>
                        </form>
                        <%
                            }
                        %>
                    </div>
                </div>
            </div>
        </div>
        <div class="container">
            <h2>Panel de Administrador</h2>

            <!-- Tabla de Categorais incidencias -->
            <!-- Acordeón -->
            <div class="accordion" id="accordionExample">
                <!-- Categorías de Incidentes -->
                <div class="card">
                    <div class="card-header" id="headingCategorias">
                        <h5 class="mb-0">
                            <button class="btn btn-link" type="button" data-toggle="collapse" data-target="#collapseCategorias" aria-expanded="true" aria-controls="collapseCategorias">
                                Categorías de Incidentes
                            </button>
                        </h5>
                    </div>

                    <div id="collapseCategorias" class="collapse <%= (request.getParameter("txtNombreBuscar") != null && !request.getParameter("txtNombreBuscar").isEmpty()) || "verTodosCategoria".equals(request.getParameter("accion")) ? "show" : ""%>" aria-labelledby="headingCategorias" data-parent="#accordionExample">
                        <div class="card-body">
                            <!-- Tabla de categorías de incidentes -->
                            <button type="button" class="btn btn-success mb-3" data-toggle="modal" data-target="#agregarCategoriaModal">Agregar Categoría</button>
                            <div class="container">
                                <div class="row">
                                    <div class="col-auto mb-4">
                                        <form action="Controlador" method="GET" class="form-inline">
                                            <input type="text" class="form-control mr-2" placeholder="Nombre de la Categoria" name="txtNombreBuscar" required>
                                            <input type="hidden" name="accion" value="buscarNombreCategoria">
                                            <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                                        </form>
                                    </div>
                                    <div class="col-auto mb-4">
                                        <form action="Controlador" method="GET" class="form-inline">
                                            <input type="text" value="" class="form-control mr-2" placeholder="Nombre de la Categoria" name="txtNombreBuscar" hidden>
                                            <input type="hidden" name="accion" value="verTodosCategoria">
                                            <button type="submit" class="btn btn-custom" style="background-color: #4CAF50; color: white;">Ver Todos</button>
                                        </form>
                                    </div>
                                </div>
                            </div>
                            <div class="table-responsive" id="tablaCategoriasContainer">
                                <table class="table table-bordered">
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Nombre</th>
                                            <th>Acciones</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <%
                                            String categoriaBuscar = request.getParameter("txtNombreBuscar");
                                            CategoriasIncidenciasDAO cidao = new CategoriasIncidenciasDAO();
                                            List<CategoriasIncidencias> listaC;

                                            if (categoriaBuscar != null && !categoriaBuscar.isEmpty()) {
                                                listaC = cidao.listarCategoriasIncidentesPorCampo(categoriaBuscar);
                                            } else {
                                                listaC = cidao.listarCategoriasIncidentes();
                                            }

                                            Iterator<CategoriasIncidencias> iterrrrr = listaC.iterator();
                                            CategoriasIncidencias categorias = null;
                                            while (iterrrrr.hasNext()) {
                                                categorias = iterrrrr.next();
                                        %>
                                        <tr>
                                            <td><%= categorias.getCat_id()%></td>
                                            <td><%= categorias.getCat_nombre()%></td>
                                            <td>
                                                <button type="button" class="btn btn-sm btn-primary" data-toggle="modal" data-target="#editarCategoriaModal<%= categorias.getCat_id()%>">Editar</button>
                                                <a href="Controlador?accion=eliminarCategoria&id=<%= categorias.getCat_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
                                            </td>
                                        </tr>
                                        <!-- Modal de editar categoría -->
                                    <div class="modal fade" id="editarCategoriaModal<%= categorias.getCat_id()%>" tabindex="-1" aria-labelledby="editarCategoriaModalLabel" aria-hidden="true">
                                        <div class="modal-dialog">
                                            <div class="modal-content">
                                                <div class="modal-header bg-primary text-white">
                                                    <h5 class="modal-title" id="editarCategoriaModalLabel">Editar Categoría</h5>
                                                    <button type="button" class="close text-white" data-dismiss="modal" aria-label="Close">
                                                        <span aria-hidden="true">&times;</span>
                                                    </button>
                                                </div>
                                                <div class="modal-body">
                                                    <form action="Controlador">
                                                        <input name="id" value="<%= categorias.getCat_id()%>" hidden>
                                                        <div class="form-group">
                                                            <label for="editarNombreCategoria">Nombre</label>
                                                            <input type="text" value="<%= categorias.getCat_nombre()%>" class="form-control" id="editarNombreCategoria" placeholder="Nombre de la categoría" name="txtCategoria" required>
                                                        </div>
                                                        <input name="accion" value="actualizarCategoria" hidden>
                                                        <button type="submit" class="btn btn-secondary btn-block">Guardar Cambios</button>
                                                    </form>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <% }%>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
            </div>


            <!-- Tabla de Usuarios -->
            <div class="table-responsive">
                <!-- Acordeón -->
                <div class="accordion" id="accordionExample">
                    <div class="card">
                        <div class="card-header" id="headingOne">
                            <h5 class="mb-0">
                                <button class="btn btn-link" type="button" data-toggle="collapse" data-target="#collapseUsuarios" aria-expanded="true" aria-controls="collapseUsuarios">
                                    Usuarios
                                </button>
                            </h5>
                        </div>

                        <div id="collapseUsuarios" class="collapse <%= (request.getParameter("txtNombreBuscarUsuario") != null && !request.getParameter("txtNombreBuscarUsuario").isEmpty()) || "verTodosUsuario".equals(request.getParameter("accion")) ? "show" : ""%>" aria-labelledby="headingUsuarios" data-parent="#accordionExample">
                            <div class="card-body">
                                <!-- Tabla de usuarios -->
                                <button type="button" class="btn btn-success mb-3" data-toggle="modal" data-target="#agregarUsuarioModal">Agregar Usuario</button>
                                <div class="container">
                                    <div class="row">
                                        <div class="col-auto mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <input type="text" class="form-control mr-2" placeholder="Ingrese la cédula" name="txtNombreBuscarUsuario" required>
                                                <input type="hidden" name="accion" value="buscarNombreUsuario">
                                                <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                                            </form>
                                        </div>
                                        <div class="col-auto mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <input type="hidden" name="accion" value="verTodosUsuario">
                                                <button type="submit" class="btn btn-custom" style="background-color: #4CAF50; color: white;">Ver Todos</button>
                                            </form>
                                        </div>
                                    </div>
                                </div>
                                <div class="table-responsive" id="tablaUsuariosContainer">
                                    <table class="table table-bordered">
                                        <thead>
                                            <tr>
                                                <th>ID</th>
                                                <th>Nombre</th>
                                                <th>Cédula</th>
                                                <th>Dirección</th>
                                                <th>Teléfono</th>
                                                <th>Email</th>
                                                <th>Rol</th>
                                                <th>Estado</th>
                                                <th>Acciones</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <%
                                                String usuarioBuscar = request.getParameter("txtNombreBuscarUsuario");
                                                UsuarioDAO udao = new UsuarioDAO();
                                                List<Usuario> listaU;

                                                if (usuarioBuscar != null && !usuarioBuscar.isEmpty()) {
                                                    listaU = udao.buscarUsuarioPorCampo(usuarioBuscar);
                                                } else {
                                                    listaU = udao.listarUsuarios();
                                                }

                                                Iterator<Usuario> iter = listaU.iterator();
                                                Usuario u = null;
                                                while (iter.hasNext()) {
                                                    u = iter.next();
                                            %>
                                            <tr>
                                                <td><%= u.getUsu_id()%></td>
                                                <td><%= u.getUsu_nombre()%></td>
                                                <td><%= u.getUsu_dni()%></td>
                                                <td><%= u.getUsu_direccion()%></td>
                                                <td><%= u.getUsu_telefono()%></td>
                                                <td><%= u.getUsu_correo()%></td>
                                                <td><%= u.getUsu_perfil_nombre()%></td>
                                                <td><%= u.getUsu_estado_nombre()%></td>
                                                <td>
                                                    <button type="button" class="btn btn-sm btn-primary" data-toggle="modal" data-target="#editarUsuarioModal<%= u.getUsu_id()%>">Editar</button>
                                                    <a href="Controlador?accion=eliminarUsuario&id=<%= u.getUsu_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
                                                    <div class="mb-0">
                                                        <form action="Controlador" method="GET" class="form-inline">
                                                            <input type="hidden" name="accion" value="generarPDFTodasIncidenciasPorUsuarioAdmin">
                                                            <input type="hidden" name="id" value="<%= u.getUsu_id()%>">
                                                            <button type="submit" class="btn btn-custom btn-sm" style="background-color: #4CAF50; color: white;">Generar PDF</button>
                                                        </form>
                                                    </div>
                                                </td>
                                            </tr>
                                            <!-- Modal de editar usuario -->
                                        <div class="modal fade" id="editarUsuarioModal<%= u.getUsu_id()%>" tabindex="-1" aria-labelledby="registerModalLabel" aria-hidden="true">
                                            <div class="modal-dialog">
                                                <div class="modal-content">
                                                    <div class="modal-header bg-primary text-white">
                                                        <h5 class="modal-title" id="registerModalLabel">Editar Usuario</h5>
                                                        <button type="button" class="close text-white" data-dismiss="modal" aria-label="Close">
                                                            <span aria-hidden="true">&times;</span>
                                                        </button>
                                                    </div>
                                                    <div class="modal-body">
                                                        <form id="registerForm" action="Controlador">
                                                            <input name="id" value="<%= u.getUsu_id()%>" hidden>
                                                            <div class="form-group">
                                                                <label for="registerName">Nombre</label>
                                                                <input type="text" value="<%= u.getUsu_nombre()%>" class="form-control" id="registerName" placeholder="Ingrese su nombre" name="txtNombre" required>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="registerCedula">Cédula</label>
                                                                <input type="text" value="<%= u.getUsu_dni()%>" class="form-control" id="registerCedula" placeholder="Ingrese su cedula de identidad" name="txtCedula" readonly>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="registerEmail">Correo Electrónico</label>
                                                                <input type="email" value="<%= u.getUsu_correo()%>" class="form-control" id="registerEmail" placeholder="Ingrese su correo" name="txtCorreo" readonly>
                                                            </div>

                                                            <div class="form-group">
                                                                <label for="registerPhone">Teléfono</label>
                                                                <input type="text" value="<%= u.getUsu_telefono()%>" class="form-control" id="registerPhone" placeholder="Ingrese su teléfono" name="txtTelefono" required pattern="\d+">
                                                                <small class="form-text text-muted">Solo se permiten números. Puede iniciar con 0.</small>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="registerAddress">Dirección de Domicilio</label>
                                                                <input type="text" value="<%= u.getUsu_direccion()%>" class="form-control" id="registerAddress" placeholder="Ingrese su dirección" name="txtDireccion" required>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="registerPerfil">Perfil</label>
                                                                <select class="form-control" id="registerPerfil" name="txtPerfil" required>
                                                                    <%
                                                                        PerfilDAO pedao = new PerfilDAO();
                                                                        List<Perfil> listaper = pedao.listarPerfil();
                                                                        Iterator<Perfil> iterar = listaper.iterator();
                                                                        Perfil per = null;
                                                                        while (iterar.hasNext()) {
                                                                            per = iterar.next();
                                                                    %>
                                                                    <option value="<%= per.getPer_id()%>" <%= per.getPer_id() == per.getPer_id() ? "selected" : ""%>><%= per.getPer_tipo()%></option>
                                                                    <% } %>
                                                                    <!-- Agrega más opciones según tus perfiles -->
                                                                </select>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="registerEstado">Estado</label>
                                                                <select class="form-control" id="registerEstado" name="txtEstado" required>
                                                                    <%
                                                                        EstadosUsuariosDAO estdao = new EstadosUsuariosDAO();
                                                                        List<EstadosUsuarios> listaest = estdao.listarEstadosUsuarios();
                                                                        Iterator<EstadosUsuarios> iterara = listaest.iterator();
                                                                        EstadosUsuarios eeeee = null;
                                                                        while (iterara.hasNext()) {
                                                                            eeeee = iterara.next();
                                                                    %>
                                                                    <option value="<%= eeeee.getEst_usu_id()%>" <%= eeeee.getEst_usu_id() == eeeee.getEst_usu_id() ? "selected" : ""%>><%= eeeee.getEst_usu_tipo()%></option>
                                                                    <% }%>
                                                                    <!-- Agrega más opciones según tus estados -->
                                                                </select>
                                                            </div>
                                                            <div class="form-group">
                                                                <input type="text" value="<%= u.getUsu_contrasenia()%>" class="form-control" id="registerConfirmPassword" placeholder="Confirme su contraseña" name="txtPassword" hidden>
                                                            </div>
                                                            <input name="accion" value="actualizarUsuario" hidden>
                                                            <button type="submit" class="btn btn-secondary btn-block">Guardar Cambios</button>
                                                        </form>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <% }%>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Tabla de Perfiles de Usuarios -->
            <div class="table-responsive">
                <!-- Acordeón -->
                <div class="accordion" id="accordionExample">
                    <div class="card">
                        <div class="card-header" id="headingOne">
                            <h5 class="mb-0">
                                <button class="btn btn-link" type="button" data-toggle="collapse" data-target="#collapsePerfilesUsuarios" aria-expanded="true" aria-controls="collapsePerfilesUsuarios">
                                    Perfiles de Usuarios
                                </button>
                            </h5>
                        </div>

                        <div id="collapsePerfilesUsuarios" class="collapse" aria-labelledby="headingOne" data-parent="#accordionExample">
                            <div class="card-body">
                                <!-- Tabla de perfiles de usuarios -->
                                <button type="button" class="btn btn-success mb-3" data-toggle="modal" data-target="#agregarPerfilUsuarioModal">Agregar Perfil</button>
                                <div class="container">
                                    <div class="row">
                                        <div class="col-auto mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <input type="text" class="form-control mr-2" placeholder="Ingrese el Parametro" name="txtNombreBuscarPerfil" required>
                                                <input type="hidden" name="accion" value="buscarNombrePerfil">
                                                <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                                            </form>
                                        </div>
                                        <div class="col-auto mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <input type="hidden" name="accion" value="verTodosPerfil">
                                                <button type="submit" class="btn btn-custom" style="background-color: #4CAF50; color: white;">Ver Todos</button>
                                            </form>
                                        </div>
                                    </div>
                                </div>
                                <div class="table-responsive" id="tablaPerfilesUsuariosContainer">
                                    <table class="table table-bordered">
                                        <thead>
                                            <tr>
                                                <th>ID</th>
                                                <th>Tipo</th>
                                                <th>Acciones</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <%
                                                String perfilBuscar = request.getParameter("txtNombreBuscarPerfil");
                                                PerfilDAO pdao = new PerfilDAO();
                                                List<Perfil> listaP;

                                                if (perfilBuscar != null && !perfilBuscar.isEmpty()) {
                                                    listaP = pdao.buscarPerfilPorCampo(perfilBuscar);
                                                } else {
                                                    listaP = pdao.listarPerfil();
                                                }

                                                Iterator<Perfil> itera = listaP.iterator();
                                                Perfil p = null;
                                                while (itera.hasNext()) {
                                                    p = itera.next();
                                            %>
                                            <tr>
                                                <td><%= p.getPer_id()%></td>
                                                <td><%= p.getPer_tipo()%></td>
                                                <td>
                                                    <button type="button" class="btn btn-sm btn-primary" data-toggle="modal" data-target="#editarPerfilUsuarioModal<%= p.getPer_id()%>">Editar</button>
                                                    <a href="Controlador?accion=eliminarPerfilUsuario&id=<%= p.getPer_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
                                            </tr>
                                            <!-- Modal de editar perfil -->
                                        <div class="modal fade" id="editarPerfilUsuarioModal<%= p.getPer_id()%>" tabindex="-1" role="dialog" aria-labelledby="editarPerfilModalLabel<%= p.getPer_id()%>" aria-hidden="true">
                                            <div class="modal-dialog" role="document">
                                                <div class="modal-content">
                                                    <div class="modal-header">
                                                        <h5 class="modal-title" id="editarPerfilModalLabel<%= p.getPer_id()%>">Editar Perfil</h5>
                                                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                                            <span aria-hidden="true">&times;</span>
                                                        </button>
                                                    </div>
                                                    <div class="modal-body">
                                                        <form action="Controlador">
                                                            <input name="id" value="<%= p.getPer_id()%>" hidden>
                                                            <div class="form-group">
                                                                <label for="tipoEditar<%= p.getPer_id()%>">Tipo</label>
                                                                <input type="text" class="form-control" id="tipoEditar<%= p.getPer_id()%>" placeholder="Tipo de Perfil" name="txtPerfilE" value="<%= p.getPer_tipo()%>" required>
                                                            </div>
                                                            <input name="accion" value="editarPerfilUsuario" hidden>
                                                            <button type="submit" class="btn btn-primary">Guardar Cambios</button>
                                                        </form>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>

                                        <% }%>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>


            <!-- Tabla de Incidencias -->
            <div class="table-responsive">
                <!-- Acordeón -->
                <div class="accordion" id="accordionIncidencias">
                    <div class="card">
                        <div class="card-header" id="headingIncidencias">
                            <h5 class="mb-0">
                                <button class="btn btn-link" type="button" data-toggle="collapse" data-target="#collapseIncidencias" aria-expanded="true" aria-controls="collapseIncidencias">
                                    Incidencias
                                </button>
                            </h5>
                        </div>

                        <div id="collapseIncidencias" class="collapse" aria-labelledby="headingIncidencias" data-parent="#accordionIncidencias">
                            <div class="card-body">
                                <button type="button" class="btn btn-success mb-3" data-toggle="modal" data-target="#agregarIncidenciaModal">Agregar Incidencia</button>
                                <div class="container">
                                    <div class="row">
                                        <div class="col-auto mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <label for="fechaInicio" class="mr-2">Fecha Desde:</label>
                                                <input type="date" class="form-control mr-2" name="txtfechaInicio" id="fechaInicio" required>
                                                <label for="fechaFin" class="mr-2">Fecha Hasta:</label>
                                                <input type="date" class="form-control mr-2" name="txtfechaFin" id="fechaFin" required>
                                                <input type="hidden" name="accion" value="buscarIncidenciaPorFecha">
                                                <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                                            </form>
                                        </div>
                                        <div class="col-auto mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <label for="Categoria" class="mr-2">Categoria:</label>
                                                <select class="form-control" id="Categoria" name="txtCat" required>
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
                                                <input type="hidden" name="accion"  value="buscarIncidenciaPorCategoria">
                                                <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                                            </form>
                                        </div>
                                        <div class="col-auto mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <label for="TecnicoBuscar" class="mr-2">Tecnico:</label>
                                                <select class="form-control" id="TecnicoBuscar" name="txtTec" required>
                                                    <option value="" disabled selected>Escoge una opción</option>
                                                    <%
                                                        UsuarioDAO uuudaoo = new UsuarioDAO();
                                                        List<Usuario> listaUUUU = uuudaoo.buscarPorTecnico();
                                                        Iterator<Usuario> itttttt = listaUUUU.iterator();
                                                        Usuario uoo = null;
                                                        while (itttttt.hasNext()) {
                                                            uoo = itttttt.next();
                                                    %>
                                                    <option value="<%= uoo.getUsu_id()%>"><%= uoo.getUsu_nombre()%> / <%= uoo.getUsu_correo()%></option>
                                                    <% }%>
                                                    <option value="0">Sin Asignar</option>
                                                </select>
                                                <input type="hidden" name="accion"  value="buscarIncidenciaPorTecnico">
                                                <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                                            </form>
                                        </div>
                                        <div class="col-auto mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <label for="UsuarioBuscar" class="mr-2">Usuario:</label>
                                                <select class="form-control" id="UsuarioBuscar" name="txtUsu" required>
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
                                                <input type="hidden" name="accion"  value="buscarIncidenciaPorUsuario">
                                                <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                                            </form>
                                        </div>
                                        <div class="col-auto mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <label for="EstadoBuscar" class="mr-2">Estado</label>
                                                <select class="form-control" id="EstadoBuscar" name="txtEstado" required>
                                                    <option value="" disabled selected>Escoge una opción</option>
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
                                                <input type="hidden" name="accion"  value="buscarIncidenciaPorEstado">
                                                <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                                            </form>
                                        </div>
                                        <div class="col-auto mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <label for="TituloBuscar" class="mr-2">Titulo</label>
                                                <input type="text" class="form-control mr-2" name="txtTitulo" id="TituloBuscar" placeholder="Buscar Coincidencias" style="width: 200px;" required>
                                                <input type="hidden" name="accion" value="buscarIncidenciaPorTitulo">
                                                <button type="submit" class="btn btn-sm btn-primary">Buscar</button>
                                            </form>
                                        </div>
                                        <div class="col-auto mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <input type="hidden" name="accion" value="verTodosIncidencia">
                                                <button type="submit" class="btn btn-custom" style="background-color: #4CAF50; color: white;">Ver Todos</button>
                                            </form>
                                        </div>
                                        <div class="mb-4">
                                            <form action="Controlador" method="GET" class="form-inline">
                                                <input type="hidden" name="accion" value="generarPDFTodasIncidenciasAdmin">
                                                <input type="hidden" name="id" value="<%= session.getAttribute("id_usuario_sesion")%>">
                                                <button type="submit" class="btn btn-custom" style="background-color: #4CAF50; color: white;">Generar PDF de todas las Incidencias</button>
                                            </form>
                                        </div>
                                    </div>
                                </div>
                                <!-- Tabla de incidencias -->
                                <div class="table-responsive" id="tablaIncidenciasContainer">
                                    <table class="table table-bordered">
                                        <thead>
                                            <tr>
                                                <th>Tecnico</th>
                                                <th>Usuario</th>
                                                <th>Titulo</th>
                                                <th>Descripción</th>
                                                <th>Equipo</th>
                                                <th>Solución</th>
                                                <th>Fecha Creacion</th>
                                                <th>Tipo</th>
                                                <th>Categoria</th>
                                                <th>Estado</th>
                                                <th>Acciones</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <%
                                                String fecha_inicio = request.getParameter("txtfechaInicio");
                                                String fecha_fin = request.getParameter("txtfechaFin");
                                                String cat_idd = request.getParameter("txtCat");
                                                String tec_idd = request.getParameter("txtTec");
                                                String usu_idd = request.getParameter("txtUsu");
                                                String est_idd = request.getParameter("txtEstado");
                                                String titulo = request.getParameter("txtTitulo");
                                                IncidenciaDAO iidao = new IncidenciaDAO();
                                                List<Incidencia> listaI;

                                                if (fecha_inicio != null && !fecha_inicio.isEmpty() && fecha_fin != null && !fecha_fin.isEmpty()) {
                                                    listaI = iidao.buscarIncidenciaPorFecha(fecha_inicio, fecha_fin);
                                                    fecha_fin = null;
                                                    fecha_inicio = null;
                                                } else if (cat_idd != null && !cat_idd.isEmpty()) {
                                                    listaI = iidao.buscarIncidenciaPorCategoria(cat_idd);
                                                    cat_idd = null;
                                                } else if (tec_idd != null && !tec_idd.isEmpty()) {
                                                    listaI = iidao.buscarIncidenciaPorTecnico(tec_idd);
                                                    tec_idd = null;
                                                } else if (usu_idd != null && !usu_idd.isEmpty()) {
                                                    listaI = iidao.buscarIncidenciaPorUsuario(usu_idd);
                                                    usu_idd = null;
                                                } else if (est_idd != null && !est_idd.isEmpty()) {
                                                    listaI = iidao.buscarIncidenciaPorEstado(est_idd);
                                                    est_idd = null;
                                                } else if (titulo != null && !titulo.isEmpty()) {
                                                    listaI = iidao.buscarIncidenciaPorTitulo(titulo);
                                                    titulo = null;
                                                } else {
                                                    listaI = iidao.listarIncidencia();
                                                }

                                                Iterator<Incidencia> iiter = listaI.iterator();
                                                Incidencia i = null;
                                                while (iiter.hasNext()) {
                                                    i = iiter.next();
                                            %>
                                            <tr>
                                                <td>
                                                    <% if (i.getNombre_tecnico() == null) { %>
                                                    No Registrado
                                                    <% } else {%>
                                                    <%= i.getNombre_tecnico()%>
                                                    <% }%>
                                                </td>
                                                <td><%= i.getNombre_usuario()%></td>
                                                <td><%= i.getInc_titulo()%></td>
                                                <td><%= i.getInc_descripcion()%></td>
                                                <td><%= i.getNombre_equipo()%></td>
                                                <td>
                                                    <% if (i.getInc_solucion() == null) { %>
                                                    Sin Respuesta del Tecnico
                                                    <% } else {%>
                                                    <%= i.getInc_solucion()%>
                                                    <% }%>
                                                </td>
                                                <td><%= i.getInc_fecha_crecaion()%></td>
                                                <td><%= i.getInc_tip_nombre()%></td>
                                                <td><%= i.getInc_cat_nombre()%></td>
                                                <td>
                                                    <%
                                                        String estNombre = i.getInc_est_nombre();
                                                        String colorClass = "";
                                                        if ("En Espera".equals(estNombre)) {
                                                            colorClass = "bg-danger";
                                                        } else if ("Enviada".equals(estNombre)) {
                                                            colorClass = "bg-warning";
                                                        } else if ("Realizada".equals(estNombre)) {
                                                            colorClass = "bg-success";
                                                        }
                                                    %>
                                                    <span class="badge <%= colorClass%>"><%= estNombre%></span>
                                                </td>
                                                <td>
                                                    <button type="button" class="btn btn-sm btn-primary" data-toggle="modal" data-target="#editarIncidenciaModal<%= i.getInc_id()%>">Editar</button>
                                                    <button type="button" class="btn btn-warning btn-sm" data-toggle="modal" data-target="#confirmarIncidenciaModal<%= i.getInc_id()%>">Confirmar</button>
                                                    <a href="Controlador?accion=eliminarIncidencia&id=<%= i.getInc_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
                                                </td>
                                            </tr>
                                            <!-- Modal de editar incidencia -->
                                        <div class="modal fade" id="editarIncidenciaModal<%= i.getInc_id()%>" tabindex="-1" role="dialog" aria-labelledby="editarIncidenciaModalLabel" aria-hidden="true">
                                            <div class="modal-dialog" role="document">
                                                <div class="modal-content">
                                                    <div class="modal-header">
                                                        <h5 class="modal-title" id="editarIncidenciaModalLabel<%= i.getInc_id()%>">Editar Incidencia</h5>
                                                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                                            <span aria-hidden="true">&times;</span>
                                                        </button>
                                                    </div>
                                                    <div class="modal-body">
                                                        <form action="Controlador">
                                                            <input name="id" value="<%= i.getInc_id()%>" hidden>
                                                            <div class="form-group">
                                                                <label for="tecnicoEditar<%= i.getInc_id()%>">Técnico</label>
                                                                <% if (i.getNombre_tecnico() == null) {%>
                                                                <input type="text" class="form-control" id="tecnicoEditar<%= i.getInc_id()%>" name="txtTecnico" value="No Registrado" readonly>
                                                                <% } else {%>
                                                                <input type="text" class="form-control" id="tecnicoEditar<%= i.getInc_id()%>" name="txtTecnico" value="<%= i.getNombre_tecnico()%>" readonly>
                                                                <% }%>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="usuarioEditar" >Usuario</label>
                                                                <input type="text" class="form-control" id="usuarioEditar" name="txtUsuario" value="<%= i.getNombre_usuario()%>" readonly>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="tituloEditar">Titulo</label>
                                                                <input type="text" class="form-control" id="tituloEditar" name="txtTitulo" value="<%= i.getInc_titulo()%>" readonly>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="descripcionEditar<%= i.getInc_id()%>">Descripción</label>
                                                                <textarea class="form-control" id="descripcionEditar<%= i.getInc_id()%>" rows="3" placeholder="Descripción de la Incidencia" name="txtDescripcion" readonly><%= i.getInc_descripcion()%></textarea>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="solucionEditar<%= i.getInc_id()%>">Solución</label>
                                                                <% if (i.getInc_solucion() == null) {%>
                                                                <input type="text" class="form-control" id="solucionEditar<%= i.getInc_id()%>" name="txtSolucion" value="Sin Respuesta del Tecnico" readonly>
                                                                <% } else {%>
                                                                <textarea type="text" class="form-control" id="solucionEditar<%= i.getInc_id()%>" name="txtSolucion" readonly><%= i.getInc_solucion()%></textarea>
                                                                <% }%>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="fechaEditar">Fecha</label>
                                                                <input type="date" class="form-control" id="fechaEditar" name="txtFecha" value="<%= i.getInc_fecha_crecaion()%>" readonly>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="estadoEditar">Estado</label>
                                                                <select class="form-control" id="estadoEditar<%= i.getEst_inc_id()%>" name="txtEst">
                                                                    <%
                                                                        EstadosIncidenciasDAO edao = new EstadosIncidenciasDAO();
                                                                        List<EstadosIncidencias> listae1 = edao.listarEstadosIncidencias();
                                                                        Iterator<EstadosIncidencias> iterat = listae1.iterator();
                                                                        EstadosIncidencias eei = null;
                                                                        while (iterat.hasNext()) {
                                                                            eei = iterat.next();
                                                                    %>
                                                                    <option value="<%= eei.getEst_inc_id()%>" <%= eei.getEst_inc_id() == i.getEst_inc_id() ? "selected" : ""%>><%= eei.getEst_inc_tipo()%></option>
                                                                    <% }%>
                                                                </select>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="equipoEditar">Equipo</label>
                                                                <select class="form-control" id="equipoEditar<%= i.getEqu_id()%>" name="txtEqui">
                                                                    <%
                                                                        EquipoDAO eqdao = new EquipoDAO();
                                                                        List<Equipo> listaeq = eqdao.listarEquipo();
                                                                        Iterator<Equipo> iteratorrr = listaeq.iterator();
                                                                        Equipo eq = null;
                                                                        int equipoSeleccionadoId = i.getEqu_id(); // Obtén el ID del equipo seleccionado
                                                                        while (iteratorrr.hasNext()) {
                                                                            eq = iteratorrr.next();
                                                                    %>
                                                                    <option value="<%= eq.getEqu_id()%>" <%= eq.getEqu_id() == equipoSeleccionadoId ? "selected" : ""%>><%= eq.getEqu_nombre()%></option>
                                                                    <% }%>
                                                                </select>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="estadoEditar">Tipo de Incidencia</label>
                                                                <select class="form-control" id="tipoEditar" value="<%= i.getEst_inc_id()%>" name="txtTip">
                                                                    <%
                                                                        TiposIncidenciasDAO tidao = new TiposIncidenciasDAO();
                                                                        List<TiposIncidencias> listae2 = tidao.listarTiposIncidencias();
                                                                        Iterator<TiposIncidencias> iteratt = listae2.iterator();
                                                                        TiposIncidencias tt = null;
                                                                        while (iteratt.hasNext()) {
                                                                            tt = iteratt.next();
                                                                    %>
                                                                    <option value="<%= tt.getTip_id()%>" <%= tt.getTip_id() == i.getTip_id() ? "selected" : ""%>><%= tt.getTip_nombre()%></option>
                                                                    <% }%>
                                                                </select>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="categoriaEditar">Categoria de Incidencia</label>
                                                                <select class="form-control" id="categoriaEditar<%= i.getEst_inc_id()%>" name="txtCat">
                                                                    <%
                                                                        CategoriasIncidenciasDAO ciidao = new CategoriasIncidenciasDAO();
                                                                        List<CategoriasIncidencias> listae3 = ciidao.listarCategoriasIncidentes();
                                                                        Iterator<CategoriasIncidencias> iterattt = listae3.iterator();
                                                                        CategoriasIncidencias to = null;
                                                                        int categoriaSeleccionadoId = i.getCat_id();
                                                                        while (iterattt.hasNext()) {
                                                                            to = iterattt.next();
                                                                    %>
                                                                    <option value="<%= to.getCat_id()%>" <%= to.getCat_id() == categoriaSeleccionadoId ? "selected" : ""%>><%= to.getCat_nombre()%></option>
                                                                    <% }%>
                                                                </select>
                                                            </div>
                                                            <input name="accion" value="actualizarIncidencia" hidden>
                                                            <button type="submit" class="btn btn-primary">Guardar Cambios</button>
                                                        </form>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <!-- Modal de confirmar incidencia -->
                                        <div class="modal fade" id="confirmarIncidenciaModal<%= i.getInc_id()%>" tabindex="-1" role="dialog" aria-labelledby="confirmarIncidenciaModalLabel" aria-hidden="true">
                                            <div class="modal-dialog" role="document">
                                                <div class="modal-content">
                                                    <div class="modal-header">
                                                        <h5 class="modal-title" id="confirmarIncidenciaModalLabel<%= i.getInc_id()%>">Confirmar Incidencia</h5>
                                                        <h5 class="modal-title" id="confirmarIncidenciaModalLabel<%= i.getInc_id()%>">Asigna un Técnico a la Incidencia</h5>
                                                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                                            <span aria-hidden="true">&times;</span>
                                                        </button>
                                                    </div>
                                                    <div class="modal-body">
                                                        <form action="Controlador">
                                                            <input name="id" value="<%= i.getInc_id()%>" hidden>
                                                            <div class="form-group">
                                                                <label for="tecnicoEditar<%= i.getInc_id()%>">Técnico</label>
                                                                <% if (i.getNombre_tecnico() == null) {%>
                                                                <input type="text" class="form-control" id="tecnicoEditar<%= i.getInc_id()%>" name="txtTecnico" value="No Registrado" readonly>
                                                                <% } else {%>
                                                                <input type="text" class="form-control" id="tecnicoEditar<%= i.getInc_id()%>" name="txtTecnico" value="<%= i.getNombre_tecnico()%>" readonly>
                                                                <% }%>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="usuarioEditar" >Usuario</label>
                                                                <input type="text" class="form-control" id="usuarioEditar" name="txtUsuario" value="<%= i.getNombre_usuario()%>" readonly>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="tituloEditar">Titulo</label>
                                                                <input type="text" class="form-control" id="tituloEditar" name="txtTitulo" value="<%= i.getInc_titulo()%>" readonly>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="descripcionEditar<%= i.getInc_id()%>">Descripción</label>
                                                                <textarea class="form-control" id="descripcionEditar<%= i.getInc_id()%>" rows="3" placeholder="Descripción de la Incidencia" name="txtDescripcion" readonly><%= i.getInc_descripcion()%></textarea>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="solucionEditar<%= i.getInc_id()%>">Solución</label>
                                                                <% if (i.getInc_solucion() == null) {%>
                                                                <input type="text" class="form-control" id="solucionEditar<%= i.getInc_id()%>" name="txtSolucion" value="Sin Respuesta del Tecnico" readonly>
                                                                <% } else {%>
                                                                <textarea type="text" class="form-control" id="solucionEditar<%= i.getInc_id()%>" name="txtSolucion" readonly><%= i.getInc_solucion()%></textarea>
                                                                <% }%>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="fechaEditar">Fecha</label>
                                                                <input type="date" class="form-control" id="fechaEditar" name="txtFecha" value="<%= i.getInc_fecha_crecaion()%>" readonly>
                                                            </div>
                                                            <div class="form-group">
                                                                <label for="tecnicoAsignar">Tecnico a Asignar</label>
                                                                <select class="form-control" id="tecnicoAsignar" name="txtTec">
                                                                    <%
                                                                        UsuarioDAO uudaoo = new UsuarioDAO();
                                                                        List<Usuario> listaUU = uudaoo.buscarPorTecnico();
                                                                        Iterator<Usuario> it = listaUU.iterator();
                                                                        Usuario uo = null;
                                                                        while (it.hasNext()) {
                                                                            uo = it.next();
                                                                    %>
                                                                    <option value="<%= uo.getUsu_id()%>"><%= uo.getUsu_nombre()%> / <%= uo.getUsu_correo()%></option>
                                                                    <% }%>
                                                                </select>
                                                            </div>
                                                            <input name="accion" value="confirmarIncidencia" hidden>
                                                            <button type="submit" class="btn btn-primary">Confirmar Incidencia</button>
                                                        </form>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <% } %>
                                        <!-- Puedes agregar más filas aquí -->
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Tabla de Estados de Incidencias -->
            <div class="table-responsive">
                <!-- Acordeón -->
                <div class="accordion" id="estado_incidencias">
                    <div class="card">
                        <div class="card-header" id="headingEstados">
                            <h5 class="mb-0">
                                <button class="btn btn-link" type="button" data-toggle="collapse" data-target="#collapseEstados" aria-expanded="true" aria-controls="collapseEstados">
                                    Estados de Incidencias
                                </button>
                            </h5>
                        </div>

                        <div id="collapseEstados" class="collapse" aria-labelledby="headingEstados" data-parent="#estado_incidencias">
                            <div class="card-body">
                                <!-- Tabla de estados de incidencias -->
                                <button type="button" class="btn btn-success mb-3" data-toggle="modal" data-target="#agregarEstadoModal">Agregar Nuevo Estado</button>
                                <div class="table-responsive" id="tablaEstadosContainer">
                                    <table class="table table-bordered">
                                        <thead>
                                            <tr>
                                                <th>ID</th>
                                                <th>Tipo de Estado</th>
                                                <th>Acciones</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <%
                                                EstadosIncidenciasDAO eidao = new EstadosIncidenciasDAO();
                                                List<EstadosIncidencias> listaEI = eidao.listarEstadosIncidencias();
                                                Iterator<EstadosIncidencias> iterat = listaEI.iterator();
                                                EstadosIncidencias ei = null;
                                                while (iterat.hasNext()) {
                                                    ei = iterat.next();
                                            %>
                                            <tr>
                                                <td><%= ei.getEst_inc_id()%></td>
                                                <td><%= ei.getEst_inc_tipo()%></td>
                                                <td>
                                                    <button type="button" class="btn btn-sm btn-primary" data-toggle="modal" data-target="#editarEstadoModal<%= ei.getEst_inc_id()%>">Editar</button>
                                                    <a href="Controlador?accion=eliminarEstadoIncidencia&id=<%= ei.getEst_inc_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
                                                </td>
                                            </tr>
                                            <!-- Modal para Editar Estado -->
                                        <div class="modal fade" id="editarEstadoModal<%= ei.getEst_inc_id()%>" tabindex="-1" role="dialog" aria-labelledby="editarEstadoModalLabel" aria-hidden="true">
                                            <div class="modal-dialog" role="document">
                                                <div class="modal-content">
                                                    <div class="modal-header">
                                                        <h5 class="modal-title" id="editarEstadoModalLabel<%= ei.getEst_inc_id()%>">Editar Estado</h5>
                                                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                                            <span aria-hidden="true">&times;</span>
                                                        </button>
                                                    </div>
                                                    <div class="modal-body">
                                                        <form>
                                                            <input name="id" value="<%= ei.getEst_inc_id()%>" hidden>
                                                            <div class="form-group">
                                                                <label for="tipoEstadoEditar">Tipo de Estado</label>
                                                                <input type="text" class="form-control" id="tipoEstadoEditar" placeholder="Tipo de Estado" name="txtEstadoI" value="<%= ei.getEst_inc_tipo()%>" required>
                                                            </div>
                                                            <input name="accion" value="actualizarEstadoIncidencia" hidden>
                                                            <button type="submit" class="btn btn-primary">Guardar Cambios</button>
                                                        </form>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <% } %>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Acordeón para Tipos de Incidencias -->
            <div class="table-responsive">
                <div class="accordion" id="accordionTiposIncidencias">
                    <div class="card">
                        <div class="card-header" id="headingTiposIncidencias">
                            <h5 class="mb-0">
                                <button class="btn btn-link" type="button" data-toggle="collapse" data-target="#collapseTiposIncidencias" aria-expanded="true" aria-controls="collapseTiposIncidencias">
                                    Tipos de Incidencias
                                </button>
                            </h5>
                        </div>

                        <div id="collapseTiposIncidencias" class="collapse" aria-labelledby="headingTiposIncidencias" data-parent="#accordionTiposIncidencias">
                            <div class="card-body">
                                <!-- Tabla de tipos de incidencias -->
                                <button type="button" class="btn btn-success mb-3" data-toggle="modal" data-target="#agregarTipoIncidenciaModal">Agregar Nuevo Tipo de Incidencia</button>
                                <div class="table-responsive" id="tablaTiposIncidenciasContainer">
                                    <table class="table table-bordered">
                                        <thead>
                                            <tr>
                                                <th>ID</th>
                                                <th>Tipo de Incidencia</th>
                                                <th>Acciones</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <%
                                                TiposIncidenciasDAO tidao = new TiposIncidenciasDAO();
                                                List<TiposIncidencias> listaTI = tidao.listarTiposIncidencias();
                                                Iterator<TiposIncidencias> it = listaTI.iterator();
                                                TiposIncidencias ti = null;
                                                while (it.hasNext()) {
                                                    ti = it.next();
                                            %>
                                            <tr>
                                                <td><%= ti.getTip_id()%></td>
                                                <td><%= ti.getTip_nombre()%></td>
                                                <td>
                                                    <button type="button" class="btn btn-sm btn-primary" data-toggle="modal" data-target="#editarTipoIncidenciaModal<%= ti.getTip_id()%>">Editar</button>
                                                    <a href="Controlador?accion=eliminarTipoIncidencia&id=<%= ti.getTip_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
                                                </td>
                                            </tr>
                                            <!-- Modal para Editar Tipo de Incidencia -->
                                        <div class="modal fade" id="editarTipoIncidenciaModal<%= ti.getTip_id()%>" tabindex="-1" role="dialog" aria-labelledby="editarTipoIncidenciaModalLabel" aria-hidden="true">
                                            <div class="modal-dialog" role="document">
                                                <div class="modal-content">
                                                    <div class="modal-header">
                                                        <h5 class="modal-title" id="editarTipoIncidenciaModalLabel">Editar Tipo de Incidencia</h5>
                                                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                                            <span aria-hidden="true">&times;</span>
                                                        </button>
                                                    </div>
                                                    <div class="modal-body">
                                                        <form id="editarTipoIncidenciaForm" action="Controlador">
                                                            <input name="id" value="<%= ti.getTip_id()%>" hidden>
                                                            <div class="form-group">
                                                                <label for="nombreTipoIncidencia">Nombre</label>
                                                                <input type="text" class="form-control" id="nombreTipoIncidencia" placeholder="Nombre del Tipo de Incidencia" name="txtTipoI" value="<%= ti.getTip_nombre()%>" required>
                                                            </div>
                                                            <!-- Aquí puedes añadir más campos según sea necesario -->
                                                            <input name="accion" value="actualizarTipoIncidencia" hidden>
                                                            <button type="submit" class="btn btn-primary">Guardar Cambios</button>
                                                        </form>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <% }%>
                                        <!-- Puedes agregar más filas aquí -->
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Acordeón de Equipos -->
            <div class="table-responsive">
                <div class="accordion" id="accordionEquipos">
                    <div class="card">
                        <div class="card-header" id="headingEquipos">
                            <h5 class="mb-0">
                                <button class="btn btn-link" type="button" data-toggle="collapse" data-target="#collapseEquipos" aria-expanded="true" aria-controls="collapseEquipos">
                                    Equipos
                                </button>
                            </h5>
                        </div>

                        <div id="collapseEquipos" class="collapse" aria-labelledby="headingEquipos" data-parent="#accordionEquipos">
                            <div class="card-body">
                                <!-- Botón para agregar nuevo equipo -->
                                <button type="button" class="btn btn-success mb-3" data-toggle="modal" data-target="#agregarEquipoModal">
                                    Agregar Nuevo Equipo
                                </button>

                                <!-- Tabla de Equipos -->
                                <table class="table table-bordered">
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Nombre</th>
                                            <th>Acciones</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <%
                                            EquipoDAO eqdao = new EquipoDAO();
                                            List<Equipo> listaE = eqdao.listarEquipo();
                                            Iterator<Equipo> iterato = listaE.iterator();
                                            Equipo e = null;
                                            while (iterato.hasNext()) {
                                                e = iterato.next();
                                        %>
                                        <tr>
                                            <td><%= e.getEqu_id()%></td>
                                            <td><%= e.getEqu_nombre()%></td>
                                            <td>
                                                <button type="button" class="btn btn-sm btn-primary" data-toggle="modal" data-target="#editarEquipoModal<%= e.getEqu_id()%>">Editar</button>
                                                <a href="Controlador?accion=eliminarEquipo&id=<%= e.getEqu_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
                                            </td>
                                        </tr>
                                        <!-- Modal para editar un equipo -->
                                    <div class="modal fade" id="editarEquipoModal<%= e.getEqu_id()%>" tabindex="-1" role="dialog" aria-labelledby="editarEquipoModalLabel" aria-hidden="true">
                                        <div class="modal-dialog" role="document">
                                            <div class="modal-content">
                                                <div class="modal-header">
                                                    <h5 class="modal-title" id="editarEquipoModalLabel<%= e.getEqu_id()%>">Editar Equipo</h5>
                                                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                                        <span aria-hidden="true">&times;</span>
                                                    </button>
                                                </div>
                                                <div class="modal-body">
                                                    <form action="Controlador">
                                                        <input name="id" value="<%= e.getEqu_id()%>" hidden>
                                                        <div class="form-group">
                                                            <label for="nombreEquipoEditar">Nombre</label>
                                                            <input type="text" class="form-control" id="nombreEquipoEditar<%= e.getEqu_nombre()%>" placeholder="Nombre del Equipo" value="<%= e.getEqu_nombre()%>" name="txtEquipo">
                                                        </div>
                                                        <input name="accion" value="actualizarEquipo" hidden>
                                                        <button type="submit" class="btn btn-primary">Guardar Cambios</button>
                                                    </form>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <% }%>
                                    <!-- Puedes agregar más filas aquí -->
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Acordeón de Estados de Usuarios -->
            <div class="table-responsive">
                <div class="accordion" id="accordionEstadosUsuarios">
                    <div class="card">
                        <div class="card-header" id="headingEstadosUsuarios">
                            <h5 class="mb-0">
                                <button class="btn btn-link" type="button" data-toggle="collapse" data-target="#collapseEstadosUsuarios" aria-expanded="true" aria-controls="collapseEstadosUsuarios">
                                    Estados de Usuarios
                                </button>
                            </h5>
                        </div>

                        <div id="collapseEstadosUsuarios" class="collapse" aria-labelledby="headingEstadosUsuarios" data-parent="#accordionEstadosUsuarios">
                            <div class="card-body">
                                <!-- Botón para agregar nuevo estado de usuario -->
                                <button type="button" class="btn btn-success mb-3" data-toggle="modal" data-target="#agregarEstadoUsuarioModal">
                                    Agregar Nuevo Estado de Usuario
                                </button>

                                <!-- Tabla de Estados de Usuarios -->
                                <table class="table table-bordered">
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Estado</th>
                                            <th>Acciones</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <%
                                            EstadosUsuariosDAO eudao = new EstadosUsuariosDAO();
                                            List<EstadosUsuarios> listaEU = eudao.listarEstadosUsuarios();
                                            Iterator<EstadosUsuarios> iterator = listaEU.iterator();
                                            EstadosUsuarios eu = null;
                                            while (iterator.hasNext()) {
                                                eu = iterator.next();
                                        %>
                                        <tr>
                                            <td><%= eu.getEst_usu_id()%></td>
                                            <td><%= eu.getEst_usu_tipo()%></td>
                                            <td>
                                                <button type="button" class="btn btn-sm btn-primary" data-toggle="modal" data-target="#editarEstadoUsuarioModal<%= eu.getEst_usu_id()%>">
                                                    Editar
                                                </button>
                                                <a href="Controlador?accion=eliminarEstadoUsuario&id=<%= eu.getEst_usu_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
                                            </td>
                                        </tr>
                                        <!-- Modal para editar Estado de Usuario -->
                                    <div class="modal fade" id="editarEstadoUsuarioModal<%= eu.getEst_usu_id()%>" tabindex="-1" role="dialog" aria-labelledby="editarEstadoUsuarioModalLabel<%= eu.getEst_usu_id()%>" aria-hidden="true">
                                        <div class="modal-dialog" role="document">
                                            <div class="modal-content">
                                                <div class="modal-header">
                                                    <h5 class="modal-title" id="editarEstadoUsuarioModalLabel<%= eu.getEst_usu_id()%>">Editar Estado de Usuario</h5>
                                                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                                        <span aria-hidden="true">&times;</span>
                                                    </button>
                                                </div>
                                                <div class="modal-body">
                                                    <form action="Controlador">
                                                        <input name="id" value="<%= eu.getEst_usu_id()%>" hidden>
                                                        <div class="form-group">
                                                            <label for="estadoUsuarioEditar<%= eu.getEst_usu_tipo()%>">Estado</label>
                                                            <input type="text" class="form-control" id="estadoUsuarioEditar<%= eu.getEst_usu_tipo()%>" placeholder="Estado del Usuario" value="<%= eu.getEst_usu_tipo()%>" name="txtEstado">
                                                        </div>
                                                        <input name="accion" value="actualizarEstadoUsuario" hidden>
                                                        <button type="submit" class="btn btn-primary">Guardar Cambios</button>
                                                    </form>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <% }%>
                                    <!-- Puedes agregar más filas aquí -->
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>



        <!-- Modal para agregar nueva Incidencia -->
        <div class="modal fade" id="agregarIncidenciaModal" tabindex="-1" role="dialog" aria-labelledby="agregarIncidenciaModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="agregarIncidenciaModalLabel">Agregar Nueva Incidencia</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form action="Controlador">
                            <div class="form-group">
                                <label for="usuarioNuevo">Usuario</label>
                                <select class="form-control" id="usuarioNuevo" name="txtUsu" required>
                                    <option value="" disabled selected>Selecciona una opción</option>
                                    <%
                                        UsuarioDAO uuudao = new UsuarioDAO();
                                        List<Usuario> listaUU = uuudao.listarUsuarios();
                                        for (Usuario uuu : listaUU) {
                                    %>
                                    <option value="<%= uuu.getUsu_id()%>"><%= uuu.getUsu_nombre()%> / <%= uuu.getUsu_correo()%> / <%= uuu.getUsu_id()%> / <%= uuu.getUsu_estado_nombre()%> </option>
                                    <% }%>
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="tituloNueva">Titulo</label>
                                <input type="text" class="form-control" id="tituloNueva" name="txtTitulo" required>
                            </div>
                            <div class="form-group">
                                <label for="descripcionNueva">Descripción</label>
                                <textarea class="form-control" id="descripcionNueva" rows="3" placeholder="Descripción de la Incidencia" name="txtDescripcion" required></textarea>
                            </div>
                            <div class="form-group">
                                <label for="fechaNueva">Fecha</label>
                                <input type="date" class="form-control" id="fechaNueva" name="txtFecha" required>
                            </div>
                            <div class="form-group">
                                <label for="equipoNueva">Equipo</label>
                                <select class="form-control" id="equipoNueva<%= i.getEqu_id()%>" name="txtEqui">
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
                                <select class="form-control" id="tipoNuevo" name="txtTip" required>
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
                                <select class="form-control" id="categoriaNueva" name="txtCat" required>
                                    <%
                                        CategoriasIncidenciasDAO ciiiidao = new CategoriasIncidenciasDAO();
                                        List<CategoriasIncidencias> listae3 = ciiiidao.listarCategoriasIncidentes();
                                        for (CategoriasIncidencias ci : listae3) {
                                    %>
                                    <option value="<%= ci.getCat_id()%>"><%= ci.getCat_nombre()%></option>
                                    <% }%>
                                </select>
                            </div>
                            <input name="accion" value="agregarIncidenciaAdmin" hidden>
                            <button type="submit" class="btn btn-primary">Agregar Incidencia</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>





        <!-- Modal para agregar Estado de Usuario -->
        <div class="modal fade" id="agregarEstadoUsuarioModal" tabindex="-1" role="dialog" aria-labelledby="agregarEstadoUsuarioModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="agregarEstadoUsuarioModalLabel">Agregar Nuevo Estado de Usuario</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form action="Controlador">
                            <div class="form-group">
                                <label for="estadoUsuarioAgregar">Estado</label>
                                <input type="text" class="form-control" id="estadoUsuarioAgregar" placeholder="Nuevo Estado de Usuario" name="txtEstado" required>
                            </div>
                            <input name ="accion" value="agregarEstadoUsuario" hidden>
                            <button type="submit" class="btn btn-success">Agregar Estado</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>

        <!--Modal para agregar una categoria de incidencia -->
        <div class="modal fade" id="agregarCategoriaModal" tabindex="-1" aria-labelledby="agregarCategoriaModalLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header bg-primary text-white">
                        <h5 class="modal-title" id="agregarCategoriaModalLabel">Agregar Categoría</h5>
                        <button type="button" class="close text-white" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form action="Controlador">
                            <div class="form-group">
                                <label for="nombreCategoria">Nombre</label>
                                <input type="text" class="form-control" id="nombreCategoria" placeholder="Nombre de la categoría" name="txtCategoria" required>
                            </div>
                            <input name="accion" value="agregarCategoria" hidden>
                            <button type="submit" class="btn btn-success btn-block">Agregar Categoría</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>



        <!-- Modal para Agregar Tipo de Incidencia -->
        <div class="modal fade" id="agregarTipoIncidenciaModal" tabindex="-1" role="dialog" aria-labelledby="agregarTipoIncidenciaModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="agregarTipoIncidenciaModalLabel">Agregar Nuevo Tipo de Incidencia</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form id="agregarTipoIncidenciaForm" action="Controlador">
                            <div class="form-group">
                                <label for="tipoIncidencia">Tipo de Incidencia</label>
                                <input type="text" class="form-control" id="tipoIncidencia" placeholder="Ingrese el tipo de incidencia" name="txtTipoI" required>
                            </div>
                            <input name="accion" value="agregarTipoIncidencia" hidden>
                            <button type="submit" class="btn btn-success">Agregar Tipo de Incidencia</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>



        <!-- Modal para agregar un nuevo equipo -->
        <div class="modal fade" id="agregarEquipoModal" tabindex="-1" role="dialog" aria-labelledby="agregarEquipoModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="agregarEquipoModalLabel">Agregar Nuevo Equipo</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form action="Controlador">
                            <div class="form-group">
                                <label for="nombreEquipo">Nombre</label>
                                <input type="text" class="form-control" id="nombreEquipo" placeholder="Nombre del Equipo" name="txtEquipo" required>
                            </div>
                            <input name="accion" value="agregarEquipo" hidden>
                            <button type="submit" class="btn btn-success">Agregar Equipo</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>




        <!-- Modal para Agregar Estado -->
        <div class="modal fade" id="agregarEstadoModal" tabindex="-1" role="dialog" aria-labelledby="agregarEstadoModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="agregarEstadoModalLabel">Agregar Nuevo Estado</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form id="agregarEstadoForm" action="Controlador">
                            <div class="form-group">
                                <label for="tipoEstado">Tipo de Estado</label>
                                <input type="text" class="form-control" id="tipoEstado" placeholder="Ingrese el tipo de estado" name="txtEstadoI" required>
                            </div>
                            <input name="accion" value="agregarEstadoIncidencia" hidden>
                            <button type="submit" class="btn btn-success">Agregar Estado</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>








        <!-- Modal de agregar perfil -->
        <div class="modal fade" id="agregarPerfilUsuarioModal" tabindex="-1" role="dialog" aria-labelledby="agregarPerfilModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="agregarPerfilModalLabel">Agregar Perfil</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form action = "Controlador">
                            <div class="form-group">
                                <label for="tipoAgregar">Tipo</label>
                                <input type="text" class="form-control" id="tipoAgregar" placeholder="Tipo de Perfil" name="txtPerfilE" required>
                            </div>
                            <input name="accion" value="agregarPerfilUsuario" hidden>
                            <button type="submit" class="btn btn-success">Agregar Perfil</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>

        <!-- Modal de agregar usuario -->
        <div class="modal fade" id="agregarUsuarioModal" tabindex="-1" aria-labelledby="registerModalLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header bg-primary text-white">
                        <h5 class="modal-title" id="registerModalLabel">Registro</h5>
                        <button type="button" class="close text-white" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form id="registerForm" action="Controlador">
                            <div class="form-group">
                                <label for="registerName">Nombre</label>
                                <input type="text" class="form-control" id="registerName" placeholder="Ingrese su nombre" name="txtNombre" required>
                            </div>
                            <div class="form-group">
                                <label for="registerCedula">Cédula</label>
                                <input type="text" class="form-control" id="registerCedula" placeholder="Ingrese su cedula de identidad" name="txtCedula" pattern="\d{10}" title="La cédula debe tener exactamente 10 dígitos." required>
                            </div>
                            <div class="form-group">
                                <label for="registerEmail">Correo Electrónico</label>
                                <input type="email" class="form-control" id="registerEmail" placeholder="Ingrese su correo" name="txtCorreo" required>
                            </div>
                            <div class="form-group">
                                <label for="registerPhone">Teléfono</label>
                                <input type="text" class="form-control" id="registerPhone" placeholder="Ingrese su teléfono" name="txtTelefono" required pattern="\d+">
                                <small class="form-text text-muted">Solo se permiten números. Puede iniciar con 0.</small>
                            </div>
                            <div class="form-group">
                                <label for="registerAddress">Dirección de Domicilio</label>
                                <input type="text" class="form-control" id="registerAddress" placeholder="Ingrese su dirección" name="txtDireccion" required>
                            </div>
                            <div class="form-group">
                                <label for="registerPerfil">Perfil</label>
                                <select class="form-control" id="registerPerfil" name="txtPerfil" required>
                                    <%
                                        PerfilDAO pedao = new PerfilDAO();
                                        List<Perfil> listaper = pedao.listarPerfil();
                                        Iterator<Perfil> iterar = listaper.iterator();
                                        Perfil per = null;
                                        while (iterar.hasNext()) {
                                            per = iterar.next();
                                    %>
                                    <option value="<%= per.getPer_id()%>"><%= per.getPer_tipo()%></option>
                                    <% }%>
                                    <!-- Agrega más opciones según tus perfiles -->
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="registerEstado">Estado</label>
                                <select class="form-control" id="registerEstado" name="txtEstado" required>
                                    <%
                                        EstadosUsuariosDAO estdao = new EstadosUsuariosDAO();
                                        List<EstadosUsuarios> listaest = estdao.listarEstadosUsuarios();
                                        Iterator<EstadosUsuarios> iterara = listaest.iterator();
                                        EstadosUsuarios eeeee = null;
                                        while (iterara.hasNext()) {
                                            eeeee = iterara.next();
                                    %>
                                    <option value="<%= eeeee.getEst_usu_id()%>"><%= eeeee.getEst_usu_tipo()%></option>
                                    <% }%>
                                    <!-- Agrega más opciones según tus estados -->
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="registerPassword">Contraseña</label>
                                <input type="password" class="form-control" id="registerPassword" placeholder="Ingrese su contraseña" required>
                            </div>
                            <div class="form-group">
                                <label for="registerConfirmPassword">Confirmar Contraseña</label>
                                <input type="password" class="form-control" id="registerConfirmPassword" placeholder="Confirme su contraseña" name="txtPassword" required>
                            </div>
                            <input name="accion" value="agregarUsuario" hidden>
                            <button type="submit" class="btn btn-secondary btn-block">Registrar</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>

        <!-- Modal de Buscar Usuario -->
        <div class="modal fade" id="buscarUsuarioModal" tabindex="-1" role="dialog" aria-labelledby="buscarUsuarioModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="buscarUsuarioModalLabel">Resultados de Búsqueda</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body" id="resultadoBusqueda">
                        <!-- Aquí se mostrarán los resultados de la búsqueda -->
                    </div>
                </div>
            </div>
        </div>


    </div>
</div>
<div class="container">
    <h2 class="mt-4">Cuadro Estadístico de Barras</h2>
    <div class="mt-4">
        <div class="row">
            <div class="col-sm-2">Category A</div>
            <div class="col-sm-10">
                <div class="bar" style="width: 70%;"></div>
            </div>
        </div>
        <div class="row">
            <div class="col-sm-2">Category B</div>
            <div class="col-sm-10">
                <div class="bar" style="width: 50%;"></div>
            </div>
        </div>
        <div class="row">
            <div class="col-sm-2">Category C</div>
            <div class="col-sm-10">
                <div class="bar" style="width: 85%;"></div>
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
<script src="administrador/scripts_admin.js"></script>
</body>
</html>
