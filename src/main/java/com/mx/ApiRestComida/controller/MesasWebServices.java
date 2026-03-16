package com.mx.ApiRestComida.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestComida.entity.Mesas;
import com.mx.ApiRestComida.entity.Meseros;
import com.mx.ApiRestComida.repository.MesasRepository;
import com.mx.ApiRestComida.service.MesasServImp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping(path = "MesasWebServices")
@CrossOrigin



public class MesasWebServices {
	
	
	@Autowired
	MesasServImp mesasImp;
	
	
	@GetMapping(path = "Mostrar")
	public List<Mesas> mostrar(){
		return mesasImp.mostrar();
	}
	
	
	@PostMapping(path = "Guardar")
    public String guardar(@RequestBody Mesas mesa) {
        return mesasImp.guardar(mesa);
    }	
	
	
	@GetMapping(path = "Buscar/{id}")
    public Mesas buscar(@PathVariable("id") Integer id) {
        return mesasImp.buscarXId(id);
    }
	
	
	@PutMapping(path = "Editar")
    public String editar(@RequestBody Mesas mesa) {
        return mesasImp.editar(mesa);
    }
	
	
	@DeleteMapping(path = "Eliminar/{id}")
    public String eliminar(@PathVariable("id") Integer id) {
        return mesasImp.eliminar(id);
    }
	
	
	

}
