CREATE TABLE IF NOT EXISTS personas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    email VARCHAR(50) NOT NULL
);

INSERT INTO personas (nombre, apellido, email) VALUES('Leandro', 'Cahuana', 'leandro.cahuana@vallegrande.edu.pe');