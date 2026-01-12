/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDAO;

import Config.Conexion;
import Interfaz.CategoriasIncidentesCRUD;
import Modelo.CategoriasIncidencias;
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
public class CategoriasIncidenciasDAO implements CategoriasIncidentesCRUD{
    
    CategoriasIncidencias ci = new CategoriasIncidencias();

    @Override
    public List listarCategoriasIncidentes() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<CategoriasIncidencias> list = new ArrayList<>();
        String sql = "select * from categorias_incidencias";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                CategoriasIncidencias c = new CategoriasIncidencias();
                c.setCat_id(rs.getInt("cat_id"));
                c.setCat_nombre(rs.getString("cat_nombre"));
                list.add(c);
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
    public CategoriasIncidencias listCategoriasIncidentesId(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "select * from categorias_incidencias where cat_id=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                ci.setCat_id(rs.getInt("cat_id"));
                ci.setCat_nombre(rs.getString("cat_nombre"));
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
        return ci;
    }

    @Override
    public boolean addCategoriasIncidentes(CategoriasIncidencias ci) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "INSERT INTO `categorias_incidencias`(`CAT_NOMBRE`) VALUES ('"+ci.getCat_nombre()+"')";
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
    public boolean editCategoriasIncidentes(CategoriasIncidencias ci) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `categorias_incidencias` SET `CAT_NOMBRE`='"+ci.getCat_nombre()+"' WHERE CAT_ID="+ci.getCat_id();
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
    public boolean delCategoriasIncidentes(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "DELETE FROM `categorias_incidencias` WHERE `CAT_ID`=" + id;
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
    public List listarCategoriasIncidentesPorCampo(String campo) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String parametro = campo;
        ArrayList<CategoriasIncidencias> listaC = new ArrayList<>();
        String sql = "SELECT * FROM categorias_incidencias ci WHERE ci.cat_nombre = '"+parametro+"'";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                CategoriasIncidencias c = new CategoriasIncidencias();
                c.setCat_id(rs.getInt("cat_id"));
                c.setCat_nombre(rs.getString("cat_nombre"));
                listaC.add(c);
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
        return listaC;
    }
    
}
