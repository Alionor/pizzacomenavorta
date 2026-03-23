package it.prova.pizzacomenavorta.service.ordine;

import it.prova.pizzacomenavorta.model.Ordine;
import it.prova.pizzacomenavorta.model.Pizza;
import it.prova.pizzacomenavorta.repository.ordine.OrdineRepository;
import it.prova.pizzacomenavorta.repository.pizza.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class OrdineServiceImpl implements OrdineService {

    @Autowired
    private OrdineRepository ordineRepository;

    @Override
    public List<Ordine> listAllElements() {
      return (List<Ordine>) ordineRepository.findAll();
    }

    @Override
    public List<Ordine> listAllElementsEager() {
      return (List<Ordine>) ordineRepository.listOrdiniEager();
    }

    @Override
    public Ordine caricaSingoloElemento(Long id) {
        return null;
    }

    @Override
    public void aggiorna(Ordine ordineInstance) {
        Float costoTotale = calcolaPrezzoTotale(ordineInstance.getPizze());
        ordineInstance.setCostoTotaleOrdine(costoTotale);
        ordineRepository.save(ordineInstance);
    }

    private Float calcolaPrezzoTotale(Set<Pizza> pizze) {
        return pizze.stream().map(pizza -> pizza.getPrezzoBase())
                .reduce(0f, Float::sum);
    }

    @Override
    public void inserisciNuovo(Ordine ordineInstance) {
        Float costoTotale = calcolaPrezzoTotale(ordineInstance.getPizze());
        ordineInstance.setCostoTotaleOrdine(costoTotale);
        ordineRepository.save(ordineInstance);
    }

    @Override
    public void close(boolean isClosed, Long idOrdineToClose) {

    }

    @Override
    public List<Ordine> findByExample(Ordine example) {
          return ordineRepository.findByExample(example);
    }
}
