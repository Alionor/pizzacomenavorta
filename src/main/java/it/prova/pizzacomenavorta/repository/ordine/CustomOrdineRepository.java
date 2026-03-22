package it.prova.pizzacomenavorta.repository.ordine;

import it.prova.pizzacomenavorta.model.Ordine;

import java.util.List;

public interface CustomOrdineRepository {

    public List<Ordine> findByExample(Ordine example);

}
