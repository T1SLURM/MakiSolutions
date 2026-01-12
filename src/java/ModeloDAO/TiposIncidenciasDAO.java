/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDAO;

import Config.Conexion;
import Interfaz.TiposIncidenciasCRUD;
import Modelo.TiposIncidencias;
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
public class TiposIncidenciasDAO implements TiposIncidenciasCRUD {

    TiposIncidencias ti = new TiposIncidencias();

    @Override
    public List listarTiposIncidencias() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<TiposIncidencias> list = new ArrayList<>();
        String sql = "select * from tipos_incidencias";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                TiposIncidencias t = new TiposIncidencias();
                t.setTip_id(rs.getInt("tip_id"));
                t.setTip_nombre(rs.getString("tip_nombre"));
                list.add(t);
            }
        } catch (Exception e) {
            System.out.println("error: " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                } else if (ps != null) {
                    ps.close();
                } else if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return list;
    }

    @Override
    public TiposIncidencias listTiposIncidenciasId(int id) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        Conexion cn = new Conexion();
        String sql = "select * from tipos_incidencias where tip_id=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                ti.setTip_id(rs.getInt("tip_id"));
                ti.setTip_nombre(rs.getString("tip_nombre"));
            }
        } catch (Exception e) {
            System.out.println("error" + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close(); // Cierra la conexión a la base de datos
                } else if (ps != null) {
                    ps.close();
                } else if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return ti;
    }

    @Override
    public boolean addTiposIncidencias(TiposIncidencias ti) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        Conexion cn = new Conexion();
        String sql = "INSERT INTO `tipos_incidencias`(`TIP_NOMBRE`) VALUES ('" + ti.getTip_nombre() + "')";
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
                } else if (ps != null) {
                    ps.close();
                } else if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return false;
    }

    @Override
    public boolean editTiposIncidencias(TiposIncidencias ti) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "UPDATE `tipos_incidencias` SET `TIP_NOMBRE`='" + ti.getTip_nombre() + "' WHERE TIP_ID=" + ti.getTip_id();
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
                } else if (ps != null) {
                    ps.close();
                } else if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return false;
    }

    @Override
    public boolean delTiposIncidencias(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "DELETE FROM `tipos_incidencias` WHERE `TIP_ID`=" + id;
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
                } else if (ps != null) {
                    ps.close();
                } else if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
        return false;
    }

}
