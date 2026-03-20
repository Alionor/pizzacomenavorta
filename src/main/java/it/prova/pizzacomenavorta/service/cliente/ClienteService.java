package it.prova.pizzacomenavorta.service.cliente;

import it.prova.pizzacomenavorta.model.Cliente;

import java.util.List;

public interface ClienteService {

    public List<Cliente> listAllElements();

    public Cliente caricaSingoloElemento(Long id);

    //public Cliente caricaSingoloElementoEager(Long id);

    public void aggiorna(Cliente filmInstance);

    public void inserisciNuovo(Cliente filmInstance);

    public void disattiva(Long idClienteToDelete);

    public List<Cliente> findByExample(Cliente example);

}
