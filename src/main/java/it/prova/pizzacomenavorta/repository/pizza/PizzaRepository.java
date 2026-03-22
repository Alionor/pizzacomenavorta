package it.prova.pizzacomenavorta.repository.pizza;

import it.prova.pizzacomenavorta.model.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

public interface PizzaRepository extends JpaRepository<Pizza, Long>, PagingAndSortingRepository<Pizza, Long>, JpaSpecificationExecutor<Pizza>, CustomPizzaRepository {

    @Modifying
    @Query(value = "UPDATE Pizza p SET p.attiva = :attivo WHERE p.id = :id")
    public void disablePizza(@Param("attivo")boolean isAttiva, @Param("id") Long idPizza);

}
