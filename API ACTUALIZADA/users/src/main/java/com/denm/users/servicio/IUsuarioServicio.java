package com.denm.users.servicio;

import java.util.List;

import com.denm.users.modelo.entidad.Usuarios;

public interface IUsuarioServicio {
	public Usuarios insertarUsuario(Usuarios usuario);
	public Usuarios editarUsuario(int idUsuario);
	public Usuarios actualizarUsuario(Usuarios usuario);
	public void eliminarUsuario(int idUsuario);
	public List<Usuarios> listaUsuario();
}
