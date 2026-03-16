package com.mx.ApiRestComida.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComida.entity.Mesas;
import com.mx.ApiRestComida.entity.Meseros;
import com.mx.ApiRestComida.repository.MesasRepository;
import com.mx.ApiRestComida.repository.MeserosReposiroty;


@Service
public class MesasServImp {
@Autowired
MesasRepository mesasobjRepo;

@Autowired
MeserosReposiroty meserosObjRepository;


@Transactional (readOnly = true)
public List<Mesas> mostrar(){
	return (List<Mesas>) mesasobjRepo.findAll();
	
	
}


@Transactional
public String guardar(Mesas mesa) {
	// 1. Validar ID Primario
    if (mesasobjRepo.existsById(mesa.getIdMesas())) {
        return "ERROR: EL ID DE MESA YA EXISTE";
    }

    // 2. Validar NUM_MESA 
    List<Mesas> lista = (List<Mesas>) mesasobjRepo.findAll();
    for (Mesas m : lista) {
        // Usamos equals() o comparamos el valor int directamente
        if (Integer.valueOf(m.getNumMesa()).equals(Integer.valueOf(mesa.getNumMesa()))) {
            return "ERROR: EL NUMERO DE MESA YA ESTA REGISTRADO";
        }
    }

    // 3. Validar ID_MESERO
    if (mesa.getMeseros() == null || !meserosObjRepository.existsById(mesa.getMeseros().getIdMeseros())) {
        return "ERROR: EL MESERO ASIGNADO NO EXISTE";
    }

    mesasobjRepo.save(mesa);
    return "MESA GUARDADA EXITOSAMENTE";
}


@Transactional(readOnly = true)
public Mesas buscarXId(Integer id) {
    return mesasobjRepo.findById(id).orElse(null);
	
	
}

@Transactional
public String editar(Mesas mesa) {
    // 1. Validar que el ID de la mesa exista para poder editar
    if (!mesasobjRepo.existsById(mesa.getIdMesas())) {
        return "ERROR: LA MESA NO EXISTE, NO SE PUEDE EDITAR";
    }

    // 2. Validar que el mesero (aunque sea editado) exista
    if (mesa.getMeseros() == null || !meserosObjRepository.existsById(mesa.getMeseros().getIdMeseros())) {
        return "ERROR: EL MESERO ASIGNADO NO EXISTE";
    }

    mesasobjRepo.save(mesa);
    return "MESA EDITADA CORRECTAMENTE";
}


@Transactional
public String eliminar(Integer id) {
    // Validar que el ID exista para poder eliminar
    if (mesasobjRepo.existsById(id)) {
        mesasobjRepo.deleteById(id);
        return "MESA ELIMINADA CORRECTAMENTE";
    }
    return "ERROR: EL ID DE MESA NO EXISTE";
}

}
