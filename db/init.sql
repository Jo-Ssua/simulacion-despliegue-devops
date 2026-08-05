CREATE TABLE IF NOT EXISTS operaciones (
    id SERIAL PRIMARY KEY,
    tipo VARCHAR(20) NOT NULL,        -- suma, resta, multiplicacion, division
    operando1 DOUBLE PRECISION NOT NULL,
    operando2 DOUBLE PRECISION NOT NULL,
    resultado DOUBLE PRECISION NOT NULL,
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
