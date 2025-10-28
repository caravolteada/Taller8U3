package com.denm.users.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.denm.users.modelo.entidad.Roles;
import com.denm.users.modelo.entidad.Usuarios;
import com.denm.users.servicio.IRolesServicio;
import com.denm.users.servicio.IUsuarioServicio;

@RestController
@RequestMapping("api/usuario")
public class UsuarioControlador {
	@Autowired
	private IUsuarioServicio servicio;
	
	@Autowired
	private IRolesServicio servicioRoles;
	
	@GetMapping
	public List<Usuarios> listarUsuario(){
		return servicio.listaUsuario();
	}
	
	@PostMapping
	public Usuarios insertarUsuario(@RequestBody Usuarios usuarios) {
		
		if(usuarios.getFkIdRol() !=null &&
		   usuarios.getFkIdRol().getIdRol()>0) {
			Roles rol = servicioRoles.editarRoles(
					usuarios.getFkIdRol().getIdRol());
			if(rol !=null) {
				usuarios.setFkIdRol(rol);
				
			}else {
				throw new RuntimeException(
						"El rol seleccionado no existe"
						);
			}
			
		}else {
			throw new RuntimeException(
					"El rol es obligatorio"
					);
			
		}
		return servicio.insertarUsuario(usuarios);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> actualizarUsuario(@PathVariable("id") int id, @RequestBody Usuarios usuarios) {
	    try {
	        if (id != usuarios.getIdUsuario()) {
	            return ResponseEntity.badRequest().body("El ID del usuario no coincide");
	        }
	        
	        if (usuarios.getFkIdRol() != null && usuarios.getFkIdRol().getIdRol() > 0) {
	            Roles rol = servicioRoles.editarRoles(
	            		usuarios.getFkIdRol().getIdRol());
	            if (rol != null) {
	            	usuarios.setFkIdRol(rol);
	            } else {
	                return ResponseEntity.badRequest()
	                    .body("El rol no existe");
	            }
	        }
	        
	        Usuarios usuarioActualizado = servicio.actualizarUsuario(usuarios);
	        return ResponseEntity.ok(usuarioActualizado);
	        
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                           .body("Error al actualizar usuario: " + e.getMessage());
	    }
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> eliminarUsuario(@PathVariable("id") int id) { 
	    try {
	        servicio.eliminarUsuario(id);
	        return ResponseEntity.ok("Usuario eliminado exitosamente");
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                           .body("Error al eliminar usuario: " + e.getMessage());
	    }
	}
	
	
	
	
	
	
	
 
}
