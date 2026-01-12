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
public class Usuario {
    int est_usu_id;
    int usu_id;
    int per_id;
    String usu_correo;
    String usu_nombre;
    String usu_direccion;
    String usu_telefono;
    String usu_contrasenia;
    String usu_estado_nombre;
    String usu_perfil_nombre;
    String usu_dni;
    int usu_intento;

    public Usuario() {
    }

    public Usuario(int est_usu_id, int per_id, String usu_correo, String usu_nombre, String usu_direccion, String usu_telefono, String usu_contrasenia) {
        this.est_usu_id = est_usu_id;
        this.per_id = per_id;
        this.usu_correo = usu_correo;
        this.usu_nombre = usu_nombre;
        this.usu_direccion = usu_direccion;
        this.usu_telefono = usu_telefono;
        this.usu_contrasenia = usu_contrasenia;
    }

    public String getUsu_estado_nombre() {
        return usu_estado_nombre;
    }

    public void setUsu_estado_nombre(String usu_estado_nombre) {
        this.usu_estado_nombre = usu_estado_nombre;
    }

    public String getUsu_perfil_nombre() {
        return usu_perfil_nombre;
    }

    public void setUsu_perfil_nombre(String usu_perfil_nombre) {
        this.usu_perfil_nombre = usu_perfil_nombre;
    }

    public int getEst_usu_id() {
        return est_usu_id;
    }

    public void setEst_usu_id(int est_usu_id) {
        this.est_usu_id = est_usu_id;
    }

    public int getUsu_id() {
        return usu_id;
    }

    public void setUsu_id(int usu_id) {
        this.usu_id = usu_id;
    }

    public int getPer_id() {
        return per_id;
    }

    public void setPer_id(int per_id) {
        this.per_id = per_id;
    }

    public String getUsu_correo() {
        return usu_correo;
    }

    public void setUsu_correo(String usu_correo) {
        this.usu_correo = usu_correo;
    }

    public String getUsu_nombre() {
        return usu_nombre;
    }

    public void setUsu_nombre(String usu_nombre) {
        this.usu_nombre = usu_nombre;
    }

    public String getUsu_direccion() {
        return usu_direccion;
    }

    public void setUsu_direccion(String usu_direccion) {
        this.usu_direccion = usu_direccion;
    }

    public String getUsu_telefono() {
        return usu_telefono;
    }

    public void setUsu_telefono(String usu_telefono) {
        this.usu_telefono = usu_telefono;
    }

    public String getUsu_contrasenia() {
        return usu_contrasenia;
    }

    public void setUsu_contrasenia(String usu_contrasenia) {
        this.usu_contrasenia = usu_contrasenia;
    }

    public String getUsu_dni() {
        return usu_dni;
    }

    public void setUsu_dni(String usu_dni) {
        this.usu_dni = usu_dni;
    }

    public int getUsu_intento() {
        return usu_intento;
    }

    public void setUsu_intento(int usu_intento) {
        this.usu_intento = usu_intento;
    }
    
    
    
}
