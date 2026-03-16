package com.mx.ApiRestComida.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "MESAS")
@Data

public class Mesas {

	@Id
	@Column (name = "ID")
	private Integer idMesas;
	
	@Column(name = "NUM_MESA")
	private int numMesa;
	
	@Column(name = "NUM_SILLAS")
	private int numSillas;
	
	
	// MICHAS MESAS PERTENECEN A UN SOLO MESERO
	@ManyToOne(fetch = FetchType.EAGER) // // INDICA QUE LA RELACION VA A SER CARGADA AL MOMENTO 
	@JoinColumn(name = "ID_MESERO") // //LLAVE FORANEA 
	private Meseros meseros; // ESTA VARIABLE DE RIPO OBJETO DEBE SER LA MISMA QUE PUSIMOS EN LA CLASE PADRE one To Many 

	
}
