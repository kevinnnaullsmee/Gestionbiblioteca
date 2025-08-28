import java.util.*;
import java.time.*;
import java.time.temporal.ChronoUnit;

public class Biblioteca {
    ArrayList<Libro> libros = new ArrayList<>();
    ArrayList<Usuario> usuarios = new ArrayList<>();
    ArrayList<Prestamo> prestamos = new ArrayList<>();

    public void registrarLibro(String titulo, String autor, String codigo) {
        libros.add(new Libro(titulo, autor, codigo));
        System.out.println("Libro agregado.");
    }

    public void registrarUsuario(String nombre, String idUsuario) {
        usuarios.add(new Usuario(nombre, idUsuario));
        System.out.println("Usuario agregado.");
    }

    public void mostrarLibrosDisponibles() {
        System.out.println("Libros disponibles:");
        for (Libro l : libros) if (l.disponible) l.mostrarDatos();
    }

    public void mostrarUsuarios() {
        System.out.println("Usuarios:");
        for (Usuario u : usuarios) u.mostrarDatos();
    }

    public void mostrarHistorialPrestamos() {
        System.out.println("Historial:");
        for (Prestamo p : prestamos) {
            System.out.println(p.usuario.nombre + " | " + p.libro.titulo + 
                " | Inicio: " + p.fechaInicio + 
                " | Límite: " + p.fechaLimite);
        }
    }

    public void prestarLibro(String idUsuario, String codigoLibro) {
        Usuario u = buscarUsuario(idUsuario);
        Libro l = buscarLibro(codigoLibro);
        if (u == null || l == null) {
            System.out.println("Usuario o libro no encontrado.");
            return;
        }
        if (!l.disponible) {
            System.out.println("Este libro ya está prestado.");
            return;
        }
        if (u.librosPrestados.size() >= 3) {
            System.out.println("Ya tienes 3 libros.");
            return;
        }
        if (u.multa > 0) {
            System.out.println("No puedes prestar libros hasta pagar la multa. Tienes pendiente: $" + u.multa);
            return;
        }
        l.marcarPrestado();
        u.agregarPrestamo(l);
        prestamos.add(new Prestamo(l, u, LocalDate.now(), LocalDate.now().plusDays(7)));
        System.out.println("Préstamo registrado. Fecha límite: " + LocalDate.now().plusDays(7));
    }

    public void devolverLibro(String idUsuario, String codigoLibro) {
        Usuario u = buscarUsuario(idUsuario);
        Libro l = buscarLibro(codigoLibro);
        if (u == null || l == null) {
            System.out.println("Usuario o libro no encontrado.");
            return;
        }

        Prestamo prestamo = null;
        for (Prestamo p : prestamos) {
            if (p.usuario == u && p.libro == l) {
                prestamo = p;
                break;
            }
        }
        if (prestamo == null) {
            System.out.println("No se encontró el préstamo.");
            return;
        }

        long retraso = ChronoUnit.DAYS.between(prestamo.fechaLimite, LocalDate.now());
        if (retraso > 0) {
            double multa = retraso * 500;
            u.agregarMulta(multa);
            System.out.println("Se generó multa de $" + multa + ". Total pendiente: $" + u.multa);
        } else {
            System.out.println("Devuelto a tiempo.");
        }

        u.devolverLibro(l);
        l.marcarDisponible();
        prestamos.remove(prestamo);
    }

    public void pagarMulta(String idUsuario) {
        Usuario u = buscarUsuario(idUsuario);
        if (u == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }
        if (u.multa == 0) {
            System.out.println("No tienes multas pendientes.");
        } else {
            u.pagarMulta();
        }
    }

    private Usuario buscarUsuario(String id) {
        for (Usuario u : usuarios) if (u.idUsuario.equals(id)) return u;
        return null;
    }

    private Libro buscarLibro(String codigo) {
        for (Libro l : libros) if (l.codigo.equals(codigo)) return l;
        return null;
    }
}
