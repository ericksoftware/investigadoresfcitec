# Laboratorio SII - Spring Boot

Proyecto base con Spring Boot, Thymeleaf, CSS, JS y MySQL.

## Requisitos

- Java 17 o superior
- Maven
- MySQL o MariaDB

## Base de datos

```sql
CREATE DATABASE laboratorio_sii CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Configura tu usuario y contraseña en:

```properties
src/main/resources/application.properties
```

## Ejecutar

```bash
mvn clean spring-boot:run
```

Abrir:

```text
http://localhost:8080
```

## Cuentas iniciales

El sistema ya no inserta papers, redes académicas, indicadores, biografías ni imágenes de ejemplo.
Solo crea las 3 cuentas institucionales necesarias para que cada investigadora/investigador pueda entrar y capturar su información real.

Al entrar, el sistema mostrará una notificación persistente hasta que cambien la contraseña provisional.

## Limpiar datos de ejemplo anteriores

Si ya habías corrido la versión anterior y se insertaron publicaciones/redes de ejemplo, limpia la base antes de volver a ejecutar:

```sql
DROP DATABASE laboratorio_sii;
CREATE DATABASE laboratorio_sii CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Después vuelve a correr:

```bash
mvn clean spring-boot:run
```

## Carga de imágenes

La foto de perfil y la imagen del banner ahora se cargan como archivo desde el panel privado.
Los archivos se guardan localmente en la carpeta:

```text
uploads/researchers
```

Formatos permitidos: JPG, PNG y WEBP.
Tamaño máximo por archivo: 5 MB.
