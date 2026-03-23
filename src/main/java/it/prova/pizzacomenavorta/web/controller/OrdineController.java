package it.prova.pizzacomenavorta.web.controller;

import it.prova.pizzacomenavorta.dto.ClienteDTO;
import it.prova.pizzacomenavorta.dto.OrdineDTO;
import it.prova.pizzacomenavorta.dto.PizzaDTO;
import it.prova.pizzacomenavorta.model.Cliente;
import it.prova.pizzacomenavorta.model.Ordine;
import it.prova.pizzacomenavorta.model.Pizza;
import it.prova.pizzacomenavorta.service.cliente.ClienteService;
import it.prova.pizzacomenavorta.service.ordine.OrdineService;
import it.prova.pizzacomenavorta.service.pizza.PizzaService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/ordine")
public class OrdineController {

    @Autowired
    private OrdineService ordineService;
    @Autowired
    private ClienteService clienteService;
    @Autowired
    private PizzaService pizzaService;


    @GetMapping
    public String listAllOrdiniEager(Model model) {
        List<Ordine> ordini = ordineService.listAllElementsEager();
        model.addAttribute("ordine_list_attribute",
                OrdineDTO.createOrdineDTOListFromModelList(ordini));
        return "ordine/list";
    }

    @GetMapping("/insert")
    public String createOrdine(Model model) {
        List<Cliente> clienti = clienteService.listAllElements();
        List<Pizza> pizze = pizzaService.listAllElements();
        model.addAttribute("pizza_list_attr", PizzaDTO.createPizzaDTOListFromModelList(pizze));
        model.addAttribute("cliente_list_attr", ClienteDTO.createClienteDTOListFromModelList(clienti));
        model.addAttribute("insert_ordine_attr", new OrdineDTO());
        return "ordine/insert";
    }

    @PostMapping("/save")
    public String saveOrdine(@Valid @ModelAttribute("insert_ordine_attr") OrdineDTO ordineDTO, BindingResult result, RedirectAttributes redirectAttrs, HttpServletRequest request) {
        if (result.hasErrors()) {
            return "ordine/insert";
        }
        ordineDTO.setClosed(Boolean.FALSE);
        ordineService.inserisciNuovo(ordineDTO.buildOrdineModel());

        redirectAttrs.addFlashAttribute("successMessage", "Operazione eseguita correttamente");
        return "redirect:/ordine";
    }

    @GetMapping("/search")
    public String searchOrdine(Model model) {
        List<Cliente> clienti = clienteService.listAllElements();
        model.addAttribute("cliente_list_attr", ClienteDTO.createClienteDTOListFromModelList(clienti));
        model.addAttribute("ordinedto_da_cercare", new OrdineDTO());
        return "ordine/search";
    }

    @PostMapping("/list")
    public String listOrdini(@ModelAttribute OrdineDTO ordineExample,
                            BindingResult result,
                            ModelMap model) {

        if (result.hasErrors()) {
            result.getAllErrors().forEach(e -> System.out.println(e));
            return "ordine/search";
        }
        List<Ordine> ordini = ordineService.findByExample(ordineExample.buildOrdineModel());
        model.addAttribute("ordine_list_attribute", OrdineDTO.createOrdineDTOListFromModelList(ordini));
        return "ordine/list";
    }




}
