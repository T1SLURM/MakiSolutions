/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Interfaz;

import Modelo.Incidencia;
import java.util.List;

/**
 *
 * @author User
 */
public interface IncidenciaCRUD {
    public List listarIncidencia();

    public Incidencia listIncidenciaId(int id);

    public boolean addIncidencia(Incidencia inc);

    public boolean editIncidencia(Incidencia inc);

    public boolean delIncidencia(int id);
    
    public boolean confirmarIncidencia(Incidencia inc);
    
    public List buscarIncidenciaPorFecha(String fechaInicio, String fechaFin);
    
    public List buscarIncidenciaPorCategoria (String campo);
    
    public List buscarIncidenciaPorTecnico(String campo);
    
    public List buscarIncidenciaPorUsuario(String campo);
    
    public List buscarIncidenciaPorTitulo(String campo);
    
    public List buscarIncidenciaPorEstado(String campo);
    
    
    
    public List listarPorTecnico(int id);
    
    public List listarPorTenicoResueltas(int id);
    
    public List buscarIncidenciaPorUsuarioTecnico(String campo, int id);
    
    public List buscarIncidenciaPorTitulov(String campo, int id);
    
    public List buscarIncidenciaPorFechaTecnico(String fechaInicio, String fechaFin, int id);
    
    public List buscarIncidenciaPorCategoriaTecnico(String campo, int id);
    
    
    
    public List buscarIncidenciaPorUsuarioTecnicoResuelta(String campo, int id);
    
    public List buscarIncidenciaPorTitulovResuelta(String campo, int id);
    
    public List buscarIncidenciaPorFechaTecnicoResuelta(String fechaInicio, String fechaFin, int id);
    
    public List buscarIncidenciaPorCategoriaTecnicoResuelta(String campo, int id);
    
    
    
    public boolean agregarSolucion(Incidencia inc);
    
    
    
    public List IncidenciaParaAsignar();
    
    public boolean asignarTecnico(Incidencia inc);
    
    public List buscarIncidenciaPorFechaAsignador(String fechaInicio, String fechaFin);
    
    public List buscarIncidenciaPorCategoriaAsignador(String campo);
    
    public List buscarIncidenciaPorUsuarioAsignador(String campo);
    
    public List buscarIncidenciaPorTituloAsignador(String campo);
 
    
    
    
    
    
    
    public List IncidenciaCliente(int id);
    
    public boolean EditarIncidenciaCliente(Incidencia inc);
    
    public List buscarIncidenciaPorFechaCliente(String fechaInicio, String fechaFin, int id);
    
    public List buscarIncidenciaPorCategoriaCliente(String campo, int id);
    
    public List buscarIncidenciaPorEstadoCliente(String campo, int id);
    
    public List buscarIncidenciaPorTituloCliente(String campo, int id);
    
    public List buscarTodasLasIncidencias(String campo);
    
    
    public boolean CalificarIncidencia(int cal, int id);
}
