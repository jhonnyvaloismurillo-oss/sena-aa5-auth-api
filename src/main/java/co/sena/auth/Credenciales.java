package co.sena.auth;
// Contrato JSON de entrada compartido por registro e inicio de sesión.
public record Credenciales(String usuario, String contrasena) {}
