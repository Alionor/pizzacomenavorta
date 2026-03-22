package it.prova.pizzacomenavorta.web.controller;

import it.prova.pizzacomenavorta.dto.PizzaDTO;
import it.prova.pizzacomenavorta.model.Pizza;
import it.prova.pizzacomenavorta.service.pizza.PizzaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping(value="/pizza")
public class PizzaController {

    @Autowired
    private PizzaService pizzaService;

    @GetMapping
    public String listAllPizza(Model model) {
        List<Pizza> clienti = pizzaService.listAllElements();
        model.addAttribute("pizza_list_attribute",
                PizzaDTO.createPizzaDTOListFromModelList(clienti));
        return "pizza/list";
    }


}
