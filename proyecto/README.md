# GADEX - Todo Carnaval

## 1. Descripción del proyecto

Gadex es una aplicación web sobre el Carnaval de Cádiz realizada con Spring Boot.

El objetivo del proyecto es gestionar las agrupaciones del Carnaval y sus autores.

La entidad principal es Agrupación y la secundaria es Autor.
Estas tienen una relación de muchos a muchos.

La aplicación permite:

- Listar agrupaciones y autores.
- Crear, modificar y eliminar registros.
- Asociar y desasociar autores de una agrupación.
- Realizar búsquedas.
- Consultar estadísticas.
- Consultar el registro de logs.

## 2. Diagrama entidad-relación

El diagrama ER se encuentra en el archivo carnaval-er.drawio.png incluido en el proyecto.

## 3. Instalación y ejecución

Para ejecutar el proyecto necesitamos Java 25 y MySQL.

1. Crear una base de datos llamada carnaval en MySQL.

2. Abrir el proyecto.

3. Configurar el usuario y la contraseña de MySQL
   en el archivo application.properties.

4. Abrir la terminal del proyecto y ejecutar:

   .\mvnw.cmd spring-boot:run

5. Abrir el navegador y acceder a:

   http://localhost:8080/agrupacion