import java.util.Scanner;

public class Main {

    // === Entrada de datos ===
    static Scanner input = new Scanner(System.in);

    // === Constantes ===
    static final int MAX_SOCIOS = 100;
    static final int MAX_INTENTOS = 3;
    static final double PRECIO_INSCRIPCION = 200;
    static final String[] NOMBRES_MEMBRESIA = {"Mensual", "Trimestral", "Anual"};
    static final double[] PRECIOS = {450, 1200, 4200};
    static final int[] DURACIONES = {30, 90, 365};
    static final int DIAS_POR_VENCER = 5;
    static final String[] NOMBRES_CLASES = {"Yoga", "Spinning", "Funcional"};
    static final int[] CUPOS_CLASES = {4, 6, 5};

    // === Socios ===
    static String[] nombres = new String[MAX_SOCIOS];
    static int[] tipos = new int[MAX_SOCIOS];
    static int[] diasRestantes = new int[MAX_SOCIOS];
    static int totalSocios = 0;

    // === Clases grupales ===

    // === Estadísticas del día ===

    public static void main(String[] args) {
        // PENDIENTE: si iniciarSesion() falla, avisar del bloqueo y terminar (RF-01)

        // PENDIENTE: cargar los socios precargados (RF-03), con uno vigente, uno por vencer y uno vencido

        // PENDIENTE: repetir mostrarMenu(), leer la opción con leerEntero() y llamar al método con un switch (RF-02)

        // PENDIENTE: al salir, pedir confirmación y llamar a mostrarEstadisticas() (RF-11)
    }

    static boolean iniciarSesion() {
        // PENDIENTE: RF-01, MAX_INTENTOS intentos (agregar USUARIO y CONTRASENA a las constantes)
        return false;
    }

    static void mostrarMenu() {
        // PENDIENTE: RF-02, imprimir las opciones
    }

    static void registrarSocio() {
        // PENDIENTE: RF-04, validar espacio en el arreglo y nombre repetido, pedir tipo con leerEntero(),
    }

    static void consultarSocios() {
        // PENDIENTE: RF-05, recorrer los socios y usar mostrarSocio()
    }

    static void buscarSocio() {
        // PENDIENTE: RF-06, usar pedirSocio() y mostrarSocio()
    }

    static void renovarMembresia() {
        // PENDIENTE: RF-07, mismo tipo, sumar los días, cobrar solo la membresía
    }

    static void registrarEntrada() {
        // PENDIENTE: RF-08, rechazar si está vencida (0 días o menos) y contar la asistencia
    }

    static void inscribirClase() {
        // PENDIENTE: RF-09, validar membresía vigente, que no tenga ya una clase y que haya cupo
    }

    static int pedirSocio() {
        // PENDIENTE: pedir el número de socio con leerEntero() y devolver su posición, o -1 si no existe
        return -1;
    }

    static void mostrarSocio(int posicion) {
        // PENDIENTE: mostrar nombre, tipo, número (6 dígitos), días restantes y estado
    }

    static void cobrar(int posicion, String concepto, double monto) {
        // PENDIENTE: RF-10, mostrar el comprobante (sin método de pago ni cambio)
    }

    static void mostrarEstadisticas() {
        // PENDIENTE: RF-11, mostrar registrados, renovaciones, asistencias y total cobrado
    }

    static int leerEntero(String mensaje, int min, int max) {
        System.out.print(mensaje);
        int numeroEntero = input.nextInt();
        input.nextLine(); // borra el salto de línea en el buffer
        while (numeroEntero < min || numeroEntero > max) {
            System.out.println("ERROR: Valor no válido. Debe ser un número entre " + min + " y " + max + ".");
            System.out.print(mensaje);
            numeroEntero = input.nextInt();
            input.nextLine();
        }
        return numeroEntero;
    }
}
