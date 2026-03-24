package it.prova.pizzacomenavorta.repository.ordine;

import it.prova.pizzacomenavorta.model.Ordine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface OrdineRepository extends JpaRepository<Ordine, Long>, PagingAndSortingRepository<Ordine, Long>, JpaSpecificationExecutor<Ordine>, CustomOrdineRepository {

    @Query (value= "SELECT o FROM Ordine o JOIN FETCH o.cliente")
    public List<Ordine> listOrdiniEagerCliente();

    @Query (value= "SELECT o FROM Ordine o JOIN FETCH o.cliente JOIN FETCH o.pizze")
    public List<Ordine> listOrdiniEagerAll();

    @Query (value= "SELECT o FROM Ordine o JOIN FETCH o.cliente JOIN FETCH o.pizze WHERE o.id = :id")
    public Ordine getOrdineEager(@Param("id") Long id);

    @Modifying
    @Query(value = "UPDATE Ordine o SET o.closed = :closed WHERE o.id = :id")
    public void disableOrdine(@Param("closed")boolean isClosed, @Param("id") Long idOrdine);

    @Query (value="SELECT o FROM Ordine o JOIN FETCH o.cliente JOIN FETCH o.pizze WHERE o.dataOrdine BETWEEN :dataInizio AND :dataFine")
    public List<Ordine> getOrdersByRangeOfDates(@Param("dataInizio") LocalDateTime dataInizio, @Param("dataFine")LocalDateTime dataFine);

}
