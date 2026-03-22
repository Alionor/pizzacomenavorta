package it.prova.pizzacomenavorta.repository.pizza;

import it.prova.pizzacomenavorta.model.Pizza;

import java.util.List;

public interface CustomPizzaRepository {

    public List<Pizza> findByExample(Pizza example);

}
