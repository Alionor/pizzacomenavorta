package it.prova.pizzacomenavorta.dto;

import it.prova.pizzacomenavorta.model.Cliente;
import it.prova.pizzacomenavorta.model.Pizza;
import it.prova.pizzacomenavorta.model.Ordine;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class OrdineDTO {

    private Long id;
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime dataOrdine;
    private Boolean closed;
    @NotBlank
    private String codice;
    @DecimalMin("0.0")
    private Float costoTotaleOrdine;
    private ClienteDTO cliente;
    private Set<PizzaDTO> pizze = new HashSet<>();
    private Set<Long> pizzeId = new HashSet<>();

    public OrdineDTO(Long id, LocalDateTime dataOrdine, Boolean closed, String codice, Float costoTotaleOrdine, ClienteDTO cliente) {
        this.id = id;
        this.dataOrdine = dataOrdine;
        this.closed = closed;
        this.codice = codice;
        this.costoTotaleOrdine = costoTotaleOrdine;
        this.cliente = cliente;
    }
    public OrdineDTO(Long id, LocalDateTime dataOrdine, Boolean closed, String codice, Float costoTotaleOrdine, ClienteDTO cliente, Set<PizzaDTO> pizze) {
        this.id = id;
        this.dataOrdine = dataOrdine;
        this.closed = closed;
        this.codice = codice;
        this.costoTotaleOrdine = costoTotaleOrdine;
        this.cliente = cliente;
        this.pizze = pizze;
    }

    public OrdineDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataOrdine() {
        return dataOrdine;
    }

    public void setDataOrdine(LocalDateTime dataOrdine) {
        this.dataOrdine = dataOrdine;
    }

    public Boolean getClosed() {
        return closed;
    }

    public void setClosed(Boolean closed) {
        this.closed = closed;
    }

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public Float getCostoTotaleOrdine() {
        return costoTotaleOrdine;
    }

    public void setCostoTotaleOrdine(Float costoTotaleOrdine) {
        this.costoTotaleOrdine = costoTotaleOrdine;
    }

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public Set<PizzaDTO> getPizze() {
        return pizze;
    }

    public void setPizze(Set<PizzaDTO> pizze) {
        this.pizze = pizze;
    }

    public Set<Long> getPizzeId() {
        return pizzeId;
    }

    public void setPizzeId(Set<Long> pizzeId) {
        this.pizzeId = pizzeId;
    }

    public Ordine buildOrdineModel() {
        Ordine result = new Ordine(this.id, this.dataOrdine, this.closed, this.codice, this.costoTotaleOrdine,
                this.cliente != null ? this.cliente.buildClienteModel() : null);
        if (this.pizzeId != null && !this.pizzeId.isEmpty()) {
            result.setPizze(this.pizzeId.stream().map(id -> {
                Pizza pizza = new Pizza();
                pizza.setId(id);
                return pizza;
            }).collect(Collectors.toSet()));
        }
        return result;
    }

    public static OrdineDTO buildOrdineDTOFromModel(Ordine ordineModel) {
        OrdineDTO result = new OrdineDTO(ordineModel.getId(), ordineModel.getDataOrdine(), ordineModel.isClosed(),
                ordineModel.getCodice(), ordineModel.getCostoTotaleOrdine(), ClienteDTO.buildClienteDTOFromModel(ordineModel.getCliente()));
        if (ordineModel.getPizze() != null && !ordineModel.getPizze().isEmpty()) {
            Set<PizzaDTO> pizzeDTO = ordineModel.getPizze().stream()
                    .map(pizza -> PizzaDTO.buildPizzaDTOFromModel(pizza))
                    .collect(Collectors.toSet());

            result.setPizze(pizzeDTO);

            Set<Long> pizzeId = ordineModel.getPizze().stream()
                    .map(pizza -> pizza.getId())
                    .collect(Collectors.toSet());

            result.setPizzeId(pizzeId);
        }
        return result;
    }

    public static List<OrdineDTO> createOrdineDTOListFromModelList(List<Ordine> modelListInput) {
        return modelListInput.stream().map(ordine ->  buildOrdineDTOFromModel(ordine)
        ).collect(Collectors.toList());
    }

}
