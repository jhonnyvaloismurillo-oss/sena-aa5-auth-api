# Diseño y desarrollo de servicios web - caso
GA7-220501096-AA5-EV01 | Jhonny Alejandro Bernal Valois | Ficha 3336208 | SENA

Caso académico independiente. Java 17, Maven, Spring Boot y MySQL 8. La API verifica credenciales; no genera sesiones ni tokens. Solo escucha en localhost. No es un servicio de producción.

## Diseño
Controlador REST → servicio (validación y BCrypt) → repositorio JPA → MySQL. La tabla usuarios impide duplicados por restricción UNIQUE. Las contraseñas se almacenan como hash BCrypt. El usuario se normaliza a minúsculas. Se rechazan claves vacías o mayores de 72 bytes UTF-8 y usuarios mayores de 100 caracteres.

## Preparación
Desde la raíz: `sudo mysql < sql/01_schema.sql`. En `sudo mysql` ejecutar CREATE USER y GRANT según las instrucciones de entrega, eligiendo una contraseña local no publicada. Exportar DB_PASSWORD antes de ejecutar `mvn clean package` y `mvn spring-boot:run`. DB_USER por defecto: sena_auth_app.

## Endpoints
POST /api/auth/registro: 201 creado, 409 duplicado, 400 entrada inválida.
POST /api/auth/login: 200 Autenticación satisfactoria, 401 Error en la autenticación, 400 entrada inválida.
Ambos reciben JSON con usuario y contrasena (sin tilde). Ejecutar `bash pruebas.sh` desde otra terminal mientras la API está activa. Los datos de prueba son ficticios. El script usa un nombre distinto en cada ejecución y comprueba los códigos HTTP y mensajes.

## Entrega
Publicar este proyecto con Git en GitHub, crear enlace_repositorio.txt con la URL real y comprimir sin target ni .git. No publicar credenciales de MySQL.
