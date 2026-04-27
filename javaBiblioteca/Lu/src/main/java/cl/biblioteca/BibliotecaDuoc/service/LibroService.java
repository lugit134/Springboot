package cl.biblioteca.BibliotecaDuoc.service;

import cl.biblioteca.BibliotecaDuoc.model.Libro;
import cl.biblioteca.BibliotecaDuoc.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LibroService {

    @Autowired

    private LibroRepository libroRepository;

    public List<Libro> getLibros(){
        return libroRepository.obtenerLibros();
    }

    public Libro saveLibro(Libro libro){
        return libroRepository.agregarLibro(libro);
    }

    public Libro getLibroId(int id){
        return libroRepository.buscarPorId(id).orElse(null);
    }

    public Libro updateLibro(Libro libro){
        return libroRepository.actualizarLibro(libro);
    }

    public String deleteLibro(int id){
        libroRepository.eliminarLibro(id);
        return "producto eliminado";
    }

        // LA ACCIÓN LA HACE EL SERVICE
    public int totalLibros() {
        // return libroRepository.obtenerLibros().size();
        return (int) libroRepository.count();
    }

    // LA ACCIÓN LA HACE EL MODELO
    public int totalLibrosV2() {
        return libroRepository.totalLibros();
    }

    public List<Libro> obtenerPorEditorial(String editorial){
        return libroRepository.selectPorEditorial(editorial);
    }



}
