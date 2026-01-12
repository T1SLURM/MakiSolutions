/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDAO;

import Config.Conexion;
import Interfaz.IncidenciaCRUD;
import Modelo.Incidencia;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class IncidenciaDAO implements IncidenciaCRUD {

    Incidencia inc = new Incidencia();


    @Override
    public List<Incidencia> listarIncidencia() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Incidencia> list = new ArrayList<>();
        String sql = "SELECT i.*, e.*,ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                list.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return list;
    }

    @Override
    public Incidencia listIncidenciaId(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "select * from incidencias where inc_id=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                inc.setCat_id(rs.getInt("cat_id"));
                inc.setEst_inc_id(rs.getInt("est_inc_id"));
                inc.setTip_id(rs.getInt("tip_id"));
                inc.setInc_id(rs.getInt("inc_id"));
                inc.setInc_descripcion(rs.getString("inc_descripcion"));
                inc.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                inc.setInc_cat_nombre("cat_nombre");
                inc.setInc_est_nombre("est_inc_tipo");
                inc.setNombre_equipo(rs.getString("equ_nombre"));
                inc.setEqu_id(rs.getInt("equ_id"));
                inc.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
            }
        } catch (Exception e) {
            System.out.println("error" + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return inc;
    }

    @Override
    public boolean addIncidencia(Incidencia inc) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "INSERT INTO incidencias (INC_TITULO, INC_SOLUCION, TECNICO_ID, CAT_ID, TIP_ID, EST_INC_ID, INC_ID, USU_ID, INC_DESCRIPCION, INC_FECHA_CREACION, EQU_ID) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);

            // Establecer los valores de los parámetros de la consulta
            ps.setString(1, inc.getInc_titulo()); // INC_TITULO
            ps.setString(2, null); // INC_SOLUCION
            ps.setObject(3, null); // TECNICO_ID, puede ser null
            ps.setObject(4, inc.getCat_id(), Types.INTEGER); // CAT_ID, puede ser null
            ps.setObject(5, inc.getTip_id(), Types.INTEGER); // TIP_ID, puede ser null
            ps.setObject(6, inc.getEst_inc_id(), Types.INTEGER); // EST_INC_ID, puede ser null
            ps.setObject(7, inc.getInc_id(), Types.INTEGER); // INC_ID, puede ser null (si lo manejas como auto-incremental, podrías no necesitarlo)
            ps.setObject(8, inc.getInc_usu(), Types.INTEGER); // USU_ID, puede ser null
            ps.setString(9, inc.getInc_descripcion()); // INC_DESCRIPCION
            ps.setString(10, inc.getInc_fecha_crecaion()); // INC_FECHA_CREACION
            ps.setObject(11, inc.getEqu_id());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return false;
    }

    @Override
    public boolean editIncidencia(Incidencia inc) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `incidencias` SET `CAT_ID`='" + inc.getCat_id() + "',`TIP_ID`='" + inc.getTip_id() + "',`EST_INC_ID`='" + inc.getEst_inc_id() + "',`EQU_ID`='" + inc.getEqu_id()+ "' WHERE inc_id=" + inc.getInc_id();
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return false;
    }

    @Override
    public boolean delIncidencia(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "DELETE FROM `incidencias` WHERE `inc_id`=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return false;
    }

    @Override
    public boolean confirmarIncidencia(Incidencia inc) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `incidencias` SET `EST_INC_ID`= 1, `TECNICO_ID`='"+inc.getInc_tec()+"' WHERE `inc_id`= " + inc.getInc_id();
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return false;
    }

    @Override
    public List buscarIncidenciaPorFecha(String fechaInicio, String fechaFin) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Incidencia> listF = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.inc_fecha_creacion BETWEEN '"+fechaInicio+"' AND '"+fechaFin+"'";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listF.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listF;
    }

    @Override
    public List buscarIncidenciaPorCategoria(String campo) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listC = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE ci.cat_id ="+parametro;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listC.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listC;
    }

    @Override
    public List buscarIncidenciaPorTecnico(String campo) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listT = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.tecnico_id ="+parametro;
        
        String sql2 = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.tecnico_id IS NULL";
        try {
            con = cn.getConnection();
            if(parametro == 0){
                ps = con.prepareStatement(sql2);
            }else{
                ps = con.prepareStatement(sql);
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listT.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listT;
    }

    @Override
    public List buscarIncidenciaPorUsuario(String campo) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listU  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.usu_id ="+parametro;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listU.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listU;
    }

    @Override
    public List buscarIncidenciaPorTitulo(String campo) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String parametro = "%" + campo + "%";
        ArrayList<Incidencia> listT  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.inc_titulo like '"+parametro+"'";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listT.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listT;
    }

    @Override
    public List buscarIncidenciaPorEstado(String campo) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listE  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.EST_INC_ID = '"+parametro+"'";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listE.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listE;
    }

    @Override
    public List listarPorTecnico(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Incidencia> listT = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.tecnico_id ="+id+" and ei.est_inc_id =1";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listT.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listT;
    }

    @Override
    public List listarPorTenicoResueltas(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Incidencia> listTTR = new ArrayList<>();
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
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("INC_SOLUCION"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setInc_fecha_resolucion(rs.getString("inc_fecha_resolucion"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listTTR.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listTTR;
    }

    @Override
    public List buscarIncidenciaPorUsuarioTecnico(String campo, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listUT  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.usu_id ="+parametro+" and i.tecnico_id="+id+" and ei.est_inc_id =1";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listUT.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listUT;
    }

    @Override
    public List buscarIncidenciaPorTitulov(String campo, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String parametro = "%" + campo + "%";
        ArrayList<Incidencia> listTT  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.inc_titulo like '"+parametro+"' and i.tecnico_usuario="+id+" and ei.est_inc_id =1";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listTT.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listTT;
    }

    @Override
    public List buscarIncidenciaPorFechaTecnico(String fechaInicio, String fechaFin, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Incidencia> listFT = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.inc_fecha_creacion BETWEEN '"+fechaInicio+"' AND '"+fechaFin+"' and i.tecnico_id="+id+" and ei.est_inc_id =1";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listFT.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listFT;
    }

    @Override
    public List buscarIncidenciaPorCategoriaTecnico(String campo, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listCT = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE ci.cat_id ="+parametro+" and i.tecnico_id="+id+" and ei.est_inc_id =1";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listCT.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listCT;
    }
    
    
    
    @Override
    public List buscarIncidenciaPorUsuarioTecnicoResuelta(String campo, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listUTR  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.usu_id ="+parametro+" and i.tecnico_id="+id+" and ei.est_inc_id =3";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listUTR.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listUTR;
    }

    @Override
    public List buscarIncidenciaPorTitulovResuelta(String campo, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String parametro = "%" + campo + "%";
        ArrayList<Incidencia> listTTR  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.inc_titulo like '"+parametro+"' and i.tecnico_usuario="+id+" and ei.est_inc_id =3";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listTTR.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listTTR;
    }

    @Override
    public List buscarIncidenciaPorFechaTecnicoResuelta(String fechaInicio, String fechaFin, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Incidencia> listFTR = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.inc_fecha_creacion BETWEEN '"+fechaInicio+"' AND '"+fechaFin+"' and i.tecnico_id="+id+" and ei.est_inc_id =3";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listFTR.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listFTR;
    }

    @Override
    public List buscarIncidenciaPorCategoriaTecnicoResuelta(String campo, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listCTR = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.cat_id ="+parametro+" and i.tecnico_id="+id+" and ei.est_inc_id =3";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listCTR.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listCTR;
    }

    @Override
    public boolean agregarSolucion(Incidencia inc) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `incidencias` SET `INC_SOLUCION`='" + inc.getInc_solucion() + "',`INC_FECHA_RESOLUCION`='" + inc.getInc_fecha_resolucion()+ "',`EST_INC_ID`=3 WHERE inc_id=" + inc.getInc_id()+" and tecnico_id="+ inc.getInc_tec();
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return false;
    }

    @Override
    public List IncidenciaParaAsignar() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Incidencia> listAT = new ArrayList<>();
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
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listAT.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listAT;
    }

    @Override
    public boolean asignarTecnico(Incidencia inc) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `incidencias` SET `TECNICO_ID`='" + inc.getInc_tec() +"',`EST_INC_ID`=1 WHERE inc_id=" + inc.getInc_id();
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return false;
    }

    @Override
    public List buscarIncidenciaPorFechaAsignador(String fechaInicio, String fechaFin) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Incidencia> listABF = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.inc_fecha_creacion BETWEEN '"+fechaInicio+"' AND '"+fechaFin+"' and ei.est_inc_id =2";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listABF.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listABF;
    }

    @Override
    public List buscarIncidenciaPorCategoriaAsignador(String campo) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listABC = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.cat_id ="+parametro+" and ei.est_inc_id =2";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listABC.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listABC;

    }

    @Override
    public List buscarIncidenciaPorUsuarioAsignador(String campo) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listABU  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.usu_id ="+parametro+" and i.est_inc_id =2";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listABU.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listABU;
    }

    @Override
    public List buscarIncidenciaPorTituloAsignador(String campo) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String parametro = "%" + campo + "%";
        ArrayList<Incidencia> listABT  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.inc_titulo like '"+parametro+"' and ei.est_inc_id =2";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listABT.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listABT;
    }

    @Override
    public List IncidenciaCliente(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Incidencia> listVC = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.usu_id="+id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                i.setInc_usu(rs.getInt("usu_id"));
                listVC.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listVC;
    }

    @Override
    public boolean EditarIncidenciaCliente(Incidencia inc) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `incidencias` SET `INC_TITULO`= '"+inc.getInc_titulo()+"', `INC_DESCRIPCION`='"+inc.getInc_descripcion()+"', `TIP_ID`="+inc.getTip_id()+", `CAT_ID`="+inc.getCat_id()+", `EQU_ID`="+inc.getEqu_id()+" WHERE `INC_ID`= " + inc.getInc_id();
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return false;
    }

    @Override
    public List buscarIncidenciaPorFechaCliente(String fechaInicio, String fechaFin, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Incidencia> listFC = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.inc_fecha_creacion BETWEEN '"+fechaInicio+"' AND '"+fechaFin+"' and i.usu_id="+id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listFC.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listFC;
    }

    @Override
    public List buscarIncidenciaPorCategoriaCliente(String campo, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listCC = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.cat_id ="+parametro+" and i.usu_id="+id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listCC.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listCC;
    }

    @Override
    public List buscarIncidenciaPorEstadoCliente(String campo, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int parametro = Integer.parseInt(campo);
        ArrayList<Incidencia> listCE  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.EST_INC_ID = '"+parametro+"' AND i.usu_id="+id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listCE.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listCE;
    }

    @Override
    public List buscarIncidenciaPorTituloCliente(String campo, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String parametro = "%" + campo + "%";
        ArrayList<Incidencia> listCTI  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.inc_titulo like '"+parametro+"' and i.usu_id="+id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_calificacion(rs.getInt("INC_CALIFICACION"));
                listCTI.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listCTI;
    }

    @Override
    public List buscarTodasLasIncidencias(String campo) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String parametro = "%" + campo + "%";
        ArrayList<Incidencia> listCTR  = new ArrayList<>();
        String sql = "SELECT i.*, e.*, ei.est_inc_tipo, ci.cat_nombre, ti.tip_nombre, "
                + "u.usu_nombre AS usuario_nombre, us.usu_nombre AS tecnico_nombre "
                + "FROM incidencias i "
                + "INNER JOIN estados_incidencias ei ON i.est_inc_id = ei.est_inc_id "
                + "INNER JOIN usuarios u ON i.usu_id = u.usu_id "
                + "LEFT JOIN usuarios us ON i.tecnico_id = us.usu_id "
                + "INNER JOIN categorias_incidencias ci ON i.cat_id = ci.cat_id "
                + "INNER JOIN tipos_incidencias ti ON i.tip_id = ti.tip_id "
                + "INNER JOIN equipos e on i.equ_id = e.equ_id "
                + "WHERE i.inc_titulo like '"+parametro+"' and i.est_inc_id=3";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setCat_id(rs.getInt("cat_id"));
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setTip_id(rs.getInt("tip_id"));
                i.setInc_id(rs.getInt("inc_id"));
                i.setInc_descripcion(rs.getString("inc_descripcion"));
                i.setInc_fecha_crecaion(rs.getString("inc_fecha_creacion"));
                i.setInc_cat_nombre(rs.getString("cat_nombre"));
                i.setInc_est_nombre(rs.getString("est_inc_tipo"));
                i.setInc_tip_nombre(rs.getString("tip_nombre"));
                i.setNombre_tecnico(rs.getString("tecnico_nombre"));
                i.setInc_tec(rs.getInt("tecnico_id"));
                i.setNombre_usuario(rs.getString("usuario_nombre"));
                i.setInc_titulo(rs.getString("inc_titulo"));
                i.setInc_solucion(rs.getString("inc_solucion"));
                i.setNombre_equipo(rs.getString("equ_nombre"));
                i.setEqu_id(rs.getInt("equ_id"));
                i.setInc_usu(rs.getInt("usu_id"));
                i.setInc_calificacion(rs.getInt("inc_calificacion"));
                listCTR.add(i);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return listCTR;
    }

    @Override
    public boolean CalificarIncidencia(int cal, int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `incidencias` SET `INC_CALIFICACION`="+cal+" WHERE inc_id=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                }else if(ps != null){
                    ps.close();
                }else if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return false;
    }

    
}
