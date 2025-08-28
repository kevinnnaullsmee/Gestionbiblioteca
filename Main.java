import java.util.*;

public class Main {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n--- Biblioteca ---");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Ver libros disponibles");
            System.out.println("4. Ver usuarios");
            System.out.println("5. Prestar libro");
            System.out.println("6. Devolver libro");
            System.out.println("7. Historial");
            System.out.println("8. Pagar multa");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Título: "); String t = sc.nextLine();
                    System.out.print("Autor: "); String a = sc.nextLine();
                    System.out.print("Código: "); String c = sc.nextLine();
                    b.registrarLibro(t, a, c);
                    break;
                case 2:
                    System.out.print("Nombre: "); String n = sc.nextLine();
                    System.out.print("ID: "); String id = sc.nextLine();
                    b.registrarUsuario(n, id);
                    break;
                case 3:
                    b.mostrarLibrosDisponibles();
                    break;
                case 4:
                    b.mostrarUsuarios();
                    break;
                case 5:
                    System.out.print("ID usuario: "); String idP = sc.nextLine();
                    System.out.print("Código libro: "); String codP = sc.nextLine();
                    b.prestarLibro(idP, codP);
                    break;
                case 6:
                    System.out.print("ID usuario: "); String idD = sc.nextLine();
                    System.out.print("Código libro: "); String codD = sc.nextLine();
                    b.devolverLibro(idD, codD);
                    break;
                case 7:
                    b.mostrarHistorialPrestamos();
                    break;
                case 8:
                    System.out.print("ID usuario: "); String idM = sc.nextLine();
                    b.pagarMulta(idM);
                    break;
                case 0:
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (op != 0);

        sc.close();
    }
}
