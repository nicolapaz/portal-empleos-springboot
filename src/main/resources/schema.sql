CREATE TABLE IF NOT EXISTS logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha_hora DATETIME NOT NULL,
    mensaje VARCHAR(200) NOT NULL
)^;

ALTER TABLE postulantes MODIFY COLUMN curriculum MEDIUMBLOB^; -- Modificacion de la columna para soportar archivos grandes (por defecto se carga como tiny)