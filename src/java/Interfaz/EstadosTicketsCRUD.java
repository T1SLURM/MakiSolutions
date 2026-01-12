/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Interfaz;

import Modelo.EstadosTickets;
import java.util.List;

/**
 *
 * @author User
 */
public interface EstadosTicketsCRUD {
    public List listarEstadosTickets();

    public EstadosTickets listEstadosTicketsId(int id);

    public boolean addEstadosTickets(EstadosTickets et);

    public boolean editEstadosTickets(EstadosTickets et);

    public boolean delEstadosTickets(int id);
}
