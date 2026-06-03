# Plan de Pruebas - Linguify

## 1. Información del sistema
- **Nombre:** Linguify
- **Descripción:** Plataforma web de aprendizaje de idiomas con módulos de login, gestión de usuarios y sesiones.
- **Versión:** 1.0.0

## 2. Tecnologías
- **Lenguaje backend:** Java 17
- **Framework:** Spring Boot 3.2.5
- **Base de datos:** MySQL 8.0.46
- **Servidor:** Apache Tomcat 10 (embebido)
- **Frontend:** HTML5, CSS3, JavaScript
- **Sistema operativo:** Windows 11
- **Navegador:** Brave / Chrome
- **Puerto:** 8080

## 3. Alcance
### Módulos a probar
- Módulo de Login (autenticación de usuarios)
- Módulo Maestro (CRUD de usuarios)
- Módulo Transaccional (gestión de sesiones y estados)

### Módulos fuera del alcance
- Recuperación de contraseña
- Registro de nuevos usuarios desde el frontend

## 4. Tipos de prueba
- Pruebas unitarias (JUnit 5)
- Pruebas funcionales (Selenium IDE)
- Pruebas de API (Postman)
- Pruebas de base de datos (MySQL Workbench)
- Pruebas de seguridad (OWASP ZAP)

## 5. Ambiente de prueba
- **SO:** Windows 11 Home 22H2
- **Navegador:** Brave 1.x / Chrome 1.x
- **Java:** OpenJDK 17.0.19
- **MySQL:** 8.0.46
- **Maven:** 3.9.16
- **RAM:** 8GB
- **URL del sistema:** http://localhost:8080

## 6. Riesgos y mitigación
| Riesgo | Probabilidad | Mitigación |
|--------|-------------|------------|
| El servidor no inicia | Media | Verificar que el puerto 8080 esté libre |
| Datos de prueba corruptos | Baja | Ejecutar script de limpieza antes de cada prueba |
| Fallo en conexión a BD | Media | Verificar credenciales en application.properties |
| Pruebas de Selenium fallan por cambios en UI | Alta | Grabar scripts después de tener el frontend estable |