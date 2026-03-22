package it.prova.pizzacomenavorta.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "pizza")
public class Pizza {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;

	@Column(name = "descrizione", nullable = false)
	private String descrizione;

	@Column(name = "ingredienti", nullable = false)
	private String ingredienti;

	@Column(name = "datapubblicazione")
	private LocalDate dataPubblicazione;

	@Column(name = "prezzobase", nullable = false)
	private Float prezzoBase;

	@Column(name = "attiva", nullable = false)
	private Boolean attiva = true;

	@ManyToMany(fetch = FetchType.LAZY, mappedBy = "pizze")
	private Set<Ordine> ordini = new HashSet<>();

	public Pizza() {
	}

	public Pizza(Long id, String descrizione, String ingredienti, LocalDate dataPubblicazione, Float prezzoBase, Boolean attiva) {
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

	public Boolean isAttiva() {
		return attiva;
	}

	public void setAttiva(Boolean attiva) {
		this.attiva = attiva;
	}

	public Set<Ordine> getOrdini() {
		return ordini;
	}

	public void setOrdini(HashSet<Ordine> ordini) {
		this.ordini = ordini;
	}

	@Override
	public String toString() {
		return "Pizza{" +
				"id=" + id +
				", descrizione='" + descrizione + '\'' +
				", ingredienti='" + ingredienti + '\'' +
				", dataPubblicazione=" + dataPubblicazione +
				", prezzoBase=" + prezzoBase +
				", attiva=" + attiva +
				'}';
	}
}
