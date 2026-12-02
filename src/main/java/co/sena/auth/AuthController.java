package co.sena.auth;
import java.util.Map;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.converter.HttpMessageNotReadableException;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService service;
    public AuthController(AuthService service) { this.service=service; }
    // Registro: crea una cuenta y responde con HTTP 201.
    @PostMapping("/registro")
    public ResponseEntity<Map<String,String>> registro(@RequestBody Credenciales c) {
        service.registrar(c);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje","Usuario registrado correctamente"));
    }
    // Login: verifica credenciales sin revelar si el usuario existe.
    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> login(@RequestBody Credenciales c) {
        boolean ok=service.autenticar(c);
        return ResponseEntity.status(ok?HttpStatus.OK:HttpStatus.UNAUTHORIZED)
            .body(Map.of("mensaje",ok?"Autenticación satisfactoria":"Error en la autenticación"));
    }
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String,String>> error(ResponseStatusException e) {
        return ResponseEntity.status(e.getStatusCode()).body(Map.of("mensaje",e.getReason()));
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String,String>> jsonInvalido() {
        return ResponseEntity.badRequest().body(Map.of("mensaje","JSON inválido o vacío"));
    }
}
