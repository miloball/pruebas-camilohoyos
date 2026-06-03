-- =============================================
-- Script 2: pruebas-integridad.sql
-- Linguify - Pruebas de Software
-- Autor: Camilo Hoyos
-- Fecha: 02/06/2026
-- =============================================

USE linguify;

-- Verificar unicidad de correos
SELECT correo, COUNT(*) AS cantidad
FROM usuarios
GROUP BY correo
HAVING COUNT(*) > 1;
-- Resultado esperado: 0 filas

-- Verificar usuarios sin nombre
SELECT * FROM usuarios
WHERE nombre IS NULL OR nombre = '';
-- Resultado esperado: 0 filas

-- Verificar usuarios sin correo
SELECT * FROM usuarios
WHERE correo IS NULL OR correo = '';
-- Resultado esperado: 0 filas

-- Resumen general
SELECT 'Usuarios totales' AS concepto, COUNT(*) AS cantidad FROM usuarios
UNION ALL
SELECT 'Usuarios activos', COUNT(*) FROM usuarios WHERE activo = 1
UNION ALL
SELECT 'Usuarios inactivos', COUNT(*) FROM usuarios WHERE activo = 0
UNION ALL
SELECT 'Administradores', COUNT(*) FROM usuarios WHERE rol = 'Administrador'
UNION ALL
SELECT 'Estudiantes', COUNT(*) FROM usuarios WHERE rol = 'Estudiante';
-- Resultado esperado: 0 inconsistencias