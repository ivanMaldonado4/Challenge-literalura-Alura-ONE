package com.literalura.literalura;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.literalura.literalura.dto.*;
import com.literalura.literalura.model.*;
import com.literalura.literalura.repository.*;
import com.literalura.literalura.service.ConsumoAPI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
@Transactional
public class LiteraluraApplication implements CommandLineRunner {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository;

    private Scanner scanner = new Scanner(System.in);
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ObjectMapper mapper = new ObjectMapper();

    public static void main(String[] args) {
        SpringApplication.run(LiteraluraApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        mostrarMenu();
    }

    private void mostrarMenu() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("""
                    
                    1 - Buscar libro por título
                    2 - Listar libros
                    3 - Listar autores
                    4 - Listar autores vivos en un año
                    5 - Cantidad de libros por idioma
                    0 - Salir
                    """);

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> buscarLibro();
                case 2 -> libroRepository.findAll().forEach(System.out::println);
                case 3 -> autorRepository.findAll().forEach(System.out::println);
                case 4 -> autoresVivos();
                case 5 -> cantidadPorIdioma();
            }
        }
    }

    private void buscarLibro() {
        System.out.println("Ingrese título:");
        String titulo = scanner.nextLine();

        String url = "https://gutendex.com/books/?search=" + titulo.replace(" ", "%20");
        String json = consumoAPI.obtenerDatos(url);

        try {
            DatosRespuesta respuesta = mapper.readValue(json, DatosRespuesta.class);
            Optional<DatosLibro> libroBuscado = respuesta.results().stream().findFirst();

            if (libroBuscado.isPresent()) {

                DatosLibro datos = libroBuscado.get();
                DatosAutor datosAutor = datos.authors().get(0);

                Autor autor = new Autor(
                        datosAutor.name(),
                        datosAutor.birthYear(),
                        datosAutor.deathYear()
                );

                autorRepository.save(autor);

                Libro libro = new Libro(
                        datos.title(),
                        datos.languages().get(0),
                        datos.download_count(),
                        autor
                );

                libroRepository.save(libro);

                System.out.println("Verificando guardado...");
                libroRepository.findAll().forEach(System.out::println);

                System.out.println("Libro guardado con éxito!");

            } else {
                System.out.println("Libro no encontrado.");
            }

        } catch (Exception e) {
            System.out.println("Error procesando datos.");
        }
    }

    private void autoresVivos() {
        System.out.println("Ingrese año:");
        Integer anio = scanner.nextInt();

        List<Autor> vivos =
                autorRepository.findByNacimientoLessThanEqualAndFallecimientoGreaterThanEqual(anio, anio);

        vivos.forEach(System.out::println);
    }

    private void cantidadPorIdioma() {
        System.out.println("Ingrese idioma (ej: en, es):");
        String idioma = scanner.nextLine();

        long cantidad = libroRepository.countByIdioma(idioma);
        System.out.println("Cantidad: " + cantidad);
    }
}