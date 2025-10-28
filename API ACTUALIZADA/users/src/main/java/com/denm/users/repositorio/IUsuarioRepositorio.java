package com.denm.users.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.denm.users.modelo.entidad.Usuarios;

@Component
@Repository
public interface IUsuarioRepositorio extends JpaRepository<Usuarios, Integer>{

}

	
	
	
	
