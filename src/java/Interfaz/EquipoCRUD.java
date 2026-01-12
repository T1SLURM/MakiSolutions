/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Interfaz;

import Modelo.Equipo;
import java.util.List;

/**
 *
 * @author User
 */
public interface EquipoCRUD {
    public List listarEquipo();

    public Equipo listEquipoId(int id);

    public boolean addEquipo(Equipo equi);

    public boolean editEquipo(Equipo equi);

    public boolean delEquipo(int id);
}
