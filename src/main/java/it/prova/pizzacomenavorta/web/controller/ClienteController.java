package it.prova.pizzacomenavorta.web.controller;

import it.prova.pizzacomenavorta.dto.ClienteDTO;
import it.prova.pizzacomenavorta.model.Cliente;
import it.prova.pizzacomenavorta.service.cliente.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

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

    /*@GetMapping("/insert")
    public String createFilm(Model model) {
        model.addAttribute("insert_film_attr", new FilmDTO());
        model.addAttribute("pageMode", "insert");
        return "film/insert";
    }

    // inietto la request perché ci potrebbe tornare utile per ispezionare i
    // parametri
    @PostMapping("/save")
    public String saveFilm(@Valid @ModelAttribute("insert_film_attr") FilmDTO filmDTO, BindingResult result,
                           RedirectAttributes redirectAttrs, HttpServletRequest request) {

        // se fosse un entity questa operazione sarebbe inutile perche provvederebbe
        // da solo fare il binding dell'intero oggetto. Essendo un dto dobbiamo pensarci
        // noi 'a mano'. Se validazione risulta ok devo caricare l'oggetto per
        // visualizzarne nome e cognome nel campo testo
        if (filmDTO.getRegista() == null || filmDTO.getRegista().getId() == null)
            result.rejectValue("regista", "film.regista.notnull");
        else
            filmDTO.setRegista(RegistaDTO
                    .buildRegistaDTOFromModel(registaService.caricaSingoloElemento(filmDTO.getRegista().getId())));

        if (result.hasErrors()) {
            return "film/insert";
        }
        filmService.inserisciNuovo(filmDTO.buildFilmModel());

        redirectAttrs.addFlashAttribute("successMessage", "Operazione eseguita correttamente");
        return "redirect:/film";
    }

    @GetMapping("/search")
    public String searchFilm(Model model) {
        model.addAttribute("registi_list_attribute",
                RegistaDTO.createRegistaDTOListFromModelList(registaService.listAllElements()));
        return "film/search";
    }

    @PostMapping("/list")
    public String listFilms(FilmDTO filmExample, ModelMap model) {
        List<Film> films = filmService.findByExample(filmExample.buildFilmModel());
        model.addAttribute("film_list_attribute", FilmDTO.createFilmDTOListFromModelList(films, false));
        return "film/list";
    }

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
