/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author User
 */
public class EstadosUsuarios {
    int est_usu_id;
    String est_usu_tipo;

    public EstadosUsuarios() {
    }

    public EstadosUsuarios(String est_usu_tipo) {
        this.est_usu_tipo = est_usu_tipo;
    }

    public int getEst_usu_id() {
        return est_usu_id;
    }

    public void setEst_usu_id(int est_usu_id) {
        this.est_usu_id = est_usu_id;
    }

    public String getEst_usu_tipo() {
        return est_usu_tipo;
    }

    public void setEst_usu_tipo(String est_usu_tipo) {
        this.est_usu_tipo = est_usu_tipo;
    }
    
    
}
