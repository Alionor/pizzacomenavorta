package it.prova.pizzacomenavorta.repository.pizza;

import io.micrometer.common.util.StringUtils;
import it.prova.pizzacomenavorta.model.Pizza;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.stream.Collectors;

public class CustomPizzaRepositoryImpl implements CustomPizzaRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Pizza> findByExample(Pizza example) {
        StringBuilder queryBuilder = new StringBuilder("SELECT DISTINCT p FROM Pizza p");
        if (example.getOrdini() != null && example.getOrdini().size() != 0) {
            queryBuilder.append(" JOIN p.ordini o");
        }
        queryBuilder.append(" WHERE p.id = p.id");
        if (StringUtils.isNotEmpty(example.getDescrizione())) queryBuilder.append(" and p.descrizione like :descrizione");
        if (StringUtils.isNotEmpty(example.getIngredienti())) queryBuilder.append(" and p.ingredienti like :ingredienti");
        if (StringUtils.isNotEmpty(example.getDataPubblicazione() != null ? example.getDataPubblicazione().toString() : null))
            queryBuilder.append(" and f.dataPubblicazione = :dataPubblicazione");
        if (StringUtils.isNotEmpty(example.getPrezzoBase() != null ? example.getPrezzoBase().toString() : null)) queryBuilder.append(" and f.prezzoBase = :prezzoBase");
        if (example.isAttiva() != null) queryBuilder.append(" and p.attiva = :attiva");
        if (example.getOrdini() != null && !example.getOrdini().isEmpty()) {
            queryBuilder.append(" and o.id in :ordiniId");
        }
        TypedQuery<Pizza> query = entityManager.createQuery(queryBuilder.toString(), Pizza.class);
        if (StringUtils.isNotEmpty(example.getDescrizione()))
            query.setParameter("descrizione", "%" + example.getDescrizione() + "%");
        if (StringUtils.isNotEmpty(example.getIngredienti()))
            query.setParameter("ingredienti", "%" + example.getIngredienti() + "%");
        if (StringUtils.isNotEmpty(example.getDataPubblicazione() != null ? example.getDataPubblicazione().toString() : null))
            query.setParameter("dataPubblicazione", example.getDataPubblicazione());
        if (StringUtils.isNotEmpty(example.getPrezzoBase() != null ? example.getPrezzoBase().toString() : null))
            query.setParameter("prezzoBase", example.getPrezzoBase());
        if (example.isAttiva() != null) query.setParameter("attiva", example.isAttiva());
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
