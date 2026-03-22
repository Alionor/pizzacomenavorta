package it.prova.pizzacomenavorta.dto;

import it.prova.pizzacomenavorta.model.Pizza;
import jakarta.validation.constraints.NotBlank;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class PizzaDTO {

    private Long id;
   @NotBlank
    private String descrizione;
    @NotBlank
    private String ingredienti;
    private Date dataPubblicazione;
    @NotBlank
    private Integer prezzoBase;
    private Boolean attiva = true;

    public PizzaDTO() {
    }

    public PizzaDTO(Long id, String descrizione, String ingredienti, Date dataPubblicazione, Integer prezzoBase, Boolean attiva) {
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

    public Date getDataPubblicazione() {
        return dataPubblicazione;
    }

    public void setDataPubblicazione(Date dataPubblicazione) {
        this.dataPubblicazione = dataPubblicazione;
    }

    public Integer getPrezzoBase() {
        return prezzoBase;
    }

    public void setPrezzoBase(Integer prezzoBase) {
        this.prezzoBase = prezzoBase;
    }

    public Boolean getAttiva() {
        return attiva;
    }

    public void setAttiva(Boolean attiva) {
        this.attiva = attiva;
    }

    public static PizzaDTO buildPizzaDTOFromModel(Pizza pizzaModel) {
        PizzaDTO result = new PizzaDTO(pizzaModel.getId(), pizzaModel.getDescrizione(), pizzaModel.getIngredienti(),
                pizzaModel.getDataPubblicazione(), pizzaModel.getPrezzoBase(), pizzaModel.isAttiva());
/*        if (includeOrdini)
            result.setOrdini(ClienteDTO.buildClienteDTOFromModel(pizzaModel.getOrdini()));
*/        return result;
    }

    public static List<PizzaDTO> createPizzaDTOListFromModelList(List<Pizza> modelListInput) {
        return modelListInput.stream().map(pizza -> {
            return PizzaDTO.buildPizzaDTOFromModel(pizza);
        }).collect(Collectors.toList());
    }
    
}
