/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDAO;

import Config.Conexion;
import Interfaz.EstadosTicketsCRUD;
import Modelo.EstadosTickets;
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
public class EstadosTicketsDAO implements EstadosTicketsCRUD{
    
    EstadosTickets et = new EstadosTickets();

    @Override
    public List listarEstadosTickets() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<EstadosTickets> list = new ArrayList<>();
        String sql = "select * from estados_tickets";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                EstadosTickets t = new EstadosTickets();
                t.setEst_tic_id(rs.getInt("est_tic_id"));
                t.setEst_tic_tipo(rs.getString("est_tic_tipo"));
                list.add(t);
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
    public EstadosTickets listEstadosTicketsId(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "select * from estados_tickets where est_tic_id=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                et.setEst_tic_id(rs.getInt("est_tic_id"));
                et.setEst_tic_tipo(rs.getString("est_tic_tipo"));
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
        return et;
    }

    @Override
    public boolean addEstadosTickets(EstadosTickets et) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "INSERT INTO `estados_tickets`(`EST_TIC_TIPO`) VALUES ('"+et.getEst_tic_tipo()+"')";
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
    public boolean editEstadosTickets(EstadosTickets et) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `estados_tickets` SET `EST_TIC_TIPO`='"+et.getEst_tic_tipo()+"' WHERE est_tic_id="+et.getEst_tic_id();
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
    public boolean delEstadosTickets(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "DELETE FROM `estados_tickets` WHERE `est_tic_id`=" + id;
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
