/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDAO;

import Config.Conexion;
import Interfaz.UsuarioCRUD;
import Modelo.Usuario;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Use
 */
public class UsuarioDAO implements UsuarioCRUD {

    Usuario usu = new Usuario();

    @Override
    public List listarUsuarios() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Usuario> list = new ArrayList<>();
        String sql = "SELECT * FROM usuarios u "
                + "INNER JOIN estados_usuarios eu ON u.est_usu_id = eu.est_usu_id "
                + "INNER JOIN perfiles p ON u.per_id = p.per_id order by usu_id asc";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setEst_usu_id(rs.getInt("EST_USU_ID"));
                u.setPer_id(rs.getInt("PER_ID"));
                u.setUsu_id(rs.getInt("USU_ID"));
                u.setUsu_nombre(rs.getString("USU_NOMBRE"));
                u.setUsu_correo(rs.getString("usu_correo"));
                u.setUsu_direccion(rs.getString("usu_direccion"));
                u.setUsu_telefono(rs.getString("usu_telefono"));
                u.setUsu_contrasenia(rs.getString("usu_contrasenia"));
                u.setUsu_estado_nombre(rs.getString("est_usu_tipo"));
                u.setUsu_perfil_nombre(rs.getString("per_tipo"));
                u.setUsu_dni(rs.getString("usu_dni"));
                list.add(u);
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
    public Usuario listUsuarioId(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String sql = "select * from usuarios where usu_id=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                usu.setEst_usu_id(rs.getInt("EST_USU_ID"));
                usu.setPer_id(rs.getInt("PER_ID"));
                usu.setUsu_id(rs.getInt("USU_ID"));
                usu.setUsu_nombre(rs.getString("USU_NOMBRE"));
                usu.setUsu_correo(rs.getString("usu_correo"));
                usu.setUsu_direccion(rs.getString("usu_direccion"));
                usu.setUsu_telefono(rs.getString("usu_telefono"));
                usu.setUsu_contrasenia(rs.getString("usu_contrasenia"));
                usu.setUsu_dni(rs.getString("usu_dni"));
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
        return usu;
    }

