/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Interfaz;

import Modelo.CategoriasIncidencias;
import java.util.List;

/**
 *
 * @author User
 */
public interface CategoriasIncidentesCRUD {
    public List listarCategoriasIncidentes();

    public CategoriasIncidencias listCategoriasIncidentesId(int id);

    public boolean addCategoriasIncidentes(CategoriasIncidencias ci);

    public boolean editCategoriasIncidentes(CategoriasIncidencias ci);

    public boolean delCategoriasIncidentes(int id);
    
    public List listarCategoriasIncidentesPorCampo(String campo);
}
