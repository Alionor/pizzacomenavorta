package it.prova.pizzacomenavorta.repository.ordine;

import it.prova.pizzacomenavorta.model.Ordine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrdineRepository extends JpaRepository<Ordine, Long>, PagingAndSortingRepository<Ordine, Long>, JpaSpecificationExecutor<Ordine>, CustomOrdineRepository {

    @Query (value= "SELECT o FROM Ordine o JOIN FETCH o.cliente")
    public List<Ordine> listOrdiniEager();

    @Modifying
    @Query(value = "UPDATE Ordine o SET o.closed = :closed WHERE o.id = :id")
    public void disableOrdine(@Param("attivo")boolean isClosed, @Param("id") Long idOrdine);

}
