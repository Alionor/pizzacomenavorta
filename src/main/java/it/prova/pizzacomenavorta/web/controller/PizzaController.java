package it.prova.pizzacomenavorta.web.controller;

import it.prova.pizzacomenavorta.dto.PizzaDTO;
import it.prova.pizzacomenavorta.model.Pizza;
import it.prova.pizzacomenavorta.service.pizza.PizzaService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping(value="/pizza")
public class PizzaController {

    @Autowired
    private PizzaService pizzaService;

    @GetMapping
    public String listAllPizza(Model model) {
        List<Pizza> pizze = pizzaService.listAllElements();
        model.addAttribute("pizza_list_attribute",
                PizzaDTO.createPizzaDTOListFromModelList(pizze));
        return "pizza/list";
    }

    @GetMapping("/insert")
    public String createPizza(Model model) {
        PizzaDTO pizzaDto = new PizzaDTO();
        pizzaDto.setAttiva(true);
        model.addAttribute("insert_pizza_attr", pizzaDto);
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

    @PostMapping("/delete/{idPizza}")
    public String disablePizza(@PathVariable Long idPizza, Model model) throws Exception {
        try {
            Pizza pizzaDaDisattivare = pizzaService.caricaSingoloElemento(idPizza);
            pizzaService.disattiva(!pizzaDaDisattivare.isAttiva(), pizzaDaDisattivare.getId());
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            throw new RuntimeException();
        }
        return "redirect:/pizza";
    }

    @GetMapping("/search")
    public String searchPizza(Model model) {
        model.addAttribute("pizza_list_attribute",
                PizzaDTO.createPizzaDTOListFromModelList(pizzaService.listAllElements()));
        return "pizza/search";
    }

    @PostMapping("/list")
    public String listPizze(@ModelAttribute PizzaDTO pizzaExample,
                            BindingResult result,
                            ModelMap model) {

        if (result.hasErrors()) {
            result.getAllErrors().forEach(e -> System.out.println(e));
            return "pizza/search";
        }
        List<Pizza> pizze = pizzaService.findByExample(pizzaExample.buildPizzaModel());
        model.addAttribute("pizza_list_attribute", PizzaDTO.createPizzaDTOListFromModelList(pizze));
        return "pizza/list";
    }

    @GetMapping("/edit/{idPizza}")
    public String editPizza(@PathVariable(required = true) Long idPizza, Model model) {
        model.addAttribute("insert_pizza_attr",
                PizzaDTO.buildPizzaDTOFromModel(pizzaService.caricaSingoloElemento(idPizza)));
        return "pizza/edit";
    }

    @PostMapping("/update")
    public String updatePizza(@Valid @ModelAttribute("insert_pizza_attr") PizzaDTO pizzaDTO, BindingResult result,
                                RedirectAttributes redirectAttrs, HttpServletRequest request) {

        if (result.hasErrors()) {
            return "pizza/edit";
        }
        pizzaService.aggiorna(pizzaDTO.buildPizzaModel());

        redirectAttrs.addFlashAttribute("successMessage", "Operazione eseguita correttamente");
        return "redirect:/pizza";
    }

    @GetMapping("/show/{idPizza}")
    public String showPizza(@PathVariable(required = true) Long idPizza, Model model) {
        model.addAttribute("show_pizza_attr",
                PizzaDTO.buildPizzaDTOFromModel(pizzaService.caricaSingoloElemento(idPizza)));
        return "pizza/show";
    }

}
