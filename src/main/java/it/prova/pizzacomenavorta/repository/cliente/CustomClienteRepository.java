package it.prova.pizzacomenavorta.repository.cliente;

import it.prova.pizzacomenavorta.model.Cliente;

import java.util.List;

public interface CustomClienteRepository {

    public List<Cliente> findByExample(Cliente example);

}
