-- =============================================
-- Script 1: datos-prueba.sql
-- Linguify - Pruebas de Software
-- Autor: Camilo Hoyos
-- Fecha: 02/06/2026
-- =============================================

USE linguify;

-- Limpiar datos de prueba anteriores
DELETE FROM usuarios WHERE correo LIKE 'test_%';

-- Insertar usuarios de prueba
INSERT INTO usuarios (nombre, correo, password, rol, activo) VALUES
('Admin de Prueba', 'test_admin@linguify.com', 'Admin123', 'Administrador', 1),
('Usuario de Prueba', 'test_user@linguify.com', 'User123', 'Estudiante', 1),
('Usuario Inactivo', 'test_inactivo@linguify.com', 'Inact123', 'Estudiante', 0);

-- Verificar insercion
SELECT id, nombre, correo, rol, activo
FROM usuarios
WHERE correo LIKE 'test_%';
-- Resultado esperado: 3 filas