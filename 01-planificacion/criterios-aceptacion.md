# Criterios de Aceptación - Linguify

## Módulo: Login

| ID | Criterio de aceptación |
|----|----------------------|
| CA-001 | Dado un usuario activo registrado, cuando ingresa credenciales correctas, entonces el sistema retorna 200 y mensaje "Login exitoso". |
| CA-002 | Dado un usuario con contraseña incorrecta, cuando intenta iniciar sesión, entonces el sistema retorna 401 y mensaje "Credenciales incorrectas". |
| CA-003 | Dado un usuario inactivo, cuando intenta iniciar sesión con credenciales válidas, entonces el sistema retorna 403 y mensaje "Cuenta inhabilitada". |
| CA-004 | Dado un usuario inexistente, cuando intenta iniciar sesión, entonces el sistema retorna 401 o 403. |
| CA-005 | Dado un formulario vacío, cuando se intenta iniciar sesión, entonces el sistema rechaza la petición sin procesar. |
| CA-006 | Dado un usuario activo, cuando inicia sesión exitosamente, entonces el sistema redirige al menú principal. |
| CA-007 | Dado un usuario bloqueado por intentos fallidos, cuando intenta iniciar sesión, entonces el sistema muestra el tiempo de bloqueo restante. |

## Módulo: Maestro (Gestión de Usuarios)

| ID | Criterio de aceptación |
|----|----------------------|
| CA-008 | Dado el endpoint de listado, cuando se hace GET /api/usuarios, entonces retorna 200 y una lista no vacía. |
| CA-009 | Dado un usuario con datos válidos, cuando se hace POST /api/usuarios, entonces el sistema retorna 200 y el usuario creado con su ID. |
| CA-010 | Dado un usuario con nombre vacío, cuando se intenta crear, entonces el sistema retorna 400 y mensaje de error. |
| CA-011 | Dado un correo ya registrado, cuando se intenta crear otro usuario con el mismo correo, entonces el sistema retorna 400. |
| CA-012 | Dado un usuario existente, cuando se hace PUT /api/usuarios/{id}, entonces retorna 200 con los datos actualizados. |
| CA-013 | Dado un usuario existente, cuando se hace DELETE /api/usuarios/{id}, entonces retorna 200 y mensaje "Usuario eliminado". |
| CA-014 | Dado un ID inexistente, cuando se intenta eliminar, entonces el sistema retorna 400 y mensaje de error. |

## Módulo: Transaccional (Sesiones)

| ID | Criterio de aceptación |
|----|----------------------|
| CA-015 | Dado un usuario activo, cuando se hace PATCH /api/usuarios/{id}/estado con activo=false, entonces retorna 200 y el usuario queda inactivo. |
| CA-016 | Dado un usuario inactivo, cuando se hace PATCH /api/usuarios/{id}/estado con activo=true, entonces retorna 200 y el usuario queda activo. |
| CA-017 | Dado un ID inexistente, cuando se intenta cambiar el estado, entonces el sistema retorna 400. |
| CA-018 | Dado un COMMIT en la base de datos, cuando se inserta un registro y se confirma, entonces el registro persiste después del COMMIT. |
| CA-019 | Dado un ROLLBACK en la base de datos, cuando se inserta un registro y se revierte, entonces el registro no persiste. |
| CA-020 | Dado el script de integridad, cuando se ejecuta, entonces no debe haber correos duplicados ni campos obligatorios nulos. |