/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Interfaz;

import Modelo.Usuario;
import java.sql.Connection;
import java.util.List;

/**
 *
 * @author User
 */
public interface UsuarioCRUD {
    public List listarUsuarios();

    public Usuario listUsuarioId(int id);

    public boolean addUsuario(Usuario usu);

    public boolean editUsuario(Usuario usu);

    public boolean delUsuario(int id);
    
    public int validate(Usuario usu);
    
    public int idUsuario(Usuario usu);
    
    public List buscarUsuarioPorCampo(String campo);
    
    public List buscarPorTecnico();
    
    public List buscarPorUsuario();
    
    public boolean editUsuarioSesion(Usuario usu);
    
    public boolean cambiarContrasenia(Usuario usu);
    
    public int verificarIntento(Usuario usu);
    
    public boolean cambioIntentoUsuario(Usuario usu, int intento);
    
    public List obtenerCorreo();
    
    public boolean reestablecerIntentos(Usuario usu);
    
    public String buscarContraseña(Usuario usu);
    
}
