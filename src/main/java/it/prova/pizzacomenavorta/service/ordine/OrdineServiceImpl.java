package it.prova.pizzacomenavorta.service.ordine;

import it.prova.pizzacomenavorta.model.Ordine;
import it.prova.pizzacomenavorta.repository.ordine.OrdineRepository;
import it.prova.pizzacomenavorta.repository.pizza.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdineServiceImpl implements OrdineService {

    @Autowired
    private OrdineRepository ordineRepository;

    @Override
    public List<Ordine> listAllElements() {
      return (List<Ordine>) ordineRepository.findAll();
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
