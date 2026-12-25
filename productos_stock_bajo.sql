-- Lo he hecho desde el root ya que da error al ejecutarlo desde alumno

USE gamestore;

DROP PROCEDURE IF EXISTS productos_stock_bajo;

DELIMITER //

CREATE PROCEDURE productos_stock_bajo(IN p_limite INT)
BEGIN
    SELECT id, nombre, precio, stock, categoria_id
    FROM productos
    WHERE stock < p_limite;
END //

DELIMITER ;

-- Permiso para que el usuario de la aplicación pueda ejecutarlo
GRANT EXECUTE ON PROCEDURE gamestore.productos_stock_bajo TO 'alumno'@'%';

