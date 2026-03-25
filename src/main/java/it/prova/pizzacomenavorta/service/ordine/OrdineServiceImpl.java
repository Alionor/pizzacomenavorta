package it.prova.pizzacomenavorta.service.ordine;

import it.prova.pizzacomenavorta.dto.ClienteConCountDTO;
import it.prova.pizzacomenavorta.dto.ClienteSpecialDTO;
import it.prova.pizzacomenavorta.dto.StatisticheDTO;
import it.prova.pizzacomenavorta.model.Cliente;
import it.prova.pizzacomenavorta.model.Ordine;
import it.prova.pizzacomenavorta.model.Pizza;
import it.prova.pizzacomenavorta.repository.ordine.OrdineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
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

    private Float calcolaCostiTotali(LocalDateTime dataInizio, LocalDateTime dataFine) {
        List<Ordine> ordini = ordineRepository.getOrdersByRangeOfDates(dataInizio, dataFine);
        return ordini.stream()
                .flatMap(ordine -> ordine.getPizze()
                        .stream())
                .map(pizza -> pizza.getPrezzoBase())
                .reduce(0f, Float::sum);
    }

    private Float calcolaRicaviTotali(LocalDateTime dataInizio, LocalDateTime dataFine) {
        List<Ordine> ordini = ordineRepository.getOrdersByRangeOfDates(dataInizio, dataFine);
        return ordini.stream().map(ordine -> ordine.getCostoTotaleOrdine())
                .reduce(0F, Float::sum);
    }

    private Integer calcolaNumeroOrdiniTotali(LocalDateTime dataInizio, LocalDateTime dataFine) {
        List<Ordine> ordini = ordineRepository.getOrdersByRangeOfDates(dataInizio, dataFine);
        return ordini.size();
    }

    private Integer calcolaNumeroPizzeTotali(LocalDateTime dataInizio, LocalDateTime dataFine) {
        List<Ordine> ordini = ordineRepository.getOrdersByRangeOfDates(dataInizio, dataFine);
        return ordini.stream()
                .flatMap(ordine -> ordine.getPizze()
                        .stream()).toList().size();
    }

    private List<Cliente> calcolaClientiVirtuosi(LocalDateTime dataInizio, LocalDateTime dataFine) {
        List<Ordine> ordini = ordineRepository.getOrdersByRangeOfDates(dataInizio, dataFine);
        return ordini.stream().filter(ordine -> ordine.getCostoTotaleOrdine() > 100).toList()
                .stream().map(ordine -> ordine.getCliente()).toList();
    }

    @Override
    public StatisticheDTO getStatistiche(LocalDateTime dataInizio, LocalDateTime dataFine) {

        StatisticheDTO stat = new StatisticheDTO();
        stat.setRicaviTotali(calcolaRicaviTotali(dataInizio, dataFine));
        stat.setCostiTotali(calcolaCostiTotali(dataInizio, dataFine));
        stat.setNumeroOrdiniTotali(calcolaNumeroOrdiniTotali(dataInizio, dataFine));
        stat.setNumeroPizzeTotali(calcolaNumeroPizzeTotali(dataInizio, dataFine));
        stat.setClientiVirtuosi(calcolaClientiVirtuosi(dataInizio, dataFine));
        stat.setClientiSilver(caricaClientiSilver());
        stat.setClientiGold(caricaClientiGold());
        return stat;
    }

    @Override
    public List<ClienteConCountDTO> contaOrdiniCliente() {
        return ordineRepository.listClientsWithOrdersNumber();
    }

    private List<ClienteSpecialDTO> caricaClientiSilver() {
        return ordineRepository.listSilverClient();
    }

    private List<ClienteSpecialDTO> caricaClientiGold() {
        return ordineRepository.listGoldClient();
    }


}
