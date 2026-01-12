/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Interfaz;

import Modelo.Perfil;
import java.util.List;

/**
 *
 * @author User
 */
public interface PerfilCRUD {
    public List listarPerfil();

    public Perfil listPerfilId(int id);

    public boolean addPerfil(Perfil per);

    public boolean editPerfil(Perfil per);

    public boolean delPerfil(int id);
    
    public List buscarPerfilPorCampo(String campo);
}
