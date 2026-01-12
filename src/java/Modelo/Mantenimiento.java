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
public class Mantenimiento {
     int estado_mantenimiento;
    int id_mantenimiento;

    public Mantenimiento() {
    }

    public Mantenimiento(int estado_mantenimiento, int id_mantenimiento) {
        this.estado_mantenimiento = estado_mantenimiento;
        this.id_mantenimiento = id_mantenimiento;
    }

    public int getEstado_mantenimiento() {
        return estado_mantenimiento;
    }

    public void setEstado_mantenimiento(int estado_mantenimiento) {
        this.estado_mantenimiento = estado_mantenimiento;
    }

    public int getId_mantenimiento() {
        return id_mantenimiento;
    }

    public void setId_mantenimiento(int id_mantenimiento) {
        this.id_mantenimiento = id_mantenimiento;
    }
}
