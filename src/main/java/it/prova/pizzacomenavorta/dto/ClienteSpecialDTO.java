package it.prova.pizzacomenavorta.dto;

import jakarta.validation.constraints.NotNull;

public class ClienteSpecialDTO {

    @NotNull
    private Long id;
    @NotNull
    private String nome;
    @NotNull
    private String cognome;
    @NotNull
    private String indirizzo;
    @NotNull
    private Long numeroOrdini;
    private boolean attivo;

    public ClienteSpecialDTO(Long id, String nome, String cognome, String indirizzo, Long numeroOrdini, boolean attivo) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        this.numeroOrdini = numeroOrdini;
        this.attivo = attivo;
    }

    public ClienteSpecialDTO() {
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

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public boolean isAttivo() {
        return attivo;
    }

    public void setAttivo(boolean attivo) {
        this.attivo = attivo;
    }
}
