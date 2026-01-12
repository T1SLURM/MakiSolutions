/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDAO;

import Config.Conexion;
import Interfaz.EstadosUsuariosCRUD;
import Modelo.EstadosUsuarios;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class EstadosUsuariosDAO implements EstadosUsuariosCRUD{
    
    EstadosUsuarios eu = new EstadosUsuarios();

    @Override
    public List listarEstadosUsuarios() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<EstadosUsuarios> list = new ArrayList<>();
        String sql = "select * from estados_usuarios";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                EstadosUsuarios e = new EstadosUsuarios();
                e.setEst_usu_id(rs.getInt("est_usu_id"));
                e.setEst_usu_tipo(rs.getString("EST_usu_tipo"));
                list.add(e);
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
    public EstadosUsuarios listEstadosUsuariosId(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "select * from estados_usuarios where est_usu_id=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                eu.setEst_usu_id(rs.getInt("est_usu_id"));
                eu.setEst_usu_tipo(rs.getString("EST_usu_tipo"));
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
        return eu;
    }

    @Override
    public boolean addEstadosUsuarios(EstadosUsuarios eu) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "INSERT INTO `estados_usuarios`(`EST_USU_TIPO`) VALUES ('" + eu.getEst_usu_tipo() + "')";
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
    public boolean editEstadosUsuarios(EstadosUsuarios eu) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `estados_usuarios` SET `EST_USU_TIPO`='" + eu.getEst_usu_tipo() + "' WHERE est_usu_id="+eu.getEst_usu_id();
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
    public boolean delEstadosUsuarios(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "DELETE FROM `estados_usuarios` WHERE `est_usu_id`=" + id;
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
