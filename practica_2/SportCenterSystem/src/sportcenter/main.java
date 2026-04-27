package sportcenter;
import java.util.Scanner;

public class main {

    static Generic<Cancha> gestor = new Generic<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        mostrarMensajes("Bienvenido al sistema", "SportCenter Solutions");

        int opcion;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Registrar cancha");
            System.out.println("2. Listar canchas");
            System.out.println("3. Reservar cancha");
            System.out.println("4. Liberar cancha");
            System.out.println("5. Estadísticas");
            System.out.println("0. Salir");
            System.out.print("Escoja una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    registrar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    reservar();
                    break;
                case 4:
                    liberar();
                    break;
                case 5:
                    estadisticas();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }
    public static void registrar() {

        if (gestor.total() >= 50) {
            System.out.println("Máximo de canchas alcanzado");
            return;
        }

        System.out.print("Código: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        System.out.print("Tipo: ");
        String tipo = sc.nextLine();

        System.out.print("Ubicación: ");
        String ubicacion = sc.nextLine();

        System.out.print("Costo por hora: ");
        double costo = sc.nextDouble();

        Cancha c = new Cancha(codigo, tipo, ubicacion, costo);
        gestor.agregar(c);

        System.out.println("Cancha registrada correctamente");
    }

    public static void listar() {

        if (gestor.getLista().isEmpty()) {
            System.out.println("No hay canchas registradas");
            return;
        }

        for (Cancha c : gestor.getLista()) {
            System.out.println(c);
        }
    }

    public static void reservar() {

        System.out.print("Ingrese código: ");
        int cod = sc.nextInt();

        for (Cancha c : gestor.getLista()) {
            if (c.getCodigo() == cod && c.isDisponible()) {
                c.reservar();
                System.out.println("Cancha reservada");
                return;
            }
        }

        System.out.println("No disponible o no existe");
    }

    public static void liberar() {

        System.out.print("Ingrese código: ");
        int cod = sc.nextInt();

        for (Cancha c : gestor.getLista()) {
            if (c.getCodigo() == cod) {
                c.liberar();
                System.out.println("Cancha liberada");
                return;
            }
        }

        System.out.println("Cancha no encontrada");
    }

    public static void estadisticas() {

        int reservadas = 0;

        for (Cancha c : gestor.getLista()) {
            if (!c.isDisponible()) {
                reservadas++;
            }
        }

        System.out.println("Total canchas: " + gestor.total());
        System.out.println("Reservadas: " + reservadas);
    }

    public static void mostrarMensajes(String... mensajes) {
        for (String m : mensajes) {
            System.out.println(m);
        }
    }
}
