package com.mx.ApiRestComida.entity;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "MESEROS")

public class Meseros {
	
	@Id
	@Column(name = "ID")
	private Integer idMeseros;


	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@Column(name = "APP")
	private String app;
	
	@Column(name = "APM")
	private String apm;
	
	@Column(name = "SUELDO")
	private int sueldo;
	
	//UN MESERO TIENE MUCHAS MESAS
	@OneToMany(mappedBy = "meseros", cascade = CascadeType.ALL)
	@JsonIgnore
	
	private List<Mesas> lista = new ArrayList<>();

	public Integer getIdMeseros() {
		return idMeseros;
	}

	public void setIdMeseros(Integer idMeseros) {
		this.idMeseros = idMeseros;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApp() {
		return app;
	}

	public void setApp(String app) {
		this.app = app;
	}

	public String getApm() {
		return apm;
	}

	public void setApm(String apm) {
		this.apm = apm;
	}

	public int getSueldo() {
		return sueldo;
	}

	public void setSueldo(int sueldo) {
		this.sueldo = sueldo;
	}

	
}
