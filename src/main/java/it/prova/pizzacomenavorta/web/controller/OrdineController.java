package it.prova.pizzacomenavorta.web.controller;

import it.prova.pizzacomenavorta.dto.OrdineDTO;
import it.prova.pizzacomenavorta.model.Ordine;
import it.prova.pizzacomenavorta.service.ordine.OrdineService;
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
@RequestMapping("/ordine")
public class OrdineController {

    @Autowired
    private OrdineService ordineService;


    @GetMapping
    public String listAllOrdine(Model model) {
        List<Ordine> ordini = ordineService.listAllElements();
        model.addAttribute("ordine_list_attribute",
                OrdineDTO.createOrdineDTOListFromModelList(ordini));
        return "ordine/list";
    }

    @GetMapping("/insert")
    public String createOrdine(Model model) {
        OrdineDTO ordineDto = new OrdineDTO();
        ordineDto.setClosed(false);
        model.addAttribute("insert_ordine_attr", ordineDto);
        return "ordine/insert";
    }

    @PostMapping("/save")
    public String saveOrdine(@Valid @ModelAttribute("insert_ordine_attr") OrdineDTO ordineDTO, BindingResult result, RedirectAttributes redirectAttrs, HttpServletRequest request) {
        if (result.hasErrors()) {
            return "ordine/insert";
        }
        ordineService.inserisciNuovo(ordineDTO.buildOrdineModel());

        redirectAttrs.addFlashAttribute("successMessage", "Operazione eseguita correttamente");
        return "redirect:/ordine";
    }




}
