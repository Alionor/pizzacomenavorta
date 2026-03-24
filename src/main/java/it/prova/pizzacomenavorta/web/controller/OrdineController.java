package it.prova.pizzacomenavorta.web.controller;

import it.prova.pizzacomenavorta.dto.*;
import it.prova.pizzacomenavorta.model.Cliente;
import it.prova.pizzacomenavorta.model.Ordine;
import it.prova.pizzacomenavorta.model.Pizza;
import it.prova.pizzacomenavorta.service.cliente.ClienteService;
import it.prova.pizzacomenavorta.service.ordine.OrdineService;
import it.prova.pizzacomenavorta.service.pizza.PizzaService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.text.DateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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
        List<Ordine> ordini = ordineService.listAllElementsEagerCliente();
        model.addAttribute("ordine_list_attribute",
                OrdineDTO.createOrdineDTOListFromModelList(ordini));
        return "ordine/list";
    }

    @GetMapping("/insert")
    public String createOrdine(Model model) {
        List<Pizza> pizze = pizzaService.listAllElements();
        List<ClienteConCountDTO> clienti = ordineService.contaOrdiniCliente();
        model.addAttribute("pizza_list_attr", PizzaDTO.createPizzaDTOListFromModelList(pizze));
        model.addAttribute("cliente_list_attr", clienti);
        model.addAttribute("insert_ordine_attr", new OrdineDTO());
        return "ordine/insert";
    }

    @PostMapping("/save")
    public String saveOrdine(@Valid @ModelAttribute("insert_ordine_attr") OrdineDTO ordineDTO, BindingResult result,
                             RedirectAttributes redirectAttrs, HttpServletRequest request, Model model) {
        if (result.hasErrors()) {
            populateReferenceData(model);
            return "ordine/insert";
        }
        Set<Pizza> pizzeDaSalvare = new HashSet<>();
        Ordine ordine = ordineDTO.buildOrdineModel();
        if (ordineDTO.getPizzeId() != null && ordineDTO.getPizzeId().size() != 0) {
            pizzeDaSalvare = ordineDTO.getPizzeId().stream().map(id -> pizzaService.caricaSingoloElemento(id))
                    .collect(Collectors.toSet());
        }
        ordine.setPizze(pizzeDaSalvare);
        ordineService.inserisciNuovo(ordine);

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

    @PostMapping("/delete/{idOrdine}")
    public String closeOrder(@PathVariable Long idOrdine, Model model) throws Exception {
        try {
            Ordine ordineDaChiudere = ordineService.caricaSingoloElemento(idOrdine);
            ordineService.close(!ordineDaChiudere.isClosed(), ordineDaChiudere.getId());
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            throw new RuntimeException();
        }
        return "redirect:/ordine";
    }

    @GetMapping("/edit/{idOrdine}")
    public String editOrdine(@PathVariable(required = true) Long idOrdine, Model model) {
        populateReferenceData(model);
        model.addAttribute("insert_ordine_attr",
                OrdineDTO.buildOrdineDTOFromModel(ordineService.getOrdineEager(idOrdine)));
        return "ordine/edit";
    }

    @PostMapping("/update")
    public String updateOrdine(@Valid @ModelAttribute("insert_ordine_attr") OrdineDTO ordineDTO, BindingResult result,
                                RedirectAttributes redirectAttrs, HttpServletRequest request, Model model) {
        if (result.hasErrors()) {
            populateReferenceData(model);
            return "ordine/edit";
        }
        Set<Pizza> pizzeDaSalvare = new HashSet<>();
        Ordine ordine = ordineDTO.buildOrdineModel();
        if (ordineDTO.getPizzeId() != null && ordineDTO.getPizzeId().size() != 0) {
            pizzeDaSalvare = ordineDTO.getPizzeId().stream().map(id -> pizzaService.caricaSingoloElemento(id))
                    .collect(Collectors.toSet());
        }
        ordine.setPizze(pizzeDaSalvare);
        ordineService.aggiorna(ordine);

        redirectAttrs.addFlashAttribute("successMessage", "Operazione eseguita correttamente");
        return "redirect:/ordine";
    }

    private void populateReferenceData(Model model) {
        List<Cliente> clienti = clienteService.listAllElements();
        List<Pizza> pizze = pizzaService.listAllElements();
        model.addAttribute("pizza_list_attr", PizzaDTO.createPizzaDTOListFromModelList(pizze));
        model.addAttribute("cliente_list_attr", ClienteDTO.createClienteDTOListFromModelList(clienti));
    }

    @GetMapping("/show/{idOrdine}")
    public String showPizza(@PathVariable(required = true) Long idOrdine, Model model) {
        model.addAttribute("show_ordine_attr",
               OrdineDTO.buildOrdineDTOFromModel(ordineService.getOrdineEager(idOrdine)));
        return "ordine/show";
    }

    @GetMapping("/statistiche")
    public String showStatistiche(@RequestParam(value = "dataInizio", required = false) LocalDate dataInizio,
                                  @RequestParam(value = "dataFine", required = false) LocalDate dataFine,
                                  Model model) {
        LocalDateTime dateTimeInizio = dataInizio != null ? dataInizio.atStartOfDay() : null;
        LocalDateTime dateTimeFine = dataFine != null ? dataFine.atTime(LocalTime.MAX) : null;
        model.addAttribute("show_statistiche_attr",
                ordineService.getStatistiche(dateTimeInizio, dateTimeFine));
        System.out.println( ordineService.getStatistiche(dateTimeInizio, dateTimeFine));
        return "ordine/statistiche";
    }





}
