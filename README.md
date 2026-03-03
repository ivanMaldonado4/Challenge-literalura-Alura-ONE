# LiterAlura

## Descripción

Aplicación en Java que permite buscar libros utilizando la **API Gutendex**. Los datos obtenidos se almacenan en una base de datos PostgreSQL y se pueden consultar de diversas formas.

## Funcionalidades

* Buscar libros por título.
* Mostrar todos los libros buscados.
* Listar libros por idioma.
* Mostrar todos los autores.
* Listar autores vivos en un año determinado.
* Consultar estadísticas de libros por idioma.

## Tecnologías utilizadas

* Java 17
* Maven
* Spring Boot 3.2.3
* PostgreSQL 16+
* Jackson (para parseo JSON)
* HttpClient (consumo de API)

## Instalación

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/tuusuario/LiterAlura.git
   ```
2. Configurar la base de datos PostgreSQL en `application.properties`.
3. Importar el proyecto en tu IDE (IntelliJ IDEA recomendado) y ejecutar:

   ```bash
   mvn spring-boot:run
   ```

## Autor
Proyecto desarrollado por Iván Maldonado en el marco del curso **"Java y Spring Boot"** de Alura Latam junto con Oracle, ONE G6.
