package com.mx.ApiRestComida.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestComida.entity.Meseros;
import com.mx.ApiRestComida.service.MeserosServImp;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping(path = "MeserosWebServices")
@CrossOrigin


public class MeserosWebServices {
	
	@Autowired
MeserosServImp meserosServImp;
	
	@GetMapping(path = "Mostrar")
	public List<Meseros> mostrar(){
		return meserosServImp.mostrar();
	}
	
	
	
	@PostMapping(path = "Guardar")
	public String guardar(@RequestBody Meseros mesero) {
		return meserosServImp.guardar(mesero);
	}
	
	
	@GetMapping(path = "Buscar/{id}")
	public Meseros buscar(@PathVariable("id") Integer id) {
		return meserosServImp.buscarXId(id);
	}
	
	
	
	@PutMapping(path = "Editar")
	public String editar(@RequestBody Meseros mesero) {
		return meserosServImp.editar(mesero);
	}
	
	
	@DeleteMapping(path = "Eliminar/{id}")
	public String eliminar(@PathVariable ("id")Integer id) {
        return meserosServImp.eliminar(id);
    }
	
}
