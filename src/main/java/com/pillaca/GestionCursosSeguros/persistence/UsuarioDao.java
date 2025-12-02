package com.pillaca.GestionCursosSeguros.persistence;

import com.pillaca.GestionCursosSeguros.entities.Usuario;
import org.springframework.data.repository.CrudRepository;

public interface UsuarioDao extends CrudRepository<Usuario, Long> {
    Usuario findByUsername(String username);
}

