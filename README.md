Aplicación Java de consola para gestionar el catálogo de una tienda de videojuegos (consultar, registrar, modificar y eliminar) con una base de datos MySQL.
Proyecto final de la Unidad 2 - Acceso a datos.

## Integrantes

- Bilbaina Aminu
- Lucia Clavera
- Pedro Blanco

## Tecnologías

- Java 25 y Maven
- JDBC con MySQL 8.x (MySQL Connector/J 9.5.0)
- dotenv-java 3.2.0 (para leer el `.env`)
- Git y GitHub

## Estructura

```
com/gamestore/
├── Main.java
├── model/        Producto, Categoria
├── repository/   ProductRepository + impl/MySQLProductRepository
├── service/      ProductoService (reglas de negocio)
└── connection/   ConexionBD
```

## Requisitos

- JDK 25
- Maven
- MySQL 8.x

## Configuración de la conexión

Crear un archivo `.env` en la raíz del proyecto (junto al `pom.xml`):

```env
DB_URL=jdbc:mysql://localhost:3306/gamestore
DB_USER=tu_usuario
DB_PASSWORD=tu_contraseña
```

El `.env` tiene contraseñas, por lo que no hay que subirlo a GitHub.

## Ejecución

Abrir el proyecto como proyecto Maven y ejecutar la clase `Main`.
Las pruebas están comentadas en `Main.java`: se descomenta la que se quiera probar.
