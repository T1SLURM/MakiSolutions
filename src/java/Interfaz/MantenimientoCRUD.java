/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Interfaz;

import Modelo.Mantenimiento;

/**
 *
 * @author User
 */
public interface MantenimientoCRUD {
    public int listMantenimiento();
    
    public boolean activarMantenimiento();
    
    public boolean desactivarMantenimiento();
    
}
