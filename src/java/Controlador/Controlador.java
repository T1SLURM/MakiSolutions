/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Config.Conexion;
import Modelo.CategoriasIncidencias;
import Modelo.Equipo;
import Modelo.EstadosIncidencias;
import Modelo.EstadosTickets;
import Modelo.EstadosUsuarios;
import Modelo.Incidencia;
import Modelo.Mantenimiento;
import Modelo.Perfil;
import Modelo.TiposIncidencias;
import Modelo.Usuario;
import ModeloDAO.CategoriasIncidenciasDAO;
import ModeloDAO.EquipoDAO;
import ModeloDAO.EstadosIncidenciasDAO;
import ModeloDAO.EstadosTicketsDAO;
import ModeloDAO.EstadosUsuariosDAO;
import ModeloDAO.IncidenciaDAO;
import ModeloDAO.MantenimientoDAO;
import ModeloDAO.PerfilDAO;
import ModeloDAO.TiposIncidenciasDAO;
import ModeloDAO.UsuarioDAO;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author User
 */
@WebServlet(name = "Controlador", urlPatterns = {"/Controlador"})
public class Controlador extends HttpServlet {

    String adminWeb = "administrador/adminstador_index.jsp";
    String aprobadorWeb = "aprobador/aprobador_index.jsp";
    String clienteWeb = "cliente/cliente_index.jsp";
    String tecnicoWeb = "tecnico/tecnico_index.jsp";
    String inicio = "index.jsp";
    String mantenimientoWeb = "mantenimiento.jsp";
    String intentosWeb = "intentos.jsp";
    String registroWeb = "registro.jsp";
    String errorWeb = "error.jsp"; 

//    usuario
    Usuario u = new Usuario();
    UsuarioDAO udao = new UsuarioDAO();
    EstadosUsuarios eu = new EstadosUsuarios();
    EstadosUsuariosDAO eudao = new EstadosUsuariosDAO();
    Equipo e = new Equipo();
    EquipoDAO edao = new EquipoDAO();
    CategoriasIncidencias ci = new CategoriasIncidencias();
    CategoriasIncidenciasDAO cidao = new CategoriasIncidenciasDAO();
    EstadosIncidencias ei = new EstadosIncidencias();
    EstadosIncidenciasDAO eidao = new EstadosIncidenciasDAO();
    EstadosTickets et = new EstadosTickets();
    EstadosTicketsDAO etdao = new EstadosTicketsDAO();
    Incidencia i = new Incidencia();
    IncidenciaDAO idao = new IncidenciaDAO();
    Perfil p = new Perfil();
    PerfilDAO pdao = new PerfilDAO();
    TiposIncidencias ti = new TiposIncidencias();
    TiposIncidenciasDAO tidao = new TiposIncidenciasDAO();
    Mantenimiento man = new Mantenimiento();
    MantenimientoDAO mandao = new MantenimientoDAO();
    int idUsu;
    int estadoMantenimiento = mandao.listMantenimiento();//2 es que el sistema esta activo
    Integer intentoSesion;
    String nombreUsuario;
    String correoUsuario;
    java.util.Date fechaActual = new java.util.Date(); // Use fully qualified class name
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // Formato de fecha compatible con el tipo "date" en HTML
    String fechaActualStr = sdf.format(fechaActual);

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Controlador</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Controlador at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String acceso = "";
        String action = request.getParameter("accion");
        request.getSession().setAttribute("estadoMantenimiento", estadoMantenimiento);

