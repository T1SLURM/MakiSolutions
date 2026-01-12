/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Interfaz;

import Modelo.EstadosUsuarios;
import java.util.List;

/**
 *
 * @author User
 */
public interface EstadosUsuariosCRUD {
    public List listarEstadosUsuarios();

    public EstadosUsuarios listEstadosUsuariosId(int id);

    public boolean addEstadosUsuarios(EstadosUsuarios eu);

    public boolean editEstadosUsuarios(EstadosUsuarios eu);

    public boolean delEstadosUsuarios(int id);
}
