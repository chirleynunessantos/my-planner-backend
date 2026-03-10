package br.com.myplanner.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import br.com.myplanner.model.usuario.Usuario;

@Repository
public interface UsuarioRe extends JpaRepository<Usuario, Long> {

	Optional<Usuario> findByEmail(String email);
}
