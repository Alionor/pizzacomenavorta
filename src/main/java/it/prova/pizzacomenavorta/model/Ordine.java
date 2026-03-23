package it.prova.pizzacomenavorta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "ordine")
public class Ordine {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;

	@Column(name = "dataordine", nullable = false)
	private LocalDateTime dataOrdine;

	@Column(name = "closed", nullable = false)
	private Boolean closed = false;

	@Column(name = "codice", nullable = false)
	private String codice;

	@Column(name = "costototaleordine", nullable = false)
	private Float costoTotaleOrdine;

	@ManyToOne (fetch = FetchType.LAZY)
	@JoinColumn (name = "cliente_id", nullable = false)
	private Cliente cliente;

	@ManyToMany (fetch = FetchType.LAZY)
	@JoinTable (name = "pizza_ordine", joinColumns = @JoinColumn(name = "pizza_id", referencedColumnName = "id"),
	inverseJoinColumns = @JoinColumn(name = "ordine_id", referencedColumnName = "id"))
			private Set<Pizza> pizze = new HashSet<>();

	public Ordine() {
	}

	public Ordine(Long id, LocalDateTime dataOrdine, Boolean closed, String codice, Float costoTotaleOrdine) {
		this.id = id;
		this.dataOrdine = dataOrdine;
		this.closed = closed;
		this.codice = codice;
		this.costoTotaleOrdine = costoTotaleOrdine;
	}

	public Ordine(Long id, LocalDateTime dataOrdine, Boolean closed, String codice, Float costoTotaleOrdine, Cliente cliente) {
		this.id = id;
		this.dataOrdine = dataOrdine;
		this.closed = closed;
		this.codice = codice;
		this.costoTotaleOrdine = costoTotaleOrdine;
		this.cliente = cliente;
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

	public Boolean isClosed() {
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

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Set<Pizza> getPizze() {
		return pizze;
	}

	public void setPizze(HashSet<Pizza> pizze) {
		this.pizze = pizze;
	}

	@Override
	public String toString() {
		return "Ordine{" +
				"costoTotaleOrdine=" + costoTotaleOrdine +
				", codice='" + codice + '\'' +
				", closed=" + closed +
				", dataOrdine=" + dataOrdine +
				", id=" + id +
				'}';
	}
}
