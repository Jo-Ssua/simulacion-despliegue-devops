CREATE TABLE operaciones (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tipo_operacion VARCHAR(50) NOT NULL,
    operando_a DOUBLE NOT NULL,
    operando_b DOUBLE NOT NULL,
    resultado DOUBLE NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);