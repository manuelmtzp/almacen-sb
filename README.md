# Almacen Backend

API REST de control de almacen desarrollada con Spring Boot y Java 17. El frontend vive en un proyecto independiente.

## Requisitos

- JDK 17
- Maven
- MySQL compatible con el esquema que valida la aplicacion

## Configuracion

Configura `DB_USERNAME` y `DB_PASSWORD` como variables de entorno antes de iniciar la aplicacion. No guardes credenciales en el repositorio. La conexion de base de datos se configura en `src/main/resources/application.properties`.

Los origenes autorizados para CORS se configuran con `app.cors.allowed-origins`. Por defecto, se permiten los servidores locales del frontend en los puertos 5500.

## Ejecucion

Desde la carpeta del backend:

```powershell
mvn spring-boot:run
```

La API queda disponible en `http://127.0.0.1:8085/almacen/api`.
