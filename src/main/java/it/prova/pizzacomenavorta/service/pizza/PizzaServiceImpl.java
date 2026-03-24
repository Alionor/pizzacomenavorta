package it.prova.pizzacomenavorta.service.pizza;

import it.prova.pizzacomenavorta.model.Cliente;
import it.prova.pizzacomenavorta.model.Pizza;
import it.prova.pizzacomenavorta.repository.pizza.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PizzaServiceImpl implements PizzaService {

    @Autowired
    private PizzaRepository pizzaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Pizza> listAllElements() {
        return (List<Pizza>) pizzaRepository.findAll();
    }


    @Override
    public Pizza caricaSingoloElemento(Long id) {
        return pizzaRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void aggiorna(Pizza pizzaInstance) {
        pizzaRepository.save(pizzaInstance);
    }

    @Override
    @Transactional
    public void inserisciNuovo(Pizza pizzaInstance) {
        pizzaRepository.save(pizzaInstance);
    }

    @Override
    @Transactional
    public void disattiva(boolean isAttiva, Long idPizzaToDisable) {
        pizzaRepository.disablePizza(isAttiva, idPizzaToDisable);
    }

    @Override
    @Transactional
    public List<Pizza> findByExample(Pizza example) {
        return pizzaRepository.findByExample(example);
    }
}
