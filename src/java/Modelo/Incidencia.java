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
public class Incidencia {
    int cat_id;
    String inc_cat_nombre;
    int tip_id;
    String inc_tip_nombre;
    int est_inc_id;
    String inc_est_nombre;
    int inc_id;
    String inc_descripcion;
    String inc_fecha_crecaion;
    int inc_tec;
    String nombre_tecnico;
    String nombre_usuario;
    String inc_titulo;
    String inc_solucion;
    int inc_usu;
    int equ_id;
    String nombre_equipo;
    String inc_fecha_resolucion;
    int inc_calificacion;

    public Incidencia() {
    }

    public Incidencia(int cat_id, int tip_id, int est_inc_id, String inc_descripcion, String inc_fecha_crecaion) {
        this.cat_id = cat_id;
        this.tip_id = tip_id;
        this.est_inc_id = est_inc_id;
        this.inc_descripcion = inc_descripcion;
        this.inc_fecha_crecaion = inc_fecha_crecaion;
    }

    public int getCat_id() {
        return cat_id;
    }

    public void setCat_id(int cat_id) {
        this.cat_id = cat_id;
    }

    public String getInc_cat_nombre() {
        return inc_cat_nombre;
    }

    public void setInc_cat_nombre(String inc_cat_nombre) {
        this.inc_cat_nombre = inc_cat_nombre;
    }

    public int getTip_id() {
        return tip_id;
    }

    public void setTip_id(int tip_id) {
        this.tip_id = tip_id;
    }

    public String getInc_tip_nombre() {
        return inc_tip_nombre;
    }

    public void setInc_tip_nombre(String inc_tip_nombre) {
        this.inc_tip_nombre = inc_tip_nombre;
    }

    public int getEst_inc_id() {
        return est_inc_id;
    }

    public void setEst_inc_id(int est_inc_id) {
        this.est_inc_id = est_inc_id;
    }

    public String getInc_est_nombre() {
        return inc_est_nombre;
    }

    public void setInc_est_nombre(String inc_est_nombre) {
        this.inc_est_nombre = inc_est_nombre;
    }

    public int getInc_id() {
        return inc_id;
    }

    public void setInc_id(int inc_id) {
        this.inc_id = inc_id;
    }

    public String getInc_descripcion() {
        return inc_descripcion;
    }

    public void setInc_descripcion(String inc_descripcion) {
        this.inc_descripcion = inc_descripcion;
    }

    public String getInc_fecha_crecaion() {
        return inc_fecha_crecaion;
    }

    public void setInc_fecha_crecaion(String inc_fecha_crecaion) {
        this.inc_fecha_crecaion = inc_fecha_crecaion;
    }

    public String getNombre_tecnico() {
        return nombre_tecnico;
    }

    public void setNombre_tecnico(String nombre_tecnico) {
        this.nombre_tecnico = nombre_tecnico;
    }

    public int getInc_tec() {
        return inc_tec;
    }

    public void setInc_tec(int inc_tec) {
        this.inc_tec = inc_tec;
    }

    public String getNombre_usuario() {
        return nombre_usuario;
    }

    public void setNombre_usuario(String nombre_usuario) {
        this.nombre_usuario = nombre_usuario;
    }

    public String getInc_titulo() {
        return inc_titulo;
    }

    public void setInc_titulo(String inc_titulo) {
        this.inc_titulo = inc_titulo;
    }

    public String getInc_solucion() {
        return inc_solucion;
    }

    public void setInc_solucion(String inc_solucion) {
        this.inc_solucion = inc_solucion;
    }

    public int getInc_usu() {
        return inc_usu;
    }

    public void setInc_usu(int inc_usu) {
        this.inc_usu = inc_usu;
    }

    public int getEqu_id() {
        return equ_id;
    }

    public void setEqu_id(int equ_id) {
        this.equ_id = equ_id;
    }

    public String getNombre_equipo() {
        return nombre_equipo;
    }

    public void setNombre_equipo(String nombre_equipo) {
        this.nombre_equipo = nombre_equipo;
    }

    public String getInc_fecha_resolucion() {
        return inc_fecha_resolucion;
    }

    public void setInc_fecha_resolucion(String inc_fecha_resolucion) {
        this.inc_fecha_resolucion = inc_fecha_resolucion;
    }

    public int getInc_calificacion() {
        return inc_calificacion;
    }

    public void setInc_calificacion(int inc_calificacion) {
        this.inc_calificacion = inc_calificacion;
    }
    
}
