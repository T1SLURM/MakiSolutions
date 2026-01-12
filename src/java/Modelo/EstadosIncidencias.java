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
public class EstadosIncidencias {
    int est_inc_id;
    String est_inc_tipo;

    public EstadosIncidencias() {
    }

    public EstadosIncidencias(String est_inc_tipo) {
        this.est_inc_tipo = est_inc_tipo;
    }

    public int getEst_inc_id() {
        return est_inc_id;
    }

    public void setEst_inc_id(int est_inc_id) {
        this.est_inc_id = est_inc_id;
    }

    public String getEst_inc_tipo() {
        return est_inc_tipo;
    }

    public void setEst_inc_tipo(String est_inc_tipo) {
        this.est_inc_tipo = est_inc_tipo;
    }
    
    
}
