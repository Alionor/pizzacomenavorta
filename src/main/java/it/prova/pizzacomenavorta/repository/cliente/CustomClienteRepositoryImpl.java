package it.prova.pizzacomenavorta.repository.cliente;

import io.micrometer.common.util.StringUtils;
import it.prova.pizzacomenavorta.model.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.stream.Collectors;

public class CustomClienteRepositoryImpl implements CustomClienteRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Cliente> findByExample(Cliente example) {
        StringBuilder queryBuilder = new StringBuilder("SELECT DISTINCT c FROM Cliente c");

        if (example.getOrdini() != null && example.getOrdini().size() != 0) {
            queryBuilder.append(" JOIN c.ordini o");
        }
        queryBuilder.append(" WHERE c.id = c.id");
        if (StringUtils.isNotEmpty(example.getNome())) queryBuilder.append(" and c.nome like :nome");
        if (StringUtils.isNotEmpty(example.getCognome())) queryBuilder.append(" and c.cognome like :cognome");
        if (StringUtils.isNotEmpty(example.getIndirizzo())) queryBuilder.append(" and c.indirizzo like :indirizzo");
        if (example.getAttivo() != null) queryBuilder.append(" and c.attivo = :attivo");
        if (example.getOrdini() != null && !example.getOrdini().isEmpty()) {
            queryBuilder.append(" and o.id in :ordiniId");
        }

        TypedQuery<Cliente> query = entityManager.createQuery(queryBuilder.toString(), Cliente.class);
        if (StringUtils.isNotEmpty(example.getNome()))
            query.setParameter("nome", "%" + example.getNome() + "%");
        if (StringUtils.isNotEmpty(example.getCognome()))
            query.setParameter("cognome", "%" + example.getCognome() + "%");
        if (StringUtils.isNotEmpty(example.getIndirizzo()))
            query.setParameter("indirizzo", "%" + example.getIndirizzo() + "%");
        if (example.getAttivo() != null) query.setParameter("attivo", example.getAttivo());
        if (example.getOrdini() != null && !example.getOrdini().isEmpty()) {
            List<Long> ordiniId = example.getOrdini().stream()
                    .filter(o -> o.getId() != null)
                    .map(o -> o.getId())
                    .collect(Collectors.toList());
            if (!ordiniId.isEmpty()) {
                query.setParameter("ordiniId", ordiniId);
            }
        }

        return query.getResultList();
    }
    
}
