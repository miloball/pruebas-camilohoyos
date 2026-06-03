-- =============================================
-- Script 3: pruebas-transacciones.sql
-- Linguify - Pruebas de Software
-- Autor: Camilo Hoyos
-- Fecha: 02/06/2026
-- =============================================

USE linguify;

-- Contar registros ANTES
SELECT COUNT(*) AS total_antes FROM usuarios;

-- =============================================
-- PRUEBA 1: COMMIT (transaccion exitosa)
-- =============================================
START TRANSACTION;

    INSERT INTO usuarios (nombre, correo, password, rol, activo)
    VALUES ('PRUEBA COMMIT', 'prueba_commit@linguify.com', 'Test123', 'Estudiante', 1);

    SELECT * FROM usuarios WHERE correo = 'prueba_commit@linguify.com';

COMMIT;

-- Verificar que el registro quedo guardado
SELECT COUNT(*) AS total_despues_commit FROM usuarios;
SELECT * FROM usuarios WHERE correo = 'prueba_commit@linguify.com';
-- Resultado esperado: 1 fila

-- =============================================
-- PRUEBA 2: ROLLBACK (transaccion revertida)
-- =============================================
START TRANSACTION;

    INSERT INTO usuarios (nombre, correo, password, rol, activo)
    VALUES ('PRUEBA ROLLBACK', 'prueba_rollback@linguify.com', 'Test123', 'Estudiante', 1);

    SELECT * FROM usuarios WHERE correo = 'prueba_rollback@linguify.com';

ROLLBACK;

-- Verificar que el registro NO quedo guardado
SELECT COUNT(*) AS total_despues_rollback FROM usuarios;
SELECT * FROM usuarios WHERE correo = 'prueba_rollback@linguify.com';
-- Resultado esperado: 0 filas

-- =============================================
-- LIMPIEZA
-- =============================================
DELETE FROM usuarios WHERE correo = 'prueba_commit@linguify.com';