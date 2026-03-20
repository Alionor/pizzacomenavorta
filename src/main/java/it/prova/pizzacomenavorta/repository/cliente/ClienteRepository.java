package it.prova.pizzacomenavorta.repository.cliente;

import it.prova.pizzacomenavorta.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.web.bind.annotation.RequestParam;

public interface ClienteRepository extends JpaRepository<Cliente, Long>, PagingAndSortingRepository<Cliente, Long>, JpaSpecificationExecutor<Cliente>, CustomClienteRepository {

    @Modifying
    @Query(value = "UPDATE Cliente c SET c.attivo = false WHERE c.id = :id")
    public void disableClient(@RequestParam("id") Long idCliente);

}
