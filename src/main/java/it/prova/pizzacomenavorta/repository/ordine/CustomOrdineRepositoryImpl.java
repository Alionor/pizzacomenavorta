package it.prova.pizzacomenavorta.repository.ordine;

import io.micrometer.common.util.StringUtils;
import it.prova.pizzacomenavorta.model.Ordine;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.stream.Collectors;

public class CustomOrdineRepositoryImpl implements CustomOrdineRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Ordine> findByExample(Ordine example) {
        StringBuilder queryBuilder = new StringBuilder("SELECT DISTINCT o FROM Ordine o");
        if (example.getCliente().getId() != null) {
            queryBuilder.append(" JOIN o.cliente c");
        }
        queryBuilder.append(" WHERE o.id = o.id");
        if (StringUtils.isNotEmpty(example.getDataOrdine() != null ? example.getDataOrdine().toString() : null))
            queryBuilder.append(" and o.dataOrdine = :dataOrdine");
        if (StringUtils.isNotEmpty(example.getCodice())) queryBuilder.append(" and o.codice like :codice");
        if (example.getCostoTotaleOrdine() != null)
            queryBuilder.append(" and o.costoTotaleOrdine = :costoTotaleOrdine");
        if (example.isClosed() != null) queryBuilder.append(" and o.closed = :closed");
        if (example.getCliente().getId() != null) queryBuilder.append(" and c.id = :cid");
        if (example.getPizze() != null && !example.getPizze().isEmpty()) {
            queryBuilder.append(" JOIN o.pizza p WHERE p.id in :pizzeId");
        }

        TypedQuery<Ordine> query = entityManager.createQuery(queryBuilder.toString(), Ordine.class);
        if (StringUtils.isNotEmpty(example.getDataOrdine() != null ? example.getDataOrdine().toString() : null))
            query.setParameter("dataOrdine", example.getDataOrdine());
        if (StringUtils.isNotEmpty(example.getCodice())) query.setParameter("codice", "%" + example.getCodice() + "%");
        if (example.getCostoTotaleOrdine() != null)
            query.setParameter("costoTotaleOrdine", example.getCostoTotaleOrdine());
        if (example.isClosed() != null) query.setParameter("closed", example.isClosed());
        if (example.getCliente().getId() != null) query.setParameter("cid", example.getCliente().getId());
        if (example.getPizze() != null && !example.getPizze().isEmpty()) {
            List<Long> pizzeId = example.getPizze().stream()
                    .filter(p -> p.getId() != null)
                    .map(p -> p.getId())
                    .collect(Collectors.toList());
            if (!pizzeId.isEmpty()) {
                query.setParameter("pizzeId", pizzeId);
            }
        }
        return query.getResultList();
    }

}
