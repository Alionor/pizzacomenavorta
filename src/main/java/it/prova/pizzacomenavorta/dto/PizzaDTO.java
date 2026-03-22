package it.prova.pizzacomenavorta.dto;

import it.prova.pizzacomenavorta.model.Pizza;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class PizzaDTO {

    private Long id;
   @NotBlank
    private String descrizione;
    @NotBlank
    private String ingredienti;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataPubblicazione;
    @DecimalMin("0.0")
    private Float prezzoBase;
    private Boolean attiva;

    public PizzaDTO() {
    }

    public PizzaDTO(Long id, String descrizione, String ingredienti, LocalDate dataPubblicazione, Float prezzoBase, Boolean attiva) {
        this.id = id;
        this.descrizione = descrizione;
        this.ingredienti = ingredienti;
        this.dataPubblicazione = dataPubblicazione;
        this.prezzoBase = prezzoBase;
        this.attiva = attiva;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public String getIngredienti() {
        return ingredienti;
    }

    public void setIngredienti(String ingredienti) {
        this.ingredienti = ingredienti;
    }

    public LocalDate getDataPubblicazione() {
        return dataPubblicazione;
    }

    public void setDataPubblicazione(LocalDate dataPubblicazione) {
        this.dataPubblicazione = dataPubblicazione;
    }

    public Float getPrezzoBase() {
        return prezzoBase;
    }

    public void setPrezzoBase(Float prezzoBase) {
        this.prezzoBase = prezzoBase;
    }

    public Boolean getAttiva() {
        return attiva;
    }

    public void setAttiva(Boolean attiva) {
        this.attiva = attiva;
    }

    public Pizza buildPizzaModel() {
        return new Pizza(this.id, this.descrizione, this.ingredienti, this.dataPubblicazione, this.prezzoBase, this.attiva);
    }

    public static PizzaDTO buildPizzaDTOFromModel(Pizza pizzaModel) {
        PizzaDTO result = new PizzaDTO(pizzaModel.getId(), pizzaModel.getDescrizione(), pizzaModel.getIngredienti(),
                pizzaModel.getDataPubblicazione(), pizzaModel.getPrezzoBase(), pizzaModel.isAttiva());
/*        if (includeOrdini)
            result.setOrdini(PizzaDTO.buildPizzaDTOFromModel(pizzaModel.getOrdini()));
*/        return result;
    }

    public static List<PizzaDTO> createPizzaDTOListFromModelList(List<Pizza> modelListInput) {
        return modelListInput.stream().map(pizza -> {
            return PizzaDTO.buildPizzaDTOFromModel(pizza);
        }).collect(Collectors.toList());
    }
    
}
