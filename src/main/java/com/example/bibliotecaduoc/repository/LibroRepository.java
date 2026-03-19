package com.example.bibliotecaduoc.repository;

import com.example.bibliotecaduoc.model.Libro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository

public class LibroRepository {

    // Arreglo que guardara todos los libros
    private List<Libro> listaLibros = new ArrayList<>();


    // Metodo que retorna todos los libros
    public List<Libro> obtenerLibros() {
        return listaLibros;
    }

    // Metodo para buscar un libro por su id
    public Libro buscarPorId(int id) {
        for (Libro libro : listaLibros) {
            if (libro.getIdLibro() == id) {
                return libro;
            }
        }
        return null;
    }

    // Metodo para buscar un libro por su isbn
    public Libro buscarPorIsbn(String isbn) {
        for (Libro libro : listaLibros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    // Metodo que guarda el libro en el arreglo
    public Libro guardar(Libro lib) {
        listaLibros.add(lib);
        return lib;
    }

    // Metodo que actualiza el libro por el id
    public Libro actualizar(Libro lib) {
        int id = 0;
        int idPosicion = 0;

        for (int i = 0; i < listaLibros.size(); i++) {
            if (listaLibros.get(i).getIdLibro() == lib.getIdLibro()) {
                id = lib.getIdLibro();
                idPosicion = 1;
            }
        }

        Libro libro1 = new Libro();
        libro1.setIdLibro(id);
        libro1.setTitulo(lib.getTitulo());
        libro1.setAutor(lib.getAutor());
        libro1.setFechaPublicacion(lib.getFechaPublicacion());
        libro1.setEditorial(lib.getEditorial());
        libro1.setIsbn(lib.getIsbn());

        listaLibros.set(idPosicion, libro1);
        return libro1;
    }

    // Metodo que elimina el libro por su id
    public void eliminar(int id) {

        // Alternativa 1
        Libro libro = buscarPorId(id);
        if (libro != null) {
            listaLibros.remove(libro);
        }

        // Alternativa 2
        int idPosicion = 0;
        for (int i = 0; i < listaLibros.size(); i++) {
            if (listaLibros.get(i).getIdLibro() == id) {
                idPosicion = i;
                break;
            }
        }

        // Otra alternativa
        listaLibros.removeIf(x -> x.getIdLibro() == id);
    }
}
