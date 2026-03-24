package it.prova.pizzacomenavorta.dto;

import jakarta.validation.constraints.NotNull;

public class ClienteConCountDTO {

    @NotNull
    private Long id;
    @NotNull
    private String nome;
    @NotNull
    private String cognome;
    @NotNull
    private Long numeroOrdini;

    public ClienteConCountDTO(Long id, String nome, String cognome, Long numeroOrdini) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.numeroOrdini = numeroOrdini;
    }

    public ClienteConCountDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public Long getNumeroOrdini() {
        return numeroOrdini;
    }

    public void setNumeroOrdini(Long numeroOrdini) {
        this.numeroOrdini = numeroOrdini;
    }


}
