package com.denm.users.servicio.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.denm.users.modelo.entidad.Usuarios;
import com.denm.users.repositorio.IUsuarioRepositorio;
import com.denm.users.servicio.IUsuarioServicio;

@Service
@Component
public class UsuarioServicioImpl implements IUsuarioServicio{
	
	@Autowired
	private IUsuarioRepositorio repositorio;
	
	@Override
	public Usuarios insertarUsuario(Usuarios usuario) {
		// TODO Auto-generated method stub
		return repositorio.save(usuario);
	}

	@Override
	public Usuarios editarUsuario(int idUsuario) {
		// TODO Auto-generated method stub
		return repositorio.findById(idUsuario).get();
	}

	@Override
	public Usuarios actualizarUsuario(Usuarios usuario) {
	    // TODO Auto-generated method stub
	    return repositorio.save(usuario);
	}
	
	@Override
	public void eliminarUsuario(int idUsuario) {
		// TODO Auto-generated method stub
		repositorio.delete(editarUsuario(idUsuario));
		
	}

	@Override
	public List<Usuarios> listaUsuario() {
		// TODO Auto-generated method stub
		return repositorio.findAll();
	}


}
