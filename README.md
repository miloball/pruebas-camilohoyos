# Pruebas de Software - Linguify

## Integrantes
- Camilo Hoyos
- [Nombre del compañero]

## Descripción del sistema
Linguify es una plataforma web de aprendizaje de idiomas que incluye tres módulos principales: inicio de sesión, módulo maestro (gestión de usuarios) y módulo transaccional (gestión de sesiones).

## Tecnologías
- **Frontend:** HTML, CSS, JavaScript
- **Backend:** Java 17, Spring Boot 3.2.5
- **Base de datos:** MySQL 8.0
- **Servidor:** Apache Tomcat (embebido en Spring Boot)
- **Puerto:** 8080

## Estructura del repositorio
- `01-planificacion/` — Plan de pruebas y criterios de aceptación
- `02-pruebas-unitarias/` — Pruebas JUnit 5 y evidencias
- `03-pruebas-funcionales/` — Casos de prueba Selenium IDE y evidencias
- `04-pruebas-api/` — Colección Postman y evidencias
- `05-base-de-datos/` — Scripts SQL y evidencias
- `06-seguridad/` — Reporte OWASP ZAP y evidencias
- `07-entrega-final/` — Reporte final y videos

## Cómo ejecutar el sistema
1. Iniciar MySQL Server
2. Ejecutar `mvn spring-boot:run` en la carpeta `linguify-backend`
3. Abrir `http://localhost:8080/api/usuarios` para verificar
4. Abrir `Estructura/inicio_secion.html` para el frontend