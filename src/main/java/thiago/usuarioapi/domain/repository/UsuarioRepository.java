package thiago.usuarioapi.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiago.usuarioapi.domain.entity.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByEmail(String email);
    Optional<Usuario> findByEmail(String email);
}
