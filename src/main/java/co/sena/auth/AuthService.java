package co.sena.auth;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@Service
public class AuthService {
    private final UsuarioRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    // Hash auxiliar para reducir diferencias de tiempo ante usuarios inexistentes.
    private final String dummyHash = encoder.encode("dummy-not-a-user");
    public AuthService(UsuarioRepository repo) { this.repo=repo; }
    private boolean validas(Credenciales c) {
        return c != null && c.usuario()!=null && !c.usuario().isBlank()
            && c.usuario().strip().length()<=100 && c.contrasena()!=null
            && !c.contrasena().isBlank()
            && c.contrasena().getBytes(StandardCharsets.UTF_8).length<=72;
    }
    private String normalizar(String usuario) { return usuario.strip().toLowerCase(Locale.ROOT); }
    public void registrar(Credenciales c) {
        if (!validas(c)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Campos obligatorios o longitud inválida");
        String nombre=normalizar(c.usuario());
        if (repo.existsByUsuario(nombre)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Usuario ya registrado");
        // La restricción UNIQUE también evita duplicados en solicitudes concurrentes.
        try { repo.saveAndFlush(new Usuario(nombre,encoder.encode(c.contrasena()))); }
        catch (DataIntegrityViolationException e) { throw new ResponseStatusException(HttpStatus.CONFLICT,"Usuario ya registrado"); }
    }
    public boolean autenticar(Credenciales c) {
        if (!validas(c)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Campos obligatorios o longitud inválida");
        var usuario=repo.findByUsuario(normalizar(c.usuario()));
        boolean coincide=encoder.matches(c.contrasena(), usuario.map(Usuario::getPasswordHash).orElse(dummyHash));
        return usuario.isPresent() && coincide;
    }
}
