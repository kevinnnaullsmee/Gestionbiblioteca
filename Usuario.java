import java.util.*;

public class Usuario {
    String nombre;
    String idUsuario;
    double multa = 0; // acumula el valor de las multas
    ArrayList<Libro> librosPrestados = new ArrayList<>();

    public Usuario(String nombre, String idUsuario) {
        this.nombre = nombre;
        this.idUsuario = idUsuario;
    }

    public void mostrarDatos() {
        System.out.println(idUsuario + " | " + nombre + 
            " | Prestados: " + librosPrestados.size() + 
            " | Multa: $" + multa);
    }

    public void agregarPrestamo(Libro libro) {
        if (librosPrestados.size() < 3) librosPrestados.add(libro);
        else System.out.println("Ya tienes 3 libros prestados.");
    }

    public void devolverLibro(Libro libro) {
        librosPrestados.remove(libro);
    }

    public void agregarMulta(double valor) {
        multa += valor;
    }

    public void pagarMulta() {
        multa = 0;
        System.out.println("Multa pagada, ahora estás en ceros.");
    }
}
