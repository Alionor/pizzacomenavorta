package it.prova.pizzacomenavorta.dto;

import it.prova.pizzacomenavorta.model.Cliente;
import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.stream.Collectors;


public class ClienteDTO {

    private Long id;
    @NotBlank
    private String nome;
    @NotBlank
    private String cognome;
    @NotBlank
    private String indirizzo;
    private Boolean attivo = true;

/*
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "cliente")
    private Set<Ordine> ordini = new HashSet<>(0);
*/

    public ClienteDTO() {
    }

    public ClienteDTO(Long id, String nome, String cognome, String indirizzo, Boolean attivo) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        this.attivo = attivo;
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

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public Boolean getAttivo() {
        return attivo;
    }

    public void setAttivo(Boolean attivo) {
        this.attivo = attivo;
    }

    public Cliente buildClienteModel() {
        return new Cliente(this.id, this.nome, this.cognome, this.indirizzo, this.attivo);
    }

    public static ClienteDTO buildClienteDTOFromModel(Cliente clienteModel) {
        ClienteDTO result = new ClienteDTO(clienteModel.getId(), clienteModel.getNome(), clienteModel.getCognome(),
                clienteModel.getIndirizzo(), clienteModel.isAttivo());
/*        if (includeOrdini)
            result.setOrdini(ClienteDTO.buildClienteDTOFromModel(clienteModel.getOrdini()));
*/        return result;
    }

    public static List<ClienteDTO> createClienteDTOListFromModelList(List<Cliente> modelListInput) {
        return modelListInput.stream().map(cliente -> {
            return ClienteDTO.buildClienteDTOFromModel(cliente);
        }).collect(Collectors.toList());
    }

}
