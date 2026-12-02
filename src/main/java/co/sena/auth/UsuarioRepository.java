package co.sena.auth;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
// JPA genera consultas parametrizadas a partir del nombre del método.
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsuario(String usuario);
    boolean existsByUsuario(String usuario);
}
