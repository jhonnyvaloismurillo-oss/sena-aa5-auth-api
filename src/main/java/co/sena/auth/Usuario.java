package co.sena.auth;
import jakarta.persistence.*;
// La entidad almacena únicamente el hash, nunca la contraseña original.
@Entity
@Table(name="usuarios")
public class Usuario {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, unique=true, length=100)
    private String usuario;
    @Column(name="password_hash", nullable=false, length=60)
    private String passwordHash;
    protected Usuario() {}
    public Usuario(String usuario, String passwordHash) {
        this.usuario=usuario; this.passwordHash=passwordHash;
    }
    public String getPasswordHash() { return passwordHash; }
}
