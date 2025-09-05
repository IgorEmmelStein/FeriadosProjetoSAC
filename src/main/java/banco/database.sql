SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

DROP DATABASE IF EXISTS exercicioSac;
CREATE DATABASE exercicioSac;

USE exercicioSac;

CREATE TABLE feriados (
    id INT AUTO_INCREMENT PRIMARY KEY,
    data DATE NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    tipo VARCHAR(50) NOT NULL
);

INSERT INTO feriados (data, descricao, tipo)
VALUES
('2025-09-07', 'Dia da Independência do Brasil', 'Nacional'),
('2025-10-12', 'Dia de Nossa Senhora Aparecida', 'Religioso'),
('2025-11-15', 'Proclamação da República', 'Nacional');

COMMIT;

SELECT * FROM feriados;