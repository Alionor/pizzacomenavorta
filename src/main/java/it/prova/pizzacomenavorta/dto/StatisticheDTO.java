package it.prova.pizzacomenavorta.dto;

import it.prova.pizzacomenavorta.model.Cliente;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.Set;

public class StatisticheDTO {

    @NotNull
    private Float ricaviTotali;
    @NotNull
    private Float costiTotali;
    @NotNull
    private Integer numeroOrdiniTotali;
    @NotNull
    private Integer numeroPizzeTotali;
    @NotNull
    private List<Cliente> clientiVirtuosi;

    public Float getRicaviTotali() {
        return ricaviTotali;
    }

    public void setRicaviTotali(Float ricaviTotali) {
        this.ricaviTotali = ricaviTotali;
    }

    public Float getCostiTotali() {
        return costiTotali;
    }

    public void setCostiTotali(Float costiTotali) {
        this.costiTotali = costiTotali;
    }

    public Integer getNumeroOrdiniTotali() {
        return numeroOrdiniTotali;
    }

    public void setNumeroOrdiniTotali(Integer numeroOrdiniTotali) {
        this.numeroOrdiniTotali = numeroOrdiniTotali;
    }

    public Integer getNumeroPizzeTotali() {
        return numeroPizzeTotali;
    }

    public void setNumeroPizzeTotali(Integer numeroPizzeTotali) {
        this.numeroPizzeTotali = numeroPizzeTotali;
    }

    public List<Cliente> getClientiVirtuosi() {
        return clientiVirtuosi;
    }

    public void setClientiVirtuosi(List<Cliente> clientiVirtuosi) {
        this.clientiVirtuosi = clientiVirtuosi;
    }

    @Override
    public String toString() {
        return "StatisticheDTO{" +
                "ricaviTotali=" + ricaviTotali +
                ", costiTotali=" + costiTotali +
                ", numeroOrdiniTotali=" + numeroOrdiniTotali +
                ", numeroPizzeTotali=" + numeroPizzeTotali +
                ", clientiVirtuosi=" + clientiVirtuosi +
                '}';
    }
}
