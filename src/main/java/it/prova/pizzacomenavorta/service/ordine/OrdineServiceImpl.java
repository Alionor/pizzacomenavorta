package it.prova.pizzacomenavorta.service.ordine;

import it.prova.pizzacomenavorta.model.Ordine;
import it.prova.pizzacomenavorta.model.Pizza;
import it.prova.pizzacomenavorta.repository.ordine.OrdineRepository;
import it.prova.pizzacomenavorta.repository.pizza.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    public List<Ordine> listAllElementsEagerCliente() {
      return (List<Ordine>) ordineRepository.listOrdiniEagerCliente();
    }

    @Override
    public Ordine getOrdineEager(Long idOrdine) {
      return ordineRepository.getOrdineEager(idOrdine);
    }

    @Override
    public List<Ordine> listAllElementsEager() {
      return (List<Ordine>) ordineRepository.listOrdiniEagerAll();
    }

    @Override
    public Ordine caricaSingoloElemento(Long id) {
        return ordineRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void aggiorna(Ordine ordineInstance) {
        Float costoTotale = calcolaPrezzoTotale(ordineInstance.getPizze());
        ordineInstance.setCostoTotaleOrdine(costoTotale);
        ordineInstance.setClosed(Boolean.FALSE);
        ordineRepository.save(ordineInstance);
    }

    private Float calcolaPrezzoTotale(Set<Pizza> pizze) {
        Float prezzoTotale = pizze.stream().map(pizza -> pizza.getPrezzoBase())
                .reduce(0f, Float::sum);
        return prezzoTotale * 1.15F;
    }

    @Transactional
    @Override
    public void inserisciNuovo(Ordine ordineInstance) {
        Float costoTotale = calcolaPrezzoTotale(ordineInstance.getPizze());
        ordineInstance.setCostoTotaleOrdine(costoTotale);
        ordineInstance.setClosed(Boolean.FALSE);
        ordineRepository.save(ordineInstance);
    }

    @Transactional
    @Override
    public void close(boolean isClosed, Long idOrdineToClose) {
        ordineRepository.disableOrdine(isClosed, idOrdineToClose);
    }

    @Transactional
    @Override
    public List<Ordine> findByExample(Ordine example) {
          return ordineRepository.findByExample(example);
    }
}
