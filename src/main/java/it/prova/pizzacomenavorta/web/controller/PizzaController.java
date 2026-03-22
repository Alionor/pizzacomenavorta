package it.prova.pizzacomenavorta.web.controller;

import it.prova.pizzacomenavorta.dto.PizzaDTO;
import it.prova.pizzacomenavorta.model.Pizza;
import it.prova.pizzacomenavorta.service.pizza.PizzaService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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

    @GetMapping("/insert")
    public String createPizza(Model model) {
        model.addAttribute("insert_pizza_attr", new PizzaDTO());
        return "pizza/insert";
    }

    @PostMapping("/save")
    public String savePizza(@Valid @ModelAttribute("insert_pizza_attr") PizzaDTO pizzaDTO, BindingResult result, RedirectAttributes redirectAttrs, HttpServletRequest request) {
        if (result.hasErrors()) {
            return "pizza/insert";
        }
        pizzaService.inserisciNuovo(pizzaDTO.buildPizzaModel());

        redirectAttrs.addFlashAttribute("successMessage", "Operazione eseguita correttamente");
        return "redirect:/pizza";
    }

}
