/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Interfaz;

import Modelo.TiposIncidencias;
import java.util.List;

/**
 *
 * @author User
 */
public interface TiposIncidenciasCRUD {
    public List listarTiposIncidencias();

    public TiposIncidencias listTiposIncidenciasId(int id);

    public boolean addTiposIncidencias(TiposIncidencias ti);

    public boolean editTiposIncidencias(TiposIncidencias ti);

    public boolean delTiposIncidencias(int id);
}
