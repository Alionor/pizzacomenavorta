package it.prova.pizzacomenavorta.service.cliente;

import it.prova.pizzacomenavorta.model.Cliente;

import java.util.List;

public interface ClienteService {

    public List<Cliente> listAllElements();

    public Cliente caricaSingoloElemento(Long id);

    //public Cliente caricaSingoloElementoEager(Long id);

    public void aggiorna(Cliente clienteInstance);

    public void inserisciNuovo(Cliente clienteInstance);

    public void disattiva(boolean isAttivo, Long idClienteToDisable);

    public List<Cliente> findByExample(Cliente example);

}
