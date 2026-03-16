package com.mx.ApiRestComida.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComida.entity.Meseros;
import com.mx.ApiRestComida.repository.MeserosReposiroty;

@Service
public class MeserosServImp {

	@Autowired
	MeserosReposiroty meserosObjRepository;

	@Transactional(readOnly = true)
	public List<Meseros> mostrar() {

		// CASTEO O POLIMORFISMO ; CAMBIAR UN TIPO DE DATO POR OTRO
		return (List<Meseros>) meserosObjRepository.findAll();
	}

	@Transactional

	public String guardar(Meseros mesero) {
		if (meserosObjRepository.existsById(mesero.getIdMeseros())) {
			return "ERROR EL ID YA SE ENCUENTRA REGISTRADO";
		}

		// Validar nombre completo (Nombre + APP + APM)

		List<Meseros> lista = (List<Meseros>) meserosObjRepository.findAll();
		for (Meseros m : lista) {
			if (m.getNombre().equalsIgnoreCase(mesero.getNombre()) && m.getApp().equalsIgnoreCase(mesero.getApp())
					&& m.getApm().equalsIgnoreCase(mesero.getApm())) {
				return "ERROR, EL NOMBRE COMPLETO YA EXISTE.";
			}

		}
		meserosObjRepository.save(mesero);
		return "GUARDADO CON EXITO";

	}

	@Transactional(readOnly = true)
	public Meseros buscarXId(Integer id) {
		return meserosObjRepository.findById(id).orElse(null);
	}

	@Transactional
	public String editar(Meseros mesero) {
		// Validar que el ID exista para poder editar

		if (meserosObjRepository.existsById(mesero.getIdMeseros())) {
			meserosObjRepository.save(mesero);
			return "EDITADO CORRECTAMENTE";
		}
		return "Error: El ID no existe, no se puede editar.";

	}

	@Transactional
	public String eliminar(Integer id) {
		// Validar que el ID exista para poder eliminar

		if (meserosObjRepository.existsById(id)) {
			meserosObjRepository.deleteById(id);
			return "ELIMINADO CORRECTAMENTE";
		}

		return "ERROR, EL ID NO EXISTE";

	}

}
