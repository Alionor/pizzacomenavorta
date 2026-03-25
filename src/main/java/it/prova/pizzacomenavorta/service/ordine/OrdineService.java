package it.prova.pizzacomenavorta.service.ordine;

import it.prova.pizzacomenavorta.dto.ClienteConCountDTO;
import it.prova.pizzacomenavorta.dto.ClienteSpecialDTO;
import it.prova.pizzacomenavorta.dto.StatisticheDTO;
import it.prova.pizzacomenavorta.model.Ordine;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface OrdineService {

    public List<Ordine> listAllElements();

    public List<Ordine> listAllElementsEagerCliente();

    public List<Ordine> listAllElementsEager();

    public Ordine getOrdineEager(Long idOrdine);

    public Ordine caricaSingoloElemento(Long id);

    //public Ordine caricaSingoloElementoEager(Long id);

    public void aggiorna(Ordine ordineInstance);

    public void inserisciNuovo(Ordine ordineInstance);

    public void close(boolean isClosed, Long idOrdineToClose);

    public List<Ordine> findByExample(Ordine example);

    public StatisticheDTO getStatistiche(LocalDateTime dataInizio, LocalDateTime dataFine);

    public List<ClienteConCountDTO> contaOrdiniCliente();

}
