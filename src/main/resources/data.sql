-- Sample data for Hydraulic Network Management System

-- Insert depositos (storage deposits/tanks)
-- Note: estado values must be lowercase: operativo, mantenimiento, fuera_de_servicio
-- tipo_abasto values must be lowercase: potable, industrial, residual
-- tipo_deposito values must be lowercase: tanque, cisternas_s, cisternas_c

INSERT INTO depositos (codigo_serie, capacidad, estado, tipo_abasto, tipo_deposito, forma, compartimentos) VALUES
('DEP-TANQUE-001', 10000.0, 'operativo', 'potable', 'tanque', NULL, 1),
('DEP-TANQUE-002', 15000.0, 'operativo', 'potable', 'tanque', NULL, 1),
('DEP-TANQUE-003', 8000.0, 'mantenimiento', 'industrial', 'tanque', NULL, 1),
('DEP-CISTERNAS-001', 20000.0, 'operativo', 'residual', 'cisternas_s', 'rectangular', 1),
('DEP-CISTERNAS-002', 25000.0, 'operativo', 'industrial', 'cisternas_s', 'cilindrica', 1),
('DEP-CISTERNASC-001', 30000.0, 'operativo', 'potable', 'cisternas_c', 'rectangular', 4),
('DEP-CISTERNASC-002', 35000.0, 'operativo', 'industrial', 'cisternas_c', 'cilindrica', 6);

-- Insert bombas (pumps)
-- Note: estado values must be lowercase
INSERT INTO bombas (codigo_serie, marca, modelo, capacidad, estado, fecha_instalacion, deposito_id) VALUES
('BOMBA-001', 'Grundfos', 'CR-32', 150.0, 'operativo', '2023-01-15', 1),
('BOMBA-002', 'Grundfos', 'CR-64', 250.0, 'operativo', '2023-02-20', 1),
('BOMBA-003', 'Wilo', 'BL-E 100/1', 100.0, 'operativo', '2023-03-10', 2),
('BOMBA-004', 'KSB', 'Etanorm 80-200', 180.0, 'mantenimiento', '2022-11-05', 2),
('BOMBA-005', 'Lowara', 'e-SV 5', 75.0, 'operativo', '2023-06-22', 3),
('BOMBA-006', 'Grundfos', 'TP 100-360/2', 200.0, 'operativo', '2023-08-14', 4),
('BOMBA-007', 'Wilo', 'Stratos 50/1-12', 120.0, 'fuera_de_servicio', '2022-05-18', 5),
('BOMBA-008', 'KSB', 'Meganorm 100-250', 300.0, 'operativo', '2023-09-01', 6);

-- Insert turbinas (turbines)
-- Note: estado values must be lowercase
INSERT INTO turbinas (codigo_serie, marca, modelo, potencia, estado, fecha_instalacion, deposito_id) VALUES
('TURBINA-001', 'Siemens', 'ST-250', 250.0, 'operativo', '2022-06-15', 1),
('TURBINA-002', 'Siemens', 'ST-400', 400.0, 'operativo', '2022-08-20', 2),
('TURBINA-003', 'GeneralElectric', 'TM-150', 150.0, 'mantenimiento', '2021-12-10', 2),
('TURBINA-004', 'Andritz', 'HLF-200', 200.0, 'operativo', '2023-01-25', 4),
('TURBINA-005', 'Siemens', 'ST-500', 500.0, 'operativo', '2023-04-18', 6),
('TURBINA-006', 'GeneralElectric', 'TM-300', 300.0, 'operativo', '2023-07-30', 7);

-- Insert solicitudes_mantenimiento (maintenance requests)
-- Note: prioridad values must be lowercase: baja, media, alta
-- Note: estado values must be lowercase: pendiente, en_progreso, completada, cancelada
INSERT INTO solicitudes_mantenimiento (descripcion, prioridad, estado, fecha_creacion, fecha_completada, deposito_id, bomba_id, turbina_id) VALUES
('Inspeccion programada del tanque', 'media', 'completada', '2023-10-01 10:00:00', '2023-10-05 14:30:00', 1, NULL, NULL),
('Cambio de filtros de bomba', 'alta', 'completada', '2023-10-10 09:15:00', '2023-10-12 16:45:00', NULL, 1, NULL),
('Mantenimiento preventivo de turbina', 'media', 'en_progreso', '2023-10-15 11:30:00', NULL, NULL, NULL, 3),
('Reparacion de fuga en tanque', 'alta', 'pendiente', '2023-10-20 08:00:00', NULL, 3, NULL, NULL),
('Revision de rodamientos de bomba', 'baja', 'pendiente', '2023-10-22 15:20:00', NULL, 4, NULL, NULL),
('Limpieza de cisterna', 'media', 'completada', '2023-10-05 09:00:00', '2023-10-08 12:00:00', 4, NULL, NULL),
('Calibracion de sensores', 'baja', 'pendiente', '2023-10-25 10:30:00', NULL, NULL, NULL, 1),
('Reemplazo de juntas de turbina', 'alta', 'en_progreso', '2023-10-18 14:00:00', NULL, NULL, NULL, 3),
('Inspeccion de conexiones electricas', 'media', 'completada', '2023-10-12 08:30:00', '2023-10-14 17:00:00', NULL, 2, NULL),
('Prueba de presion de tanque', 'baja', 'pendiente', '2023-10-28 09:45:00', NULL, 2, NULL, NULL);
