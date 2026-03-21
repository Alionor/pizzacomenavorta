package it.prova.pizzacomenavorta.web.controller;

import it.prova.pizzacomenavorta.dto.ClienteDTO;
import it.prova.pizzacomenavorta.model.Cliente;
import it.prova.pizzacomenavorta.service.cliente.ClienteService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping(value="/cliente")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;


    @GetMapping
    public ModelAndView listAllCliente() {
        ModelAndView mv = new ModelAndView();
        List<Cliente> clienti = clienteService.listAllElements();
        mv.addObject("cliente_list_attribute", ClienteDTO.createClienteDTOListFromModelList(clienti));
        mv.setViewName("cliente/list");
        return mv;
    }

    @GetMapping("/insert")
    public String createCliente(Model model) {
        model.addAttribute("insert_cliente_attr", new ClienteDTO());
        return "cliente/insert";
    }

    @PostMapping("/save")
    public String saveCliente(@Valid @ModelAttribute("insert_cliente_attr") ClienteDTO clienteDTO, BindingResult result,
                              RedirectAttributes redirectAttrs, HttpServletRequest request) {

        if (result.hasErrors()) {
            return "cliente/insert";
        }
        clienteService.inserisciNuovo(clienteDTO.buildClienteModel());

        redirectAttrs.addFlashAttribute("successMessage", "Operazione eseguita correttamente");
        return "redirect:/cliente";
    }

    @GetMapping("/search")
    public String searchCliente(Model model) {
        model.addAttribute("cliente_list_attribute",
                ClienteDTO.createClienteDTOListFromModelList(clienteService.listAllElements()));
        return "cliente/search";
    }

    @PostMapping("/list")
    public String listClienti(ClienteDTO filmExample, ModelMap model) {
        List<Cliente> clienti = clienteService.findByExample(filmExample.buildClienteModel());
        model.addAttribute("cliente_list_attribute", ClienteDTO.createClienteDTOListFromModelList(clienti));
        return "film/list";
    }
/*
    @GetMapping("/show/{idFilm}")
    public String showFilm(@PathVariable(required = true) Long idFilm, Model model) {
        model.addAttribute("show_film_attr",
                FilmDTO.buildFilmDTOFromModel(filmService.caricaSingoloElementoEager(idFilm), true));
        return "film/show";
    }

    @GetMapping("/edit/{idFilm}")
    public String editFilm(@PathVariable(required = true) Long idFilm, Model model) {
        model.addAttribute("insert_film_attr",
                FilmDTO.buildFilmDTOFromModel(filmService.caricaSingoloElemento(idFilm), true));
        model.addAttribute("pageMode", "edit");
        return "film/edit";
    }

    @PostMapping("/update")
    public String updateFilm(@Valid @ModelAttribute("insert_film_attr") FilmDTO filmDTO, BindingResult result,
                             RedirectAttributes redirectAttrs, HttpServletRequest request) {

        if (result.hasErrors()) {
            return "film/insert";
        }
        filmService.aggiorna(filmDTO.buildFilmModel());

        redirectAttrs.addFlashAttribute("successMessage", "Operazione eseguita correttamente");
        return "redirect:/film";
    }*/

}