    @Override
    public boolean addUsuario(Usuario usu) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        Connection con = null;
        String sql = "INSERT INTO `usuarios`(`EST_USU_ID`, `PER_ID`, `USU_CORREO`, `USU_DIRECCION`, `USU_TELEFONO`, `USU_NOMBRE`, `usu_contrasenia`,`usu_dni`,`usu_intento`) VALUES ('" + usu.getEst_usu_id() + "','" + usu.getPer_id() + "','" + usu.getUsu_correo() + "','" + usu.getUsu_direccion() + "','" + usu.getUsu_telefono() + "','" + usu.getUsu_nombre() + "','" + usu.getUsu_contrasenia() + "','" + usu.getUsu_dni() + "', 3 )";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (ps != null) {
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
    public boolean editUsuario(Usuario usu) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        Connection con = null;
        String sql = "UPDATE `usuarios` SET `EST_USU_ID`='" + usu.getEst_usu_id() + "',`PER_ID`='" + usu.getPer_id() + "',`USU_CORREO`='" + usu.getUsu_correo() + "',`USU_DIRECCION`='" + usu.getUsu_direccion() + "',`USU_TELEFONO`='" + usu.getUsu_telefono() + "',`USU_NOMBRE`='" + usu.getUsu_nombre() + "',`USU_DNI`='" + usu.getUsu_dni() + "' WHERE usu_id=" + usu.getUsu_id();
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (ps != null) {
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
    public boolean delUsuario(int id) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        Connection con = null;
        String sql = "UPDATE `usuarios` SET `EST_USU_ID`=? WHERE `USU_ID`=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, 2);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("error" + e);
        } finally {
            try {
                if (ps != null) {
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
    public int validate(Usuario usu) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int inicio = 0;
        int perfil = 0;
        String sql = "SELECT * FROM `usuarios` WHERE `USU_ID`=" + usu.getUsu_id();
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                inicio++;
                usu.setEst_usu_id(rs.getInt("EST_USU_ID"));
                usu.setUsu_id(rs.getInt("USU_ID"));
                usu.setPer_id(rs.getInt("PER_ID"));
                usu.setUsu_correo(rs.getString("USU_CORREO"));
                usu.setUsu_direccion(rs.getString("USU_DIRECCION"));
                usu.setUsu_telefono(rs.getString("USU_TELEFONO"));
                usu.setUsu_nombre(rs.getString("USU_NOMBRE"));
                usu.setUsu_contrasenia(rs.getString("usu_contrasenia"));
            }
            if (inicio == 0) {
                perfil = 0;
            } else if (usu.getPer_id() == 1 && usu.getEst_usu_id() == 1 && inicio != 0) {
                perfil = 1;
            } else if (usu.getPer_id() == 2 && usu.getEst_usu_id() == 1 && inicio != 0) {
                perfil = 2;
            } else if (usu.getPer_id() == 3 && usu.getEst_usu_id() == 1 && inicio != 0) {
                perfil = 3;
            } else if (usu.getPer_id() == 4 && usu.getEst_usu_id() == 1 && inicio != 0) {
                perfil = 4;
            } else {
                perfil = 100;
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
        return perfil;
    }

    @Override
    public int idUsuario(Usuario usu) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        int id = 0;
        String sql = "select USU_ID from usuarios where USU_CORREO=? and usu_contrasenia=? and est_usu_id=1";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, usu.getUsu_correo());

            // Paso 1: Convertir la cadena en bytes usando UTF-8
            byte[] bytesOfMessage = usu.getUsu_contrasenia().getBytes("UTF-8");

            // Paso 2: Obtener una instancia de MessageDigest para el algoritmo MD5
            MessageDigest md = MessageDigest.getInstance("MD5");

            // Paso 3: Calcular el hash MD5 de los bytes de la cadena
            byte[] theMD5digest = md.digest(bytesOfMessage);

            // Paso 4: Convertir el resultado a una representación legible (opcional)
            StringBuilder hexString = new StringBuilder();
            for (byte b : theMD5digest) {
                hexString.append(String.format("%02X", b));
            }
            ps.setString(2, hexString.toString());
            rs = ps.executeQuery();
            while (rs.next()) {
                id = rs.getInt("USU_ID");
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
        return id;
    }

@Override
        public List buscarUsuarioPorCampo(String campo) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String parametro = campo;
        ArrayList<Usuario> listU = new ArrayList<>();
        String sql = "SELECT * FROM usuarios u "
                + "INNER JOIN estados_usuarios eu ON u.est_usu_id = eu.est_usu_id "
                + "INNER JOIN perfiles p ON u.per_id = p.per_id "
                + "WHERE u.usu_dni = '" + parametro + "' "
                + "order by usu_id asc";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setEst_usu_id(rs.getInt("EST_USU_ID"));
                u.setUsu_estado_nombre(rs.getString("est_usu_tipo"));
                u.setPer_id(rs.getInt("PER_ID"));
                u.setUsu_perfil_nombre(rs.getString("per_tipo"));
                u.setUsu_id(rs.getInt("USU_ID"));
                u.setUsu_nombre(rs.getString("USU_NOMBRE"));
                u.setUsu_correo(rs.getString("usu_correo"));
                u.setUsu_direccion(rs.getString("usu_direccion"));
                u.setUsu_telefono(rs.getString("usu_telefono"));
                u.setUsu_contrasenia(rs.getString("usu_contrasenia"));
                u.setUsu_dni(rs.getString("usu_dni"));
                listU.add(u);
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
        return listU;
    }

    @Override
        public List buscarPorTecnico() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Usuario> list = new ArrayList<>();
        String sql = "SELECT * FROM usuarios u "
                + "INNER JOIN estados_usuarios eu ON u.est_usu_id = eu.est_usu_id "
                + "INNER JOIN perfiles p ON u.per_id = p.per_id "
                + "where u.per_id=3 "
                + "order by usu_id asc";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setEst_usu_id(rs.getInt("EST_USU_ID"));
                u.setPer_id(rs.getInt("PER_ID"));
                u.setUsu_id(rs.getInt("USU_ID"));
                u.setUsu_nombre(rs.getString("USU_NOMBRE"));
                u.setUsu_correo(rs.getString("usu_correo"));
                u.setUsu_direccion(rs.getString("usu_direccion"));
                u.setUsu_telefono(rs.getString("usu_telefono"));
                u.setUsu_contrasenia(rs.getString("usu_contrasenia"));
                u.setUsu_estado_nombre(rs.getString("est_usu_tipo"));
                u.setUsu_perfil_nombre(rs.getString("per_tipo"));
                list.add(u);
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
        public List buscarPorUsuario() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        ArrayList<Usuario> list = new ArrayList<>();
        String sql = "SELECT * FROM usuarios u "
                + "INNER JOIN estados_usuarios eu ON u.est_usu_id = eu.est_usu_id "
                + "INNER JOIN perfiles p ON u.per_id = p.per_id "
                + "where u.per_id=2 ";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setEst_usu_id(rs.getInt("EST_USU_ID"));
                u.setPer_id(rs.getInt("PER_ID"));
                u.setUsu_id(rs.getInt("USU_ID"));
                u.setUsu_nombre(rs.getString("USU_NOMBRE"));
                u.setUsu_correo(rs.getString("usu_correo"));
                u.setUsu_direccion(rs.getString("usu_direccion"));
                u.setUsu_telefono(rs.getString("usu_telefono"));
                u.setUsu_contrasenia(rs.getString("usu_contrasenia"));
                u.setUsu_estado_nombre(rs.getString("est_usu_tipo"));
                u.setUsu_perfil_nombre(rs.getString("per_tipo"));
                list.add(u);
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
        public boolean editUsuarioSesion(Usuario usu) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        Connection con = null;
        String sql = "UPDATE `usuarios` SET `usu_contrasenia` ='" + usu.getUsu_contrasenia() + "',`USU_CORREO`='" + usu.getUsu_correo() + "',`USU_DIRECCION`='" + usu.getUsu_direccion() + "',`USU_TELEFONO`='" + usu.getUsu_telefono() + "',`USU_NOMBRE`='" + usu.getUsu_nombre() + "',`USU_DNI`='" + usu.getUsu_dni() + "' WHERE usu_id=" + usu.getUsu_id();
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (ps != null) {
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
        public boolean cambiarContrasenia(Usuario usu) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        Connection con = null;
        String sql = "UPDATE usuarios set usu_contrasenia = '" + usu.getUsu_contrasenia() + "' WHERE usu_correo = '" + usu.getUsu_correo() + "' AND usu_dni = '" + usu.getUsu_dni() + "'";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0; // Retorna true si se actualizó al menos una fila
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return false;
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                } else if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
    }

