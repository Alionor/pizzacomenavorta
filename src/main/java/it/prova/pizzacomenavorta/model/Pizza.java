package it.prova.pizzacomenavorta.model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.HashSet;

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
	private Date dataPubblicazione;

	@Column(name = "prezzobase", nullable = false)
	private Integer prezzoBase;

	@Column(name = "attiva", nullable = false)
	private Boolean attiva = true;

	@ManyToMany(fetch = FetchType.LAZY, mappedBy = "pizze")
	private HashSet<Ordine> ordini = new HashSet<>();

	public Pizza() {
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

	public Boolean isAttiva() {
		return attiva;
	}

	public void setAttiva(Boolean attiva) {
		this.attiva = attiva;
	}

	public HashSet<Ordine> getOrdini() {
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
