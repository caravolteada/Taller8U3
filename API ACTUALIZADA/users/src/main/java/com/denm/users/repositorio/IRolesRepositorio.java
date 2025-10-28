package com.denm.users.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.denm.users.modelo.entidad.Roles;

@Component
@Repository
public interface IRolesRepositorio extends JpaRepository<Roles, Integer>{

}
