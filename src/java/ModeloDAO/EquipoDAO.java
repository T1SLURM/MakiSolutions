/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDAO;

import Config.Conexion;
import Interfaz.EquipoCRUD;
import Modelo.Equipo;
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
public class EquipoDAO implements EquipoCRUD{
    
    Equipo equi = new Equipo();

    @Override
    public List listarEquipo() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Equipo> list = new ArrayList<>();
        String sql = "select * from equipos";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Equipo q = new Equipo();
                q.setEqu_id(rs.getInt("equ_id"));
                q.setEqu_nombre(rs.getString("equ_nombre"));
                list.add(q);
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
    public Equipo listEquipoId(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "select * from equipos where equ_id=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                equi.setEqu_id(rs.getInt("equ_id"));
                equi.setEqu_nombre(rs.getString("equ_nombre"));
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
        return equi;
    }

    @Override
    public boolean addEquipo(Equipo equi) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "INSERT INTO `equipos`(`EQU_NOMBRE`) VALUES ('"+equi.getEqu_nombre()+"')";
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
    public boolean editEquipo(Equipo equi) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `equipos` SET `EQU_NOMBRE`='"+equi.getEqu_nombre()+"' WHERE equ_id="+equi.getEqu_id();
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
    public boolean delEquipo(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "DELETE FROM `equipos` WHERE `equ_id`=" + id;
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
