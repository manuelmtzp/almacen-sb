# Almacen Backend

API REST de control de almacen desarrollada con Spring Boot y Java 17. El frontend vive en un proyecto independiente.

## Requisitos

- JDK 17
- Maven
- MySQL compatible con el esquema que valida la aplicacion

## Configuracion

Configura `DB_URL`, `DB_USERNAME` y `DB_PASSWORD` como variables de entorno antes de iniciar la aplicacion. Por ejemplo, en PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://<host>:3306/<database>?useSSL=false&serverTimezone=UTC"
$env:DB_USERNAME = "<usuario>"
$env:DB_PASSWORD = "<contrasena>"
mvn spring-boot:run
```

No guardes la URL privada ni credenciales en el repositorio; la conexion se configura mediante variables de entorno.

Los origenes autorizados para CORS se configuran con `app.cors.allowed-origins`. Por defecto, se permiten los servidores locales del frontend en los puertos 5500.

## Ejecucion

Desde la carpeta del backend:

```powershell
mvn spring-boot:run
```

La API queda disponible en `http://127.0.0.1:8085/almacen/api`.

## Acceso de usuarios

Las consultas (`GET`) y las operaciones de escritura (`POST`, `PUT`, `DELETE`) bajo `/almacen/api/**` requieren una sesion autenticada y proteccion CSRF. El inicio y cierre de sesion usan una cookie de sesion HttpOnly. Solo se permite iniciar sesion a usuarios con `activo = 1`, `fbaja IS NULL` y un `username` sin duplicados.

Las contrasenas se verifican con BCrypt. La migracion inicial de `usuarios.pclave` esta deshabilitada por defecto. Antes de ejecutarla:

1. Haz un respaldo verificado de la base de datos.
2. Comprueba que los nombres de usuario no esten duplicados.
3. Inicia el backend una vez con `APP_AUTH_PASSWORD_MIGRATION_ENABLED=true`.
4. Confirma en el log cuantas cuentas fueron migradas y vuelve a deshabilitar la variable.

La migracion solo actualiza valores no nulos que aun no tienen formato BCrypt; no se ha conectado ni aplicado a ninguna base de datos. En produccion, sirve el frontend por HTTPS y configura `APP_SESSION_COOKIE_SECURE=true`.

Las direcciones pertenecen a un cliente y almacenan un codigo `principal` de un caracter. La restriccion unica de `(principal, id_cliente)` impide repetir cualquier codigo por cliente; cambiar el codigo de una direccion principal existente requiere hacerlo manualmente antes de asignar `P` a otra.
