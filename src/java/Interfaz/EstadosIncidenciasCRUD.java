/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Interfaz;

import Modelo.EstadosIncidencias;
import java.util.List;

/**
 *
 * @author User
 */
public interface EstadosIncidenciasCRUD {
    public List listarEstadosIncidencias();

    public EstadosIncidencias listEstadosIncidenciasId(int id);

    public boolean addEstadosIncidencias(EstadosIncidencias ei);

    public boolean editEstadosIncidencias(EstadosIncidencias ei);

    public boolean delEstadosIncidencias(int id);
}
