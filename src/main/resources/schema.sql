-- Schema for Hydraulic Network Management System
-- Updated to match DAO implementations

-- Depositos table
CREATE TABLE IF NOT EXISTS depositos (
    id SERIAL PRIMARY KEY,
    codigo_serie VARCHAR(50) UNIQUE NOT NULL,
    capacidad DOUBLE PRECISION NOT NULL CHECK (capacidad > 0),
    estado VARCHAR(30) NOT NULL,
    tipo_abasto VARCHAR(30) NOT NULL,
    tipo_deposito VARCHAR(30) NOT NULL,
    material VARCHAR(50),
    forma VARCHAR(50),
    numero_compartimentos INTEGER DEFAULT 0 CHECK (numero_compartimentos >= 0)
);

-- Bombas table
CREATE TABLE IF NOT EXISTS bombas (
    id SERIAL PRIMARY KEY,
    codigo_serie VARCHAR(50) UNIQUE NOT NULL,
    estado VARCHAR(30) NOT NULL,
    tipo_funcionamiento VARCHAR(30) NOT NULL,
    potencia_hp DOUBLE PRECISION NOT NULL CHECK (potencia_hp > 0)
);

-- Turbinas table
CREATE TABLE IF NOT EXISTS turbinas (
    id SERIAL PRIMARY KEY,
    codigo_serie VARCHAR(50) UNIQUE NOT NULL,
    estado VARCHAR(30) NOT NULL,
    eficiencia VARCHAR(30) NOT NULL
);

-- Solicitudes de mantenimiento table
CREATE TABLE IF NOT EXISTS solicitudes_mantenimiento (
    id SERIAL PRIMARY KEY,
    tipo VARCHAR(30) NOT NULL,
    componente VARCHAR(50) NOT NULL,
    codigo_serie VARCHAR(50) NOT NULL
);

-- Indexes for better performance
CREATE INDEX IF NOT EXISTS idx_depositos_codigo_serie ON depositos(codigo_serie);
CREATE INDEX IF NOT EXISTS idx_bombas_codigo_serie ON bombas(codigo_serie);
CREATE INDEX IF NOT EXISTS idx_turbinas_codigo_serie ON turbinas(codigo_serie);
CREATE INDEX IF NOT EXISTS idx_solicitudes_tipo ON solicitudes_mantenimiento(tipo);
CREATE INDEX IF NOT EXISTS idx_solicitudes_componente ON solicitudes_mantenimiento(componente);
