package it.prova.pizzacomenavorta.service.ordine;

import it.prova.pizzacomenavorta.model.Ordine;

import java.util.List;

public class OrdineServiceImpl implements OrdineService {
    @Override
    public List<Ordine> listAllElements() {
        return List.of();
    }

    @Override
    public Ordine caricaSingoloElemento(Long id) {
        return null;
    }

    @Override
    public void aggiorna(Ordine ordineInstance) {

    }

    @Override
    public void inserisciNuovo(Ordine ordineInstance) {

    }

    @Override
    public void close(boolean isClosed, Long idOrdineToClose) {

    }

    @Override
    public List<Ordine> findByExample(Ordine example) {
        return List.of();
    }
}
