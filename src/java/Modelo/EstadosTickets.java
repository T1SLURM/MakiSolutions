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
public class EstadosTickets {
    int est_tic_id;
    String est_tic_tipo;

    public EstadosTickets() {
    }

    public EstadosTickets(String est_tic_tipo) {
        this.est_tic_tipo = est_tic_tipo;
    }

    public int getEst_tic_id() {
        return est_tic_id;
    }

    public void setEst_tic_id(int est_tic_id) {
        this.est_tic_id = est_tic_id;
    }

    public String getEst_tic_tipo() {
        return est_tic_tipo;
    }

    public void setEst_tic_tipo(String est_tic_tipo) {
        this.est_tic_tipo = est_tic_tipo;
    }
    
    
}
