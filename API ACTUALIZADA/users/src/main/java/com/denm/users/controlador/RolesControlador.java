package com.denm.users.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.denm.users.modelo.entidad.Roles;
import com.denm.users.servicio.IRolesServicio;

@RestController
@RequestMapping("api/roles")
public class RolesControlador {
	@Autowired
	private IRolesServicio servicio;
	
	@GetMapping
	public List<Roles> listarRol(){
		return servicio.listaRoles();
	}
	
	@PostMapping
	public Roles insertarRoles
	(@RequestBody Roles roles) {
		return servicio.insertarRoles(roles);
		
	}
	@GetMapping("/{id}")
	public Roles editarRoles(@PathVariable("id")  int id) {
		return servicio.editarRoles(id);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> eliminarRoles(@PathVariable("id") int id) {
	    servicio.eliminarRoles(id);
	    return ResponseEntity.ok("El rol con ID " + id + " fue eliminado correctamente.");
	}

}