    @Override
        public int verificarIntento(Usuario usu) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        Integer intento = 0;

        String sql = "select usu_intento from usuarios where USU_CORREO='" + usu.getUsu_correo() + "' and est_usu_id=1";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                intento = rs.getInt("usu_intento");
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
        return intento;
    }

    @Override
        public boolean cambioIntentoUsuario(Usuario usu, int intento) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        Connection con = null;
        String sql = "UPDATE usuarios set usu_intento = " + intento + " WHERE usu_correo = '" + usu.getUsu_correo() + "'";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0; // Retorna true si se actualizó al menos una fila
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return false;
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                } else if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
    }

    @Override
        public List obtenerCorreo() {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String correo = null;
        List<String> list = new ArrayList<>();

        String sql = "select usu_correo from usuarios";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                correo = rs.getString("usu_correo");
                list.add(correo);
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
        public boolean reestablecerIntentos(Usuario usu) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        Connection con = null;
        String sql = "UPDATE usuarios set usu_intento = 3 WHERE usu_correo = '" + usu.getUsu_correo() + "' AND usu_dni = '" + usu.getUsu_dni() + "'";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0; // Retorna true si se actualizó al menos una fila
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return false;
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                } else if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }

    }

    @Override
    public String buscarContraseña(Usuario usu) {
        Conexion cn = new Conexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        String pass = null;
        String sql = "select usu_contrasenia from usuarios where USU_CORREO='" + usu.getUsu_correo() + "' and est_usu_id=1";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                pass = rs.getString("usu_contrasenia");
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
        return pass;
    }
}
