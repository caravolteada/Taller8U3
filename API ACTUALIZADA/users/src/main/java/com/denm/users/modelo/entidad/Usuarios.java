package com.denm.users.modelo.entidad;

import java.io.Serializable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Usuarios implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idUsuario;
	
	private String nombreUsuario;
	private String apellidoUsuario;
	private String emailUsuario;
	private String userUsuario;
	private String estadoUsuario;
	
	@ManyToOne(fetch = FetchType.EAGER, 
			cascade = CascadeType.REFRESH)
	@JoinColumn(name = "fkIdRol")
	private Roles fkIdRol;
	
	
	
	

}
