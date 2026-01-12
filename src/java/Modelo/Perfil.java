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
public class Perfil {
    int per_id;
    String per_tipo;

    public Perfil() {
    }

    public Perfil(String per_tipo) {
        this.per_tipo = per_tipo;
    }

    public int getPer_id() {
        return per_id;
    }

    public void setPer_id(int per_id) {
        this.per_id = per_id;
    }

    public String getPer_tipo() {
        return per_tipo;
    }

    public void setPer_tipo(String per_tipo) {
        this.per_tipo = per_tipo;
    }
    
    
}
