/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDAO;

import Config.Conexion;
import Interfaz.EstadosIncidenciasCRUD;
import Modelo.EstadosIncidencias;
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
public class EstadosIncidenciasDAO implements EstadosIncidenciasCRUD{
    
    EstadosIncidencias ei = new EstadosIncidencias();

    @Override
    public List listarEstadosIncidencias() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<EstadosIncidencias> list = new ArrayList<>();
        String sql = "select * from estados_incidencias";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                EstadosIncidencias i = new EstadosIncidencias();
                i.setEst_inc_id(rs.getInt("est_inc_id"));
                i.setEst_inc_tipo(rs.getString("est_inc_tipo"));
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
    public EstadosIncidencias listEstadosIncidenciasId(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "select * from estados_incidencias where est_inc_id=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                ei.setEst_inc_id(rs.getInt("est_inc_id"));
                ei.setEst_inc_tipo(rs.getString("est_inc_tipo"));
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
        return ei;
    }

    @Override
    public boolean addEstadosIncidencias(EstadosIncidencias ei) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "INSERT INTO `estados_incidencias`(`EST_INC_TIPO`) VALUES ('"+ei.getEst_inc_tipo()+"')";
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
    public boolean editEstadosIncidencias(EstadosIncidencias ei) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `estados_incidencias` SET `EST_INC_TIPO`='"+ei.getEst_inc_tipo()+"' WHERE est_inc_id="+ei.getEst_inc_id();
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
    public boolean delEstadosIncidencias(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "DELETE FROM `estados_incidencias` WHERE `est_inc_id`=" + id;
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
