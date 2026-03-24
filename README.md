# Learning Management System (LMS)

Este proyecto es una aplicación de Sistema de Gestión de Aprendizaje (LMS) desarrollada con Spring Boot.

## Requisitos Mínimos

Para ejecutar este proyecto localmente, asegúrate de tener instalados los siguientes componentes:

### 1. Java Development Kit (JDK)
- **Versión:** Java 21 o superior.
- [Descargar JDK 21](https://www.oracle.com/java/technologies/downloads/#java21)

### 2. Maven
- El proyecto incluye el Maven Wrapper (`mvnw`), por lo que no es estrictamente necesario tener Maven instalado globalmente.
- Si prefieres usar una instalación global, se recomienda la versión 3.9 o superior.

### 3. Base de Datos
- **Motor:** PostgreSQL.
- **Puerto predeterminado:** 5432.
- **Base de datos:** Debe existir una base de datos llamada `lms`.

## Configuración

Antes de ejecutar la aplicación, debes configurar las credenciales de tu base de datos en el archivo de propiedades:

1. Localiza el archivo: `src/main/resources/application.yaml`
2. Actualiza los siguientes campos:
   ```yaml
   spring:
     datasource:
       url: jdbc:postgresql://localhost:5432/lms
       username: tu_usuario_postgres
       password: tu_contraseña_postgres
   ```

## Ejecución del Proyecto

Sigue estos pasos para compilar y ejecutar la aplicación:

### Usando Maven Wrapper (Recomendado)

1. Abre una terminal en la raíz del proyecto.
2. Compila el proyecto:
   ```bash
   ./mvnw clean install
   ```
   *(En Windows usa `mvnw.cmd clean install`)*
3. Ejecuta la aplicación:
   ```bash
   ./mvnw spring-boot:run
   ```

### Usando el archivo JAR generado

1. Compila el proyecto:
   ```bash
   ./mvnw clean package
   ```
2. Ejecuta el JAR:
   ```bash
   java -jar target/lms-0.0.1-SNAPSHOT.jar
   ```

## Acceso a la Aplicación

Una vez que la aplicación esté en funcionamiento, puedes acceder a ella a través de:
- **URL Base:** `http://localhost:8080/api`