        if (action.equalsIgnoreCase("iniciarSesion")) {
            String cor_usu = request.getParameter("txtCorreo");
            correoUsuario = cor_usu;
            String pas_usu = request.getParameter("txtPassword");
            u.setUsu_correo(cor_usu);
            u.setUsu_contrasenia(pas_usu);

            // Obtener el ID del usuario
            idUsu = udao.idUsuario(u);
            u.setUsu_id(idUsu);

            // Obtener el número de intentos de sesión
            intentoSesion = udao.verificarIntento(u);

            // Validar al usuario
            int r = udao.validate(u);
            List<String> listaCorreos = udao.obtenerCorreo();

            if (!listaCorreos.contains(cor_usu)) {
                if (estadoMantenimiento != 2) {
                    acceso = mantenimientoWeb;
                } else {
                    acceso = registroWeb;
                }
            } else if (estadoMantenimiento != 2) {
                // Si está en mantenimiento
                if (idUsu != 0) {
                    request.getSession().setAttribute("id_usuario_sesion", idUsu);
                    nombreUsuario = u.getUsu_nombre();
                    request.getSession().setAttribute("nombreUsuarioSesion", nombreUsuario);
                    switch (r) {
                        case 1:
                            acceso = adminWeb;
                            break;
                        case 2:
                        case 3:
                        case 4:
                            acceso = mantenimientoWeb;
                            break;
                        case 100:
                            acceso = mantenimientoWeb;
                            break;
                        default:
                            acceso = mantenimientoWeb;
                            break;
                    }
                } else {
                    acceso = errorWeb;
                }
            } else {
                // Si no está en mantenimiento
                if (idUsu != 0) {
                    // Verificar intentos de sesión
                    if (intentoSesion != null && intentoSesion > 0) {
                        // Verificar la contraseña
                        String passHash = udao.buscarContraseña(u); // Contraseña almacenada en la base de datos

                        // Convertir la contraseña proporcionada a MD5 para compararla
                        byte[] bytesOfMessage = pas_usu.getBytes("UTF-8");
                        MessageDigest md = null;
                        try {
                            md = MessageDigest.getInstance("MD5");
                        } catch (NoSuchAlgorithmException ex) {
                            Logger.getLogger(Controlador.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        byte[] theMD5digest = md.digest(bytesOfMessage);
                        StringBuilder hexString = new StringBuilder();
                        for (byte b : theMD5digest) {
                            hexString.append(String.format("%02X", b));
                        }
                        String pasHash = hexString.toString();

                        // Comparar el hash de la contraseña proporcionada con el almacenado
                        if (pasHash.equals(passHash)) {
                            request.getSession().setAttribute("id_usuario_sesion", idUsu);
                            nombreUsuario = u.getUsu_nombre();
                            request.getSession().setAttribute("nombreUsuarioSesion", nombreUsuario);
                            switch (r) {
                                case 1:
                                    acceso = adminWeb;
                                    break;
                                case 2:
                                    acceso = clienteWeb;
                                    break;
                                case 3:
                                    acceso = tecnicoWeb;
                                    break;
                                case 4:
                                    acceso = aprobadorWeb;
                                    break;
                                case 100:
                                    acceso = registroWeb;
                                    break;
                                default:
                                    acceso = errorWeb;
                                    break;
                            }
                        } else {
                            // Contraseña incorrecta, manejar intentos fallidos
                            if (intentoSesion != null && intentoSesion > 0) {
                                int cambioIntento = intentoSesion - 1;
                                request.getSession().setAttribute("usuario_intentos", cambioIntento);
                                udao.cambioIntentoUsuario(u, cambioIntento);
                                acceso = errorWeb;
                            } else {
                                acceso = intentosWeb; // Usuario bloqueado por intentos fallidos
                            }
                        }
                    } else if (intentoSesion == 0) {
                        request.getSession().setAttribute("id_usuario_sesion", idUsu);
                        nombreUsuario = u.getUsu_nombre();
                        request.getSession().setAttribute("nombreUsuarioSesion", nombreUsuario);
                        acceso = intentosWeb; // Usuario bloqueado por intentos fallidos
                    }
                } else {
                    // Usuario no existe
                    if (intentoSesion != null && intentoSesion > 0) {
                        int cambioIntento = intentoSesion - 1;
                        request.getSession().setAttribute("usuario_intentos", cambioIntento);
                        udao.cambioIntentoUsuario(u, cambioIntento);
                        acceso = errorWeb;
                    } else {
                        acceso = intentosWeb;
                    }
                }
            }
        } else if (action.equalsIgnoreCase("RegistrarUsuario")) {
            try {
                String nom = request.getParameter(("txtNombre"));
                String cor = request.getParameter(("txtCorreo"));
                String telf = request.getParameter(("txtTelefono"));
                String dir = request.getParameter(("txtDireccion"));
                String pass = request.getParameter("txtPassword");
                String ced = request.getParameter("txtCedula");
                byte[] bytesOfMessage = pass.getBytes("UTF-8");

                // Paso 2: Obtener una instancia de MessageDigest para el algoritmo MD5
                MessageDigest md = MessageDigest.getInstance("MD5");

                // Paso 3: Calcular el hash MD5 de los bytes de la cadena
                byte[] theMD5digest = md.digest(bytesOfMessage);

                // Paso 4: Convertir el resultado a una representación legible (opcional)
                StringBuilder hexString = new StringBuilder();
                for (byte b : theMD5digest) {
                    hexString.append(String.format("%02X", b));
                }
                u.setUsu_nombre(nom);
                u.setUsu_correo(cor);
                u.setUsu_telefono(telf);
                u.setUsu_direccion(dir);
                u.setUsu_dni(ced);
                u.setPer_id(2);
                u.setUsu_contrasenia(hexString.toString());
                u.setEst_usu_id(1);
                udao.addUsuario(u);
                acceso = inicio;
            } catch (Exception e) {
            }
        } else if (action.equalsIgnoreCase("agregarEstadoUsuario")) {
            String est = request.getParameter(("txtEstado"));
            eu.setEst_usu_tipo(est);
            eudao.addEstadosUsuarios(eu);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("actualizarEstadoUsuario")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String est = request.getParameter("txtEstado");
            eu.setEst_usu_id(id);
            eu.setEst_usu_tipo(est);
            eudao.editEstadosUsuarios(eu);
            acceso = adminWeb;

        } else if (action.equalsIgnoreCase("eliminarEstadoUsuario")) {
            int id = Integer.parseInt(request.getParameter("id"));
            eu.setEst_usu_id(id);
            eudao.delEstadosUsuarios(id);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("agregarEquipo")) {
            String equi = request.getParameter("txtEquipo");
            e.setEqu_nombre(equi);
            edao.addEquipo(e);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("actualizarEquipo")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String equi = request.getParameter("txtEquipo");
            e.setEqu_id(id);
            e.setEqu_nombre(equi);
            edao.editEquipo(e);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("eliminarEquipo")) {
            int id = Integer.parseInt(request.getParameter("id"));
            e.setEqu_id(id);
            edao.delEquipo(id);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("agregarTipoIncidencia")) {
            String nom = request.getParameter("txtTipoI");
            ti.setTip_nombre(nom);
            tidao.addTiposIncidencias(ti);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("actualizarTipoIncidencia")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String nom = request.getParameter("txtTipoI");
            ti.setTip_id(id);
            ti.setTip_nombre(nom);
            tidao.editTiposIncidencias(ti);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("eliminarTipoIncidencia")) {
            int id = Integer.parseInt(request.getParameter("id"));
            ti.setTip_id(id);
            tidao.delTiposIncidencias(id);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("agregarEstadoIncidencia")) {
            String nom = request.getParameter("txtEstadoI");
            ei.setEst_inc_tipo(nom);
            eidao.addEstadosIncidencias(ei);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("actualizarEstadoIncidencia")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String nom = request.getParameter("txtEstadoI");
            ei.setEst_inc_tipo(nom);
            ei.setEst_inc_id(id);
            eidao.editEstadosIncidencias(ei);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("eliminarEstadoIncidencia")) {
            int id = Integer.parseInt(request.getParameter("id"));
            ei.setEst_inc_id(id);
            eidao.delEstadosIncidencias(id);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("agregarIncidenciaAdmin")) {
            String tit = request.getParameter("txtTitulo");
            int usu = Integer.parseInt(request.getParameter("txtUsu"));
            int cat = Integer.parseInt(request.getParameter("txtCat"));
            int tip = Integer.parseInt(request.getParameter("txtTip"));
            String des = request.getParameter("txtDescripcion");
            String fecha = request.getParameter("txtFecha");
            int equ = Integer.parseInt(request.getParameter("txtEqui"));
            i.setEqu_id(equ);
            i.setInc_usu(usu);
            i.setInc_titulo(tit);
            i.setCat_id(cat);
            i.setEst_inc_id(2);
            i.setTip_id(tip);
            i.setInc_descripcion(des);
            i.setInc_fecha_crecaion(fecha);
            idao.addIncidencia(i);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("actualizarIncidencia")) {
            int id = Integer.parseInt(request.getParameter("id"));
            int cat = Integer.parseInt(request.getParameter("txtCat"));
            int tip = Integer.parseInt(request.getParameter("txtTip"));
            int est = Integer.parseInt(request.getParameter("txtEst"));
            int equ = Integer.parseInt(request.getParameter("txtEqui"));
            i.setEqu_id(equ);
            i.setInc_id(id);
            i.setCat_id(cat);
            i.setEst_inc_id(est);
            i.setTip_id(tip);
            idao.editIncidencia(i);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("eliminarIncidencia")) {
            int id = Integer.parseInt(request.getParameter("id"));
            i.setInc_id(id);
            idao.delIncidencia(id);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("confirmarIncidencia")) {
            int id = Integer.parseInt(request.getParameter("id"));
            int idTec = Integer.parseInt(request.getParameter("txtTec"));
            i.setInc_tec(idTec);
            i.setInc_id(id);
            idao.confirmarIncidencia(i);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("agregarPerfilUsuario")) {
            String nom = request.getParameter("txtPerfilE");
            p.setPer_tipo(nom);
            pdao.addPerfil(p);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("editarPerfilUsuario")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String nom = request.getParameter("txtPerfilE");
            p.setPer_id(id);
            p.setPer_tipo(nom);
            pdao.editPerfil(p);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("eliminarPerfilUsuario")) {
            int id = Integer.parseInt(request.getParameter("id"));
            p.setPer_id(id);
            pdao.delPerfil(id);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("agregarUsuario")) {
            try {
                String nom = request.getParameter(("txtNombre"));
                String cor = request.getParameter(("txtCorreo"));
                String telf = request.getParameter(("txtTelefono"));
                String dir = request.getParameter(("txtDireccion"));
                String ced = request.getParameter(("txtCedula"));
                int perfil = Integer.parseInt(request.getParameter("txtPerfil"));
                int estado = Integer.parseInt(request.getParameter("txtEstado"));
                String pass = request.getParameter("txtPassword");
                byte[] bytesOfMessage = pass.getBytes("UTF-8");

                // Paso 2: Obtener una instancia de MessageDigest para el algoritmo MD5
                MessageDigest md = MessageDigest.getInstance("MD5");

                // Paso 3: Calcular el hash MD5 de los bytes de la cadena
                byte[] theMD5digest = md.digest(bytesOfMessage);

                // Paso 4: Convertir el resultado a una representación legible (opcional)
                StringBuilder hexString = new StringBuilder();
                for (byte b : theMD5digest) {
                    hexString.append(String.format("%02X", b));
                }
                u.setUsu_nombre(nom);
                u.setUsu_correo(cor);
                u.setUsu_telefono(telf);
                u.setUsu_direccion(dir);
                u.setPer_id(perfil);
                u.setUsu_contrasenia(hexString.toString());
                u.setEst_usu_id(estado);
                u.setUsu_dni(ced);
                udao.addUsuario(u);
                acceso = adminWeb;
            } catch (Exception e) {
            }
        } else if (action.equalsIgnoreCase("actualizarUsuario")) {
            String nom = request.getParameter(("txtNombre"));
            String cor = request.getParameter(("txtCorreo"));
            String telf = request.getParameter(("txtTelefono"));
            String dir = request.getParameter(("txtDireccion"));
            String ced = request.getParameter(("txtCedula"));
            int perfil = Integer.parseInt(request.getParameter("txtPerfil"));
            int estado = Integer.parseInt(request.getParameter("txtEstado"));
            int id = Integer.parseInt(request.getParameter("id"));
            u.setUsu_id(id);
            u.setUsu_nombre(nom);
            u.setUsu_correo(cor);
            u.setUsu_telefono(telf);
            u.setUsu_direccion(dir);
            u.setPer_id(perfil);
            u.setEst_usu_id(estado);
            u.setUsu_dni(ced);
            udao.editUsuario(u);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("eliminarUsuario")) {
            int id = Integer.parseInt(request.getParameter("id"));
            u.setUsu_id(id);
            udao.delUsuario(id);
            acceso = adminWeb;

        } else if (action.equalsIgnoreCase("eliminarCategoria")) {
            int id = Integer.parseInt(request.getParameter("id"));
            ci.setCat_id(id);
            cidao.delCategoriasIncidentes(id);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("agregarCategoria")) {
            String nom = request.getParameter("txtCategoria");
            ci.setCat_nombre(nom);
            cidao.addCategoriasIncidentes(ci);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("actualizarCategoria")) {
            String nom = request.getParameter("txtCategoria");
            int id = Integer.parseInt(request.getParameter("id"));
            ci.setCat_id(id);
            ci.setCat_nombre(nom);
            cidao.editCategoriasIncidentes(ci);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("buscarNombreCategoria")) {
            String cat = request.getParameter("txtNombreBuscar");
            List<CategoriasIncidencias> categoriasEncontradas = cidao.listarCategoriasIncidentesPorCampo(cat);

            if (categoriasEncontradas != null && !categoriasEncontradas.isEmpty()) {
                request.setAttribute("categorias", categoriasEncontradas);  // Cambiado a "categorias" para que coincida con el JSP
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "Categoría no encontrada.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("verTodosCategoria")) {
            List<CategoriasIncidencias> categoriasEncontradas = cidao.listarCategoriasIncidentes();
            request.setAttribute("categorias", categoriasEncontradas);
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("buscarNombreUsuario")) {
            String parametro = request.getParameter("txtNombreBuscarUsuario");
            List<Usuario> usuariosEncontrados = udao.buscarUsuarioPorCampo(parametro);

            if (usuariosEncontrados != null && !usuariosEncontrados.isEmpty()) {
                request.setAttribute("usuarios", usuariosEncontrados);
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "Usuario no encontrado.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("verTodosUsuario")) {
            List<Usuario> todosUsuarios = udao.listarUsuarios();

            if (todosUsuarios != null && !todosUsuarios.isEmpty()) {
                request.setAttribute("usuarios", todosUsuarios);
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "No se encontraron usuarios.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("buscarNombrePerfil")) {
            String parametro = request.getParameter("txtNombreBuscarPerfil");
            List<Perfil> perfilesEncontrados = pdao.buscarPerfilPorCampo(parametro);

            if (perfilesEncontrados != null && !perfilesEncontrados.isEmpty()) {
                request.setAttribute("perfiles", perfilesEncontrados);
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "Usuario no encontrado.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("verTodosPerfil")) {
            List<Perfil> todosPerfil = pdao.listarPerfil();

            if (todosPerfil != null && !todosPerfil.isEmpty()) {
                request.setAttribute("perfiles", todosPerfil);
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "No se encontraron usuarios.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("Principal")) {
            acceso = inicio;
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorFecha")) {
            String fec_fin = request.getParameter("txtfechaFin");
            String fec_inicio = request.getParameter("txtfechaInicio");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorFecha(fec_inicio, fec_fin);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("verTodosIncidencia")) {
            List<Incidencia> todosIncidencia = idao.listarIncidencia();

            if (todosIncidencia != null && !todosIncidencia.isEmpty()) {
                request.setAttribute("perfiles", todosIncidencia);
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "No se encontraron usuarios.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorCategoria")) {
            String cat_id = request.getParameter("txtCat");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorCategoria(cat_id);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorTecnico")) {
            String tec_id = request.getParameter("txtTec");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorTecnico(tec_id);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorUsuario")) {
            String usu_id = request.getParameter("txtUsu");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorTecnico(usu_id);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorEstado")) {
            String est_id = request.getParameter("txtEstado");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorEstado(est_id);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorTitulo")) {
            String titulo = request.getParameter("txtTitulo");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorTitulo(titulo);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = adminWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = adminWeb;
            }
        } else if (action.equalsIgnoreCase("CerrarSesion")) {
            HttpSession session = request.getSession(false); // Obtener la sesión si existe
            if (session != null) {
                session.invalidate(); // Invalidar la sesión
            }
            acceso = inicio; // Redirigir a la página de inicio de sesión
        } else if (action.equalsIgnoreCase("verPerfil")) {
            HttpSession session = request.getSession(false);
            if (session != null) {
                int usuarioId = (int) session.getAttribute("id_usuario_sesion");
                Usuario usuario = udao.listUsuarioId(usuarioId); // Método para obtener el usuario por ID
                request.setAttribute("usuario", usuario);
            }
        } else if (action.equalsIgnoreCase("actualizarPerfilSesion")) {
            try {
                int id = Integer.parseInt(request.getParameter("usu_id"));
                String nom = request.getParameter("usu_nombre");
                String tel = request.getParameter("usu_telefono");
                String dir = request.getParameter("usu_direccion");
                String cor = request.getParameter("usu_correo");
                String ced = request.getParameter("usu_dni");
                String pass = request.getParameter("usu_contrasenia");
                byte[] bytesOfMessage = pass.getBytes("UTF-8");

                // Paso 2: Obtener una instancia de MessageDigest para el algoritmo MD5
                MessageDigest md = MessageDigest.getInstance("MD5");

                // Paso 3: Calcular el hash MD5 de los bytes de la cadena
                byte[] theMD5digest = md.digest(bytesOfMessage);

                // Paso 4: Convertir el resultado a una representación legible (opcional)
                StringBuilder hexString = new StringBuilder();
                for (byte b : theMD5digest) {
                    hexString.append(String.format("%02X", b));
                }
                u.setUsu_dni(ced);
                u.setUsu_id(id);
                u.setUsu_nombre(nom);
                u.setUsu_telefono(tel);
                u.setUsu_direccion(dir);
                u.setUsu_correo(cor);
                u.setUsu_contrasenia(hexString.toString());
                udao.editUsuarioSesion(u);
                acceso = adminWeb;

            } catch (Exception ex) {
                System.out.println("error " + ex);
            }

        } else if (action.equalsIgnoreCase("cambiarContrasenia")) {
            try {
                String cor = request.getParameter("txtCorreo");
                String dni = request.getParameter("txtCedula");
                String pass = request.getParameter("txtPassword");
                byte[] bytesOfMessage = pass.getBytes("UTF-8");

                // Paso 2: Obtener una instancia de MessageDigest para el algoritmo MD5
                MessageDigest md = MessageDigest.getInstance("MD5");

                // Paso 3: Calcular el hash MD5 de los bytes de la cadena
                byte[] theMD5digest = md.digest(bytesOfMessage);

                // Paso 4: Convertir el resultado a una representación legible (opcional)
                StringBuilder hexString = new StringBuilder();
                for (byte b : theMD5digest) {
                    hexString.append(String.format("%02X", b));
                }
                u.setUsu_contrasenia(hexString.toString());
                u.setUsu_correo(cor);
                u.setUsu_dni(dni);
                boolean mensaje = udao.cambiarContrasenia(u);

                if (mensaje == false) {
                    acceso = inicio;
                    request.setAttribute("mensajeError", "No se cambio su Contraseña debido a que el correo no corresponde a la cedula.");
                } else {
                    request.setAttribute("mensajeExito", "Se cambio la contraseña con exito c:");
                    acceso = inicio;
                }
            } catch (Exception e) {
            }

        } else if (action.equalsIgnoreCase("verTodosIncidenciaTecnico")) {
            List<Incidencia> todosIncidencia = idao.listarPorTecnico(idUsu);

            if (todosIncidencia != null && !todosIncidencia.isEmpty()) {
                request.setAttribute("perfiles", todosIncidencia);
                acceso = tecnicoWeb;
            } else {
                request.setAttribute("mensajeError", "No se encontraron usuarios.");
                acceso = tecnicoWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorCategoriaTecnico")) {
            String cat_id = request.getParameter("txtCat");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorCategoriaTecnico(cat_id, idUsu);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = tecnicoWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = tecnicoWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorUsuarioTecnico")) {
            String usu_id = request.getParameter("txtUsu");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorUsuarioTecnico(usu_id, idUsu);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = tecnicoWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = tecnicoWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorTituloTecnico")) {
            String titulo = request.getParameter("txtTitulo");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorTitulov(titulo, idUsu);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = tecnicoWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = tecnicoWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorFechaTecnico")) {
            String fec_fin = request.getParameter("txtfechaFin");
            String fec_inicio = request.getParameter("txtfechaInicio");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorFechaTecnico(fec_inicio, fec_fin, idUsu);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = tecnicoWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = tecnicoWeb;
            }
        } else if (action.equalsIgnoreCase("mandarSolucionTecnico")) {
            int id = Integer.parseInt(request.getParameter("id"));
            int tec = Integer.parseInt(request.getParameter("tecnico"));
            String fec = request.getParameter("fecha");
            String solucion = request.getParameter("txtSolucion");
            i.setInc_id(id);
            i.setInc_tec(tec);
            i.setInc_fecha_resolucion(fec);
            i.setInc_solucion(solucion);
            idao.agregarSolucion(i);
            acceso = tecnicoWeb;
        } else if (action.equalsIgnoreCase("verTodosIncidenciaTecnicoResuelta")) {

            List<Incidencia> todosIncidencia = idao.listarPorTenicoResueltas(idUsu);

            if (todosIncidencia != null && !todosIncidencia.isEmpty()) {
                request.setAttribute("perfiles", todosIncidencia);
                acceso = tecnicoWeb;
            } else {
                request.setAttribute("mensajeError", "No se encontraron usuarios.");
                acceso = tecnicoWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorCategoriaTecnicoResuelta")) {
            String cat_id = request.getParameter("txtCatt");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorCategoriaTecnicoResuelta(cat_id, idUsu);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = tecnicoWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = tecnicoWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorUsuarioTecnicoResueltaa")) {
            String usu_id = request.getParameter("txtUsuu");
            List<Incidencia> incidenciasEncontradass = idao.buscarIncidenciaPorUsuarioTecnicoResuelta(usu_id, idUsu);

            if (incidenciasEncontradass != null && !incidenciasEncontradass.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradass);
                acceso = tecnicoWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = tecnicoWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorTituloTecnicoResuelta")) {
            String titulo = request.getParameter("txtTituloo");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorTitulovResuelta(titulo, idUsu);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = tecnicoWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = tecnicoWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorFechaTecnicoResuelta")) {
            String fec_fin = request.getParameter("txtfechaFinn");
            String fec_inicio = request.getParameter("txtfechaInicioo");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorFechaTecnicoResuelta(fec_inicio, fec_fin, idUsu);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = tecnicoWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = tecnicoWeb;
            }
        } else if (action.equalsIgnoreCase("asignarTecnico")) {
            int id = Integer.parseInt(request.getParameter("id"));
            int tec = Integer.parseInt(request.getParameter("txtTec"));
            i.setInc_id(id);
            i.setInc_tec(tec);
            idao.asignarTecnico(i);
            acceso = aprobadorWeb;
        } else if (action.equalsIgnoreCase("agregarIncidenciaClienteWeb")) {
            String tit = request.getParameter("txtTituloo");
            int usu = Integer.parseInt(request.getParameter("txtUsu_id"));
            int cat = Integer.parseInt(request.getParameter("txtCatt"));
            int tip = Integer.parseInt(request.getParameter("txtTipp"));
            String des = request.getParameter("txtDescripcionn");
            String fecha = request.getParameter("txtFechaa");
            int equ = Integer.parseInt(request.getParameter("txtEquii"));
            i.setEqu_id(equ);
            i.setInc_usu(usu);
            i.setInc_titulo(tit);
            i.setCat_id(cat);
            i.setEst_inc_id(2);
            i.setTip_id(tip);
            i.setInc_descripcion(des);
            i.setInc_fecha_crecaion(fecha);
            idao.addIncidencia(i);
            acceso = clienteWeb;
        } else if (action.equalsIgnoreCase("editarIncidenciasClienteWeb")) {
            int id = Integer.parseInt(request.getParameter("idInc"));
            String tit = request.getParameter("editarTitulo");
            String des = request.getParameter("editarDescripcion");
            int equ = Integer.parseInt(request.getParameter("txtEquii"));
            int tip = Integer.parseInt(request.getParameter("txtTipp"));
            int cat = Integer.parseInt(request.getParameter("txtCatt"));
            i.setEqu_id(equ);
            i.setInc_id(id);
            i.setInc_titulo(tit);
            i.setCat_id(cat);
            i.setEst_inc_id(2);
            i.setTip_id(tip);
            i.setInc_descripcion(des);
            idao.EditarIncidenciaCliente(i);
            acceso = clienteWeb;
        } else if (action.equalsIgnoreCase("actualizarPerfilSesionCliente")) {
            try {
                int id = Integer.parseInt(request.getParameter("usu_id"));
                String nom = request.getParameter("usu_nombre");
                String tel = request.getParameter("usu_telefono");
                String dir = request.getParameter("usu_direccion");
                String cor = request.getParameter("usu_correo");
                String ced = request.getParameter("usu_dni");
                String pass = request.getParameter("usu_contrasenia");
                byte[] bytesOfMessage = pass.getBytes("UTF-8");

                // Paso 2: Obtener una instancia de MessageDigest para el algoritmo MD5
                MessageDigest md = MessageDigest.getInstance("MD5");

                // Paso 3: Calcular el hash MD5 de los bytes de la cadena
                byte[] theMD5digest = md.digest(bytesOfMessage);

                // Paso 4: Convertir el resultado a una representación legible (opcional)
                StringBuilder hexString = new StringBuilder();
                for (byte b : theMD5digest) {
                    hexString.append(String.format("%02X", b));
                }
                u.setUsu_dni(ced);
                u.setUsu_id(id);
                u.setUsu_nombre(nom);
                u.setUsu_telefono(tel);
                u.setUsu_direccion(dir);
                u.setUsu_correo(cor);
                u.setUsu_contrasenia(hexString.toString());
                udao.editUsuarioSesion(u);
                acceso = clienteWeb;

            } catch (Exception ex) {
                System.out.println("error " + ex);
            }

        } else if (action.equalsIgnoreCase("actualizarPerfilSesionTecnico")) {
            try {
                int id = Integer.parseInt(request.getParameter("usu_id"));
                String nom = request.getParameter("usu_nombre");
                String tel = request.getParameter("usu_telefono");
                String dir = request.getParameter("usu_direccion");
                String cor = request.getParameter("usu_correo");
                String ced = request.getParameter("usu_dni");
                String pass = request.getParameter("usu_contrasenia");
                byte[] bytesOfMessage = pass.getBytes("UTF-8");

                // Paso 2: Obtener una instancia de MessageDigest para el algoritmo MD5
                MessageDigest md = MessageDigest.getInstance("MD5");

                // Paso 3: Calcular el hash MD5 de los bytes de la cadena
                byte[] theMD5digest = md.digest(bytesOfMessage);

                // Paso 4: Convertir el resultado a una representación legible (opcional)
                StringBuilder hexString = new StringBuilder();
                for (byte b : theMD5digest) {
                    hexString.append(String.format("%02X", b));
                }
                u.setUsu_dni(ced);
                u.setUsu_id(id);
                u.setUsu_nombre(nom);
                u.setUsu_telefono(tel);
                u.setUsu_direccion(dir);
                u.setUsu_correo(cor);
                u.setUsu_contrasenia(hexString.toString());
                udao.editUsuarioSesion(u);
                acceso = tecnicoWeb;

            } catch (Exception ex) {
                System.out.println("error " + ex);
            }

        } else if (action.equalsIgnoreCase("actualizarPerfilSesionAprobador")) {
            try {
                int id = Integer.parseInt(request.getParameter("usu_id"));
                String nom = request.getParameter("usu_nombre");
                String tel = request.getParameter("usu_telefono");
                String dir = request.getParameter("usu_direccion");
                String cor = request.getParameter("usu_correo");
                String ced = request.getParameter("usu_dni");
                String pass = request.getParameter("usu_contrasenia");
                byte[] bytesOfMessage = pass.getBytes("UTF-8");

                // Paso 2: Obtener una instancia de MessageDigest para el algoritmo MD5
                MessageDigest md = MessageDigest.getInstance("MD5");

                // Paso 3: Calcular el hash MD5 de los bytes de la cadena
                byte[] theMD5digest = md.digest(bytesOfMessage);

                // Paso 4: Convertir el resultado a una representación legible (opcional)
                StringBuilder hexString = new StringBuilder();
                for (byte b : theMD5digest) {
                    hexString.append(String.format("%02X", b));
                }
                u.setUsu_dni(ced);
                u.setUsu_id(id);
                u.setUsu_nombre(nom);
                u.setUsu_telefono(tel);
                u.setUsu_direccion(dir);
                u.setUsu_correo(cor);
                u.setUsu_contrasenia(hexString.toString());
                udao.editUsuarioSesion(u);
                acceso = aprobadorWeb;

            } catch (Exception ex) {
                System.out.println("error " + ex);
            }

        } else if (action.equalsIgnoreCase("buscarIncidenciaPorFechaClienteWeb")) {
            String fec_fin = request.getParameter("txtfechaFin");
            String fec_inicio = request.getParameter("txtfechaInicio");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorFechaCliente(fec_inicio, fec_fin, idUsu);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = clienteWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = clienteWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorEstadoClienteWeb")) {
            String inc_est = request.getParameter("txtEstado");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorEstadoCliente(inc_est, idUsu);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = clienteWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = clienteWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorCategoriaClienteWeb")) {
            String inc_cat = request.getParameter("txtCat");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorCategoriaCliente(inc_cat, idUsu);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = clienteWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = clienteWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorTituloClienteWeb")) {
            String inc_ti = request.getParameter("txtTitulo");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorTituloCliente(inc_ti, idUsu);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = clienteWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = clienteWeb;
            }
        } else if (action.equalsIgnoreCase("verTodosIncidenciaClienteWeb")) {

            List<Incidencia> todosIncidencia = idao.IncidenciaCliente(idUsu);

            if (todosIncidencia != null && !todosIncidencia.isEmpty()) {
                request.setAttribute("perfiles", todosIncidencia);
                acceso = clienteWeb;
            } else {
                request.setAttribute("mensajeError", "No se encontraron usuarios.");
                acceso = clienteWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorTodasClienteWeb")) {
            String inc_ti = request.getParameter("txtIncidenciasGeneral");
            List<Incidencia> todosIncidencia = idao.buscarTodasLasIncidencias(inc_ti);

            if (todosIncidencia != null && !todosIncidencia.isEmpty()) {
                request.setAttribute("perfiles", todosIncidencia);
                acceso = clienteWeb;
            } else {
                request.setAttribute("mensajeError", "No se encontraron usuarios.");
                acceso = clienteWeb;
            }
        } else if (action.equalsIgnoreCase("CalificarIncidencia")) {
            int cal = Integer.parseInt(request.getParameter("rating"));
            int id = Integer.parseInt(request.getParameter("id"));
            idao.CalificarIncidencia(cal, id);
            acceso = clienteWeb;
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorFechaAsignador")) {
            String fec_fin = request.getParameter("txtfechaFin");
            String fec_inicio = request.getParameter("txtfechaInicio");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorFechaAsignador(fec_inicio, fec_fin);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = aprobadorWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = aprobadorWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorCategoriaAsignador")) {
            String inc_cat = request.getParameter("txtCat");
            List<Incidencia> incidenciasEncontradas = idao.buscarIncidenciaPorCategoriaAsignador(inc_cat);

            if (incidenciasEncontradas != null && !incidenciasEncontradas.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradas);
                acceso = aprobadorWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = aprobadorWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorUsuarioAsignador")) {
            String usu_id = request.getParameter("txtUsu");
            List<Incidencia> incidenciasEncontradass = idao.buscarIncidenciaPorUsuarioAsignador(usu_id);

            if (incidenciasEncontradass != null && !incidenciasEncontradass.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradass);
                acceso = aprobadorWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = aprobadorWeb;
            }
        } else if (action.equalsIgnoreCase("buscarIncidenciaPorTituloAsignador")) {
            String tit = request.getParameter("txtTitulo");
            List<Incidencia> incidenciasEncontradass = idao.buscarIncidenciaPorTituloAsignador(tit);

            if (incidenciasEncontradass != null && !incidenciasEncontradass.isEmpty()) {
                request.setAttribute("incidencias", incidenciasEncontradass);
                acceso = aprobadorWeb;
            } else {
                request.setAttribute("mensajeError", "Incidencias no encontradas.");
                acceso = aprobadorWeb;
            }
        } else if (action.equalsIgnoreCase("verTodosIncidenciaAsignador")) {
            List<Incidencia> todosIncidencia = idao.IncidenciaParaAsignar();

            if (todosIncidencia != null && !todosIncidencia.isEmpty()) {
                request.setAttribute("perfiles", todosIncidencia);
                acceso = aprobadorWeb;
            } else {
                request.setAttribute("mensajeError", "No se encontraron usuarios.");
                acceso = aprobadorWeb;
            }
        } else if (action.equalsIgnoreCase("iniciarMantenimiento")) {
            estadoMantenimiento = 1;
            request.getSession().setAttribute("estadoMantenimiento", estadoMantenimiento);
            mandao.activarMantenimiento();
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("terminarMantenimiento")) {
            estadoMantenimiento = 2;
            request.getSession().setAttribute("estadoMantenimiento", estadoMantenimiento);
            mandao.desactivarMantenimiento();
            acceso = adminWeb;
        } else if (action.equalsIgnoreCase("reestablecerIntentos")) {
            String cor = request.getParameter("txtCorreo");
            String ced = request.getParameter("txtCedula");
            u.setUsu_correo(cor);
            u.setUsu_dni(ced);
            udao.reestablecerIntentos(u);
            acceso = inicio;
        } else if (action.equalsIgnoreCase("generarPDFTodasIncidenciasCliente")) {
            int id = Integer.parseInt(request.getParameter("id"));
            response.setContentType("application/pdf");

            String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                    + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                    + "FROM incidencias i "
                    + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                    + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                    + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                    + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                    + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                    + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                    + "WHERE i.usu_id=" + id + " AND i.est_inc_id = 3";

            Document doc = new Document();
            try {
                PdfWriter.getInstance(doc, response.getOutputStream());
                doc.addTitle("Reporte de Incidencias - Maki Solutions");
                doc.open();

                // Agregar imagen (logo)
                String logo = getServletContext().getRealPath("/img/maki.png");
                Image imagen = Image.getInstance(logo);
                imagen.scaleToFit(300, 50);
                imagen.setAlignment(Image.ALIGN_LEFT);
                doc.add(imagen);

                // Agregar título y subtítulo
                Paragraph par1 = new Paragraph("Reporte de Incidencias de Maki Solutions", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD));
                par1.setAlignment(Element.ALIGN_CENTER);
                doc.add(par1);

                doc.add(Chunk.NEWLINE);

                // Agregar información del reporte
                Paragraph par2 = new Paragraph("Fecha del reporte: " + fechaActualStr, new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par2);

                Paragraph par3 = new Paragraph("Reporte Generado por: " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido"), new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par3);

                doc.add(Chunk.NEWLINE);

                // Agregar descripción
                Paragraph par4 = new Paragraph("Este reporte se generó a través de la página Web Maki Solutions y presenta todas las incidencias generadas por " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido") + ". Para poder brindar una constancia de las incidencias suscitadas por su parte y de todas las respuestas que hemos brindado para la solución a su problema.", new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.NORMAL));
                par4.setAlignment(Element.ALIGN_JUSTIFIED);
                doc.add(par4);

                doc.add(Chunk.NEWLINE);

                try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/maki", "root", "");
                        PreparedStatement stmt = conn.prepareStatement(sql)) {

                    ResultSet rs = stmt.executeQuery(sql);

                    // Crear tabla
                    PdfPTable table = new PdfPTable(9); // Número de columnas
                    table.setWidthPercentage(100); // Ancho de la tabla al 100% del ancho disponible

                    // Definir anchos de las columnas
                    float[] columnWidths = {1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f};
                    table.setWidths(columnWidths);

                    // Agregar encabezados de la tabla
                    Font fontHeader = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
                    String[] headers = {"Fecha Creación", "Título", "Descripción", "Técnico", "Equipo", "Tipo", "Categoría", "Fecha Resolución", "Solución"};
                    for (String header : headers) {
                        PdfPCell cell = new PdfPCell(new Phrase(header, fontHeader));
                        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        table.addCell(cell);
                    }

                    // Agregar filas a la tabla
                    Font fontContenido = new Font(Font.FontFamily.TIMES_ROMAN, 9);
                    if (!rs.isBeforeFirst()) {
                        Paragraph par5 = new Paragraph("No existen Incidencias culminadas para mostrar.", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLDITALIC));
                        doc.add(par5);
                    } else {
                        while (rs.next()) {
                            table.addCell(new Phrase(rs.getString("inc_fecha_creacion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_titulo"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_descripcion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("tecnico_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("equ_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("tip_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("cat_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("INC_FECHA_RESOLUCION"), fontContenido));
                            table.addCell(new Phrase(rs.getString("INC_SOLUCION"), fontContenido));
                        }
                        doc.add(table);
                    }

                } catch (SQLException e) {
                    throw new ServletException("Error de base de datos", e);
                }
            } catch (DocumentException e) {
                throw new IOException("Error al generar el PDF", e);
            } finally {
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }
        } else if (action.equalsIgnoreCase("generarPDFTodasIncidenciasClienteEnviadas")) {
            int id = Integer.parseInt(request.getParameter("id"));
            response.setContentType("application/pdf");

            String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                    + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                    + "FROM incidencias i "
                    + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                    + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                    + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                    + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                    + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                    + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                    + "WHERE i.usu_id=" + id + " AND i.est_inc_id = 1";

            Document doc = new Document();
            try {
                PdfWriter.getInstance(doc, response.getOutputStream());
                doc.addTitle("Reporte de Incidencias - Maki Solutions");
                doc.open();

                // Agregar imagen (logo)
                String logo = getServletContext().getRealPath("/img/maki.png");
                Image imagen = Image.getInstance(logo);
                imagen.scaleToFit(300, 50);
                imagen.setAlignment(Image.ALIGN_LEFT);
                doc.add(imagen);

                // Agregar título y subtítulo
                Paragraph par1 = new Paragraph("Reporte de Incidencias de Maki Solutions", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD));
                par1.setAlignment(Element.ALIGN_CENTER);
                doc.add(par1);

                doc.add(Chunk.NEWLINE);

                // Agregar información del reporte
                Paragraph par2 = new Paragraph("Fecha del reporte: " + fechaActualStr, new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par2);

                Paragraph par3 = new Paragraph("Reporte Generado por: " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido"), new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par3);

                doc.add(Chunk.NEWLINE);

                // Agregar descripción
                Paragraph par4 = new Paragraph("Este reporte se generó a través de la página Web Maki Solutions y presenta todas las incidencias generadas por " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido") + ". Para poder brindar una constancia de las incidencias que estan asignadads a un tecnico pero aun no tienen una solucion brindada por el técnico respondable.", new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.NORMAL));
                par4.setAlignment(Element.ALIGN_JUSTIFIED);
                doc.add(par4);

                doc.add(Chunk.NEWLINE);

                try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/maki", "root", "");
                        PreparedStatement stmt = conn.prepareStatement(sql)) {

                    ResultSet rs = stmt.executeQuery(sql);

                    // Crear tabla
                    PdfPTable table = new PdfPTable(7); // Número de columnas
                    table.setWidthPercentage(100); // Ancho de la tabla al 100% del ancho disponible

                    // Definir anchos de las columnas
                    float[] columnWidths = {1f, 1f, 1.5f, 1f, 1f, 1f, 1f};
                    table.setWidths(columnWidths);

                    // Agregar encabezados de la tabla
                    Font fontHeader = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
                    String[] headers = {"Fecha Creación", "Título", "Descripción", "Técnico", "Equipo", "Tipo", "Categoría"};
                    for (String header : headers) {
                        PdfPCell cell = new PdfPCell(new Phrase(header, fontHeader));
                        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        table.addCell(cell);
                    }

                    // Agregar filas a la tabla
                    Font fontContenido = new Font(Font.FontFamily.TIMES_ROMAN, 9);
                    if (!rs.isBeforeFirst()) {
                        Paragraph par5 = new Paragraph("No existen Incidencias culminadas para mostrar.", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLDITALIC));
                        doc.add(par5);
                    } else {
                        while (rs.next()) {
                            table.addCell(new Phrase(rs.getString("inc_fecha_creacion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_titulo"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_descripcion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("tecnico_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("equ_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("tip_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("cat_nombre"), fontContenido));
                        }
                        doc.add(table);
                    }

                } catch (SQLException e) {
                    throw new ServletException("Error de base de datos", e);
                }
            } catch (DocumentException e) {
                throw new IOException("Error al generar el PDF", e);
            } finally {
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }
        } else if (action.equalsIgnoreCase("generarPDFTodasIncidenciasClienteEspera")) {
            int id = Integer.parseInt(request.getParameter("id"));
            response.setContentType("application/pdf");

            String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                    + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                    + "FROM incidencias i "
                    + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                    + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                    + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                    + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                    + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                    + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                    + "WHERE i.usu_id=" + id + " AND i.est_inc_id = 2";

            Document doc = new Document();
            try {
                PdfWriter.getInstance(doc, response.getOutputStream());
                doc.addTitle("Reporte de Incidencias - Maki Solutions");
                doc.open();

                // Agregar imagen (logo)
                String logo = getServletContext().getRealPath("/img/maki.png");
                Image imagen = Image.getInstance(logo);
                imagen.scaleToFit(300, 50);
                imagen.setAlignment(Image.ALIGN_LEFT);
                doc.add(imagen);

                // Agregar título y subtítulo
                Paragraph par1 = new Paragraph("Reporte de Incidencias de Maki Solutions", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD));
                par1.setAlignment(Element.ALIGN_CENTER);
                doc.add(par1);

                doc.add(Chunk.NEWLINE);

                // Agregar información del reporte
                Paragraph par2 = new Paragraph("Fecha del reporte: " + fechaActualStr, new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par2);

                Paragraph par3 = new Paragraph("Reporte Generado por: " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido"), new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par3);

                doc.add(Chunk.NEWLINE);

                // Agregar descripción
                Paragraph par4 = new Paragraph("Este reporte se generó a través de la página Web Maki Solutions y presenta todas las incidencias generadas por " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido") + ". Para poder brindar una constancia de las incidencias que aun no se han asignado a un técnico por lo cual estas estan es espera de una asignación.", new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.NORMAL));
                par4.setAlignment(Element.ALIGN_JUSTIFIED);
                doc.add(par4);

                doc.add(Chunk.NEWLINE);

                try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/maki", "root", "");
                        PreparedStatement stmt = conn.prepareStatement(sql)) {

                    ResultSet rs = stmt.executeQuery(sql);

                    // Crear tabla
                    PdfPTable table = new PdfPTable(6); // Número de columnas
                    table.setWidthPercentage(100); // Ancho de la tabla al 100% del ancho disponible

                    // Definir anchos de las columnas
                    float[] columnWidths = {1f, 1f, 1.5f, 1f, 1f, 1f};
                    table.setWidths(columnWidths);

                    // Agregar encabezados de la tabla
                    Font fontHeader = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
                    String[] headers = {"Fecha Creación", "Título", "Descripción", "Equipo", "Tipo", "Categoría"};
                    for (String header : headers) {
                        PdfPCell cell = new PdfPCell(new Phrase(header, fontHeader));
                        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        table.addCell(cell);
                    }

                    // Agregar filas a la tabla
                    Font fontContenido = new Font(Font.FontFamily.TIMES_ROMAN, 9);
                    if (!rs.isBeforeFirst()) {
                        Paragraph par5 = new Paragraph("No existen Incidencias culminadas para mostrar.", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLDITALIC));
                        doc.add(par5);
                    } else {
                        while (rs.next()) {
                            table.addCell(new Phrase(rs.getString("inc_fecha_creacion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_titulo"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_descripcion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("equ_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("tip_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("cat_nombre"), fontContenido));
                        }
                        doc.add(table);
                    }

                } catch (SQLException e) {
                    throw new ServletException("Error de base de datos", e);
                }
            } catch (DocumentException e) {
                throw new IOException("Error al generar el PDF", e);
            } finally {
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }
        } else if (action.equalsIgnoreCase("generarPDFIncidenciasPorConfirmarAprobador")) {

            int id = Integer.parseInt(request.getParameter("id"));
            response.setContentType("application/pdf");

            String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                    + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                    + "FROM incidencias i "
                    + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                    + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                    + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                    + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                    + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                    + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                    + "WHERE i.inc_solucion IS NULL and i.tecnico_id IS NULL and i.est_inc_id =2";

            Document doc = new Document();
            try {
                PdfWriter.getInstance(doc, response.getOutputStream());
                doc.addTitle("Reporte de Incidencias - Maki Solutions");
                doc.open();

                // Agregar imagen (logo)
                String logo = getServletContext().getRealPath("/img/maki.png");
                Image imagen = Image.getInstance(logo);
                imagen.scaleToFit(300, 50);
                imagen.setAlignment(Image.ALIGN_LEFT);
                doc.add(imagen);

                // Agregar título y subtítulo
                Paragraph par1 = new Paragraph("Reporte de Incidencias de Maki Solutions", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD));
                par1.setAlignment(Element.ALIGN_CENTER);
                doc.add(par1);

                doc.add(Chunk.NEWLINE);

                // Agregar información del reporte
                Paragraph par2 = new Paragraph("Fecha del reporte: " + fechaActualStr, new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par2);

                Paragraph par3 = new Paragraph("Reporte Generado por: " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido"), new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par3);

                doc.add(Chunk.NEWLINE);

                // Agregar descripción
                Paragraph par4 = new Paragraph("Este reporte se generó a través de la página Web Maki Solutions y presenta todas las incidencias generadas por " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido") + ". Para poder brindar una constancia de las incidencias que aun no se han asignado a un técnico por lo cual estas estan es espera de una asignación.", new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.NORMAL));
                par4.setAlignment(Element.ALIGN_JUSTIFIED);
                doc.add(par4);

                doc.add(Chunk.NEWLINE);

                try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/maki", "root", "");
                        PreparedStatement stmt = conn.prepareStatement(sql)) {

                    ResultSet rs = stmt.executeQuery(sql);

                    // Crear tabla
                    PdfPTable table = new PdfPTable(6); // Número de columnas
                    table.setWidthPercentage(100); // Ancho de la tabla al 100% del ancho disponible

                    // Definir anchos de las columnas
                    float[] columnWidths = {1f, 1f, 1.5f, 1f, 1f, 1f};
                    table.setWidths(columnWidths);

                    // Agregar encabezados de la tabla
                    Font fontHeader = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
                    String[] headers = {"Fecha Creación", "Título", "Descripción", "Equipo", "Tipo", "Categoría"};
                    for (String header : headers) {
                        PdfPCell cell = new PdfPCell(new Phrase(header, fontHeader));
                        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        table.addCell(cell);
                    }

                    // Agregar filas a la tabla
                    Font fontContenido = new Font(Font.FontFamily.TIMES_ROMAN, 9);
                    if (!rs.isBeforeFirst()) {
                        Paragraph par5 = new Paragraph("No existen Incidencias culminadas para mostrar.", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLDITALIC));
                        doc.add(par5);
                    } else {
                        while (rs.next()) {
                            table.addCell(new Phrase(rs.getString("inc_fecha_creacion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_titulo"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_descripcion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("equ_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("tip_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("cat_nombre"), fontContenido));
                        }
                        doc.add(table);
                    }

                } catch (SQLException e) {
                    throw new ServletException("Error de base de datos", e);
                }
            } catch (DocumentException e) {
                throw new IOException("Error al generar el PDF", e);
            } finally {
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }
        } else if (action.equalsIgnoreCase("generarPDFIncidenciasPorResolverTecnico")) {
            int id = Integer.parseInt(request.getParameter("id"));
            response.setContentType("application/pdf");

            String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                    + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                    + "FROM incidencias i "
                    + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                    + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                    + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                    + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                    + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                    + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                    + "WHERE i.tecnico_id =" + id + " and i.est_inc_id =1";

            Document doc = new Document();
            try {
                PdfWriter.getInstance(doc, response.getOutputStream());
                doc.addTitle("Reporte de Incidencias - Maki Solutions");
                doc.open();

                // Agregar imagen (logo)
                String logo = getServletContext().getRealPath("/img/maki.png");
                Image imagen = Image.getInstance(logo);
                imagen.scaleToFit(300, 50);
                imagen.setAlignment(Image.ALIGN_LEFT);
                doc.add(imagen);

                // Agregar título y subtítulo
                Paragraph par1 = new Paragraph("Reporte de Incidencias de Maki Solutions", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD));
                par1.setAlignment(Element.ALIGN_CENTER);
                doc.add(par1);

                doc.add(Chunk.NEWLINE);

                // Agregar información del reporte
                Paragraph par2 = new Paragraph("Fecha del reporte: " + fechaActualStr, new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par2);

                Paragraph par3 = new Paragraph("Reporte Generado por: " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido"), new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par3);

                doc.add(Chunk.NEWLINE);

                // Agregar descripción
                Paragraph par4 = new Paragraph("Este reporte se generó a través de la página Web Maki Solutions y presenta todas las incidencias generadas por " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido") + ". Para poder brindar una constancia de las incidencias que hasta la fecha no se han resuelto", new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.NORMAL));
                par4.setAlignment(Element.ALIGN_JUSTIFIED);
                doc.add(par4);

                doc.add(Chunk.NEWLINE);

                try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/maki", "root", "");
                        PreparedStatement stmt = conn.prepareStatement(sql)) {

                    ResultSet rs = stmt.executeQuery(sql);

                    // Crear tabla
                    PdfPTable table = new PdfPTable(7); // Número de columnas
                    table.setWidthPercentage(100); // Ancho de la tabla al 100% del ancho disponible

                    // Definir anchos de las columnas
                    float[] columnWidths = {1f, 1f, 1.5f, 1f, 1f, 1f, 1f};
                    table.setWidths(columnWidths);

                    // Agregar encabezados de la tabla
                    Font fontHeader = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
                    String[] headers = {"Fecha Creación", "Título", "Descripción", "Equipo", "Tipo", "Categoría", "Usuario"};
                    for (String header : headers) {
                        PdfPCell cell = new PdfPCell(new Phrase(header, fontHeader));
                        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        table.addCell(cell);
                    }

                    // Agregar filas a la tabla
                    Font fontContenido = new Font(Font.FontFamily.TIMES_ROMAN, 9);
                    if (!rs.isBeforeFirst()) {
                        Paragraph par5 = new Paragraph("No existen Incidencias culminadas para mostrar.", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLDITALIC));
                        doc.add(par5);
                    } else {
                        while (rs.next()) {
                            table.addCell(new Phrase(rs.getString("inc_fecha_creacion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_titulo"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_descripcion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("equ_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("tip_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("cat_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("usuario_nombre"), fontContenido));
                        }
                        doc.add(table);
                    }

                } catch (SQLException e) {
                    throw new ServletException("Error de base de datos", e);
                }
            } catch (DocumentException e) {
                throw new IOException("Error al generar el PDF", e);
            } finally {
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }
        } else if (action.equalsIgnoreCase("generarPDFIncidenciasResueltasPorTecnico")) {
            int id = Integer.parseInt(request.getParameter("id"));
            response.setContentType("application/pdf");

            String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                    + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                    + "FROM incidencias i "
                    + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                    + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                    + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                    + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                    + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                    + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                    + "WHERE i.tecnico_id =" + id + " and ei.est_inc_id = 3";

            Document doc = new Document();
            try {
                PdfWriter.getInstance(doc, response.getOutputStream());
                doc.addTitle("Reporte de Incidencias - Maki Solutions");
                doc.open();

                // Agregar imagen (logo)
                String logo = getServletContext().getRealPath("/img/maki.png");
                Image imagen = Image.getInstance(logo);
                imagen.scaleToFit(300, 50);
                imagen.setAlignment(Image.ALIGN_LEFT);
                doc.add(imagen);

                // Agregar título y subtítulo
                Paragraph par1 = new Paragraph("Reporte de Incidencias de Maki Solutions", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD));
                par1.setAlignment(Element.ALIGN_CENTER);
                doc.add(par1);

                doc.add(Chunk.NEWLINE);

                // Agregar información del reporte
                Paragraph par2 = new Paragraph("Fecha del reporte: " + fechaActualStr, new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par2);

                Paragraph par3 = new Paragraph("Reporte Generado por: " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido"), new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par3);

                doc.add(Chunk.NEWLINE);

                // Agregar descripción
                Paragraph par4 = new Paragraph("Este reporte se generó a través de la página Web Maki Solutions y presenta todas las incidencias generadas por " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido") + ". Para poder brindar una constancia de las incidencias resueltas por su parte.", new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.NORMAL));
                par4.setAlignment(Element.ALIGN_JUSTIFIED);
                doc.add(par4);

                doc.add(Chunk.NEWLINE);

                try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/maki", "root", "");
                        PreparedStatement stmt = conn.prepareStatement(sql)) {

                    ResultSet rs = stmt.executeQuery(sql);

                    // Crear tabla
                    PdfPTable table = new PdfPTable(9); // Número de columnas
                    table.setWidthPercentage(100); // Ancho de la tabla al 100% del ancho disponible

                    // Definir anchos de las columnas
                    float[] columnWidths = {1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f};
                    table.setWidths(columnWidths);

                    // Agregar encabezados de la tabla
                    Font fontHeader = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
                    String[] headers = {"Fecha Creación", "Título", "Descripción", "Técnico", "Equipo", "Tipo", "Categoría", "Fecha Resolución", "Solución"};
                    for (String header : headers) {
                        PdfPCell cell = new PdfPCell(new Phrase(header, fontHeader));
                        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        table.addCell(cell);
                    }

                    // Agregar filas a la tabla
                    Font fontContenido = new Font(Font.FontFamily.TIMES_ROMAN, 9);
                    if (!rs.isBeforeFirst()) {
                        Paragraph par5 = new Paragraph("No existen Incidencias culminadas para mostrar.", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLDITALIC));
                        doc.add(par5);
                    } else {
                        while (rs.next()) {
                            table.addCell(new Phrase(rs.getString("inc_fecha_creacion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_titulo"), fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_descripcion"), fontContenido));
                            table.addCell(new Phrase(rs.getString("tecnico_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("equ_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("tip_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("cat_nombre"), fontContenido));
                            table.addCell(new Phrase(rs.getString("INC_FECHA_RESOLUCION"), fontContenido));
                            table.addCell(new Phrase(rs.getString("INC_SOLUCION"), fontContenido));
                        }
                        doc.add(table);
                    }

                } catch (SQLException e) {
                    throw new ServletException("Error de base de datos", e);
                }
            } catch (DocumentException e) {
                throw new IOException("Error al generar el PDF", e);
            } finally {
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }
        } else if (action.equalsIgnoreCase("generarPDFTodasIncidenciasAdmin")) {
            int id = Integer.parseInt(request.getParameter("id"));
            response.setContentType("application/pdf");

            String sql = "SELECT i.*, e.*,ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                    + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                    + "FROM incidencias i "
                    + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                    + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                    + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                    + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                    + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                    + "INNER JOIN equipos e on i.equ_id = e.equ_id";

            Document doc = new Document();
            try {
                PdfWriter.getInstance(doc, response.getOutputStream());
                doc.addTitle("Reporte de Incidencias - Maki Solutions");
                doc.open();

                // Agregar imagen (logo)
                String logo = getServletContext().getRealPath("/img/maki.png");
                Image imagen = Image.getInstance(logo);
                imagen.scaleToFit(300, 50);
                imagen.setAlignment(Image.ALIGN_LEFT);
                doc.add(imagen);

                // Agregar título y subtítulo
                Paragraph par1 = new Paragraph("Reporte de Incidencias de Maki Solutions", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD));
                par1.setAlignment(Element.ALIGN_CENTER);
                doc.add(par1);

                doc.add(Chunk.NEWLINE);

                // Agregar información del reporte
                Paragraph par2 = new Paragraph("Fecha del reporte: " + fechaActualStr, new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par2);

                Paragraph par3 = new Paragraph("Reporte Generado por: " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido"), new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par3);

                doc.add(Chunk.NEWLINE);

                // Agregar descripción
                Paragraph par4 = new Paragraph("Este reporte se generó a través de la página Web Maki Solutions y presenta todas las incidencias generadas por " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido") + ". Para poder brindar una constancia de todas las incidencias generadas en el sistema.", new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.NORMAL));
                par4.setAlignment(Element.ALIGN_JUSTIFIED);
                doc.add(par4);

                doc.add(Chunk.NEWLINE);

                try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/maki", "root", "");
                        PreparedStatement stmt = conn.prepareStatement(sql)) {

                    ResultSet rs = stmt.executeQuery();

                    // Crear tabla
                    PdfPTable table = new PdfPTable(9); // Número de columnas
                    table.setWidthPercentage(100); // Ancho de la tabla al 100% del ancho disponible

                    // Definir anchos de las columnas
                    float[] columnWidths = {1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f};
                    table.setWidths(columnWidths);

                    // Agregar encabezados de la tabla
                    Font fontHeader = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
                    String[] headers = {"Fecha Creación", "Título", "Descripción", "Técnico", "Equipo", "Tipo", "Categoría", "Fecha Resolución", "Solución"};
                    for (String header : headers) {
                        PdfPCell cell = new PdfPCell(new Phrase(header, fontHeader));
                        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        table.addCell(cell);
                    }

                    // Agregar filas a la tabla
                    Font fontContenido = new Font(Font.FontFamily.TIMES_ROMAN, 9);
                    if (!rs.isBeforeFirst()) {
                        Paragraph par5 = new Paragraph("No existen Incidencias culminadas para mostrar.", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLDITALIC));
                        doc.add(par5);
                    } else {
                        while (rs.next()) {
                            table.addCell(new Phrase(rs.getString("inc_fecha_creacion") != null ? rs.getString("inc_fecha_creacion") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_titulo") != null ? rs.getString("inc_titulo") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_descripcion") != null ? rs.getString("inc_descripcion") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("tecnico_nombre") != null ? rs.getString("tecnico_nombre") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("equ_nombre") != null ? rs.getString("equ_nombre") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("tip_nombre") != null ? rs.getString("tip_nombre") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("cat_nombre") != null ? rs.getString("cat_nombre") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("INC_FECHA_RESOLUCION") != null ? rs.getString("INC_FECHA_RESOLUCION") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("INC_SOLUCION") != null ? rs.getString("INC_SOLUCION") : "No disponible", fontContenido));
                        }
                        doc.add(table);
                    }

                } catch (SQLException e) {
                    throw new ServletException("Error de base de datos", e);
                }
            } catch (DocumentException e) {
                throw new IOException("Error al generar el PDF", e);
            } finally {
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }
        } else if (action.equalsIgnoreCase("generarPDFTodasIncidenciasPorUsuarioAdmin")) {
            int id = Integer.parseInt(request.getParameter("id"));
            response.setContentType("application/pdf");

            String sql = "SELECT i.*, e.*,ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                    + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                    + "FROM incidencias i "
                    + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                    + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                    + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                    + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                    + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                    + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                    + "WHERE i.usu_id =" + id;

            Document doc = new Document();
            try {
                PdfWriter.getInstance(doc, response.getOutputStream());
                doc.addTitle("Reporte de Incidencias - Maki Solutions");
                doc.open();

                // Agregar imagen (logo)
                String logo = getServletContext().getRealPath("/img/maki.png");
                Image imagen = Image.getInstance(logo);
                imagen.scaleToFit(300, 50);
                imagen.setAlignment(Image.ALIGN_LEFT);
                doc.add(imagen);

                // Agregar título y subtítulo
                Paragraph par1 = new Paragraph("Reporte de Incidencias de Maki Solutions", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD));
                par1.setAlignment(Element.ALIGN_CENTER);
                doc.add(par1);

                doc.add(Chunk.NEWLINE);

                // Agregar información del reporte
                Paragraph par2 = new Paragraph("Fecha del reporte: " + fechaActualStr, new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par2);

                Paragraph par3 = new Paragraph("Reporte Generado por: " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido"), new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL));
                doc.add(par3);

                doc.add(Chunk.NEWLINE);

                // Agregar descripción
                Paragraph par4 = new Paragraph("Este reporte se generó a través de la página Web Maki Solutions y presenta todas las incidencias generadas por " + (nombreUsuario != null ? nombreUsuario : "Usuario desconocido") + ". Para poder brindar una constancia de todas las incidencias generadas por cada usuario en el sistema.", new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.NORMAL));
                par4.setAlignment(Element.ALIGN_JUSTIFIED);
                doc.add(par4);

                doc.add(Chunk.NEWLINE);

                try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/maki", "root", "");
                        PreparedStatement stmt = conn.prepareStatement(sql)) {

                    ResultSet rs = stmt.executeQuery();

                    // Crear tabla
                    PdfPTable table = new PdfPTable(9); // Número de columnas
                    table.setWidthPercentage(100); // Ancho de la tabla al 100% del ancho disponible

                    // Definir anchos de las columnas
                    float[] columnWidths = {1f, 1f, 1.5f, 1f, 1f, 1f, 1f, 1.5f, 1f};
                    table.setWidths(columnWidths);

                    // Agregar encabezados de la tabla
                    Font fontHeader = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
                    String[] headers = {"Fecha Creación", "Título", "Descripción", "Técnico", "Equipo", "Tipo", "Categoría", "Fecha Resolución", "Solución"};
                    for (String header : headers) {
                        PdfPCell cell = new PdfPCell(new Phrase(header, fontHeader));
                        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        table.addCell(cell);
                    }

                    // Agregar filas a la tabla
                    Font fontContenido = new Font(Font.FontFamily.TIMES_ROMAN, 9);
                    if (!rs.isBeforeFirst()) {
                        Paragraph par5 = new Paragraph("No existen Incidencias culminadas para mostrar.", new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLDITALIC));
                        doc.add(par5);
                    } else {
                        while (rs.next()) {
                            table.addCell(new Phrase(rs.getString("inc_fecha_creacion") != null ? rs.getString("inc_fecha_creacion") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_titulo") != null ? rs.getString("inc_titulo") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("inc_descripcion") != null ? rs.getString("inc_descripcion") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("tecnico_nombre") != null ? rs.getString("tecnico_nombre") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("equ_nombre") != null ? rs.getString("equ_nombre") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("tip_nombre") != null ? rs.getString("tip_nombre") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("cat_nombre") != null ? rs.getString("cat_nombre") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("INC_FECHA_RESOLUCION") != null ? rs.getString("INC_FECHA_RESOLUCION") : "No disponible", fontContenido));
                            table.addCell(new Phrase(rs.getString("INC_SOLUCION") != null ? rs.getString("INC_SOLUCION") : "No disponible", fontContenido));
                        }
                        doc.add(table);
                    }

                } catch (SQLException e) {
                    throw new ServletException("Error de base de datos", e);
                }
            } catch (DocumentException e) {
                throw new IOException("Error al generar el PDF", e);
            } finally {
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }
        }

        RequestDispatcher vista = request.getRequestDispatcher(acceso);
        vista.forward(request, response);

    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
