import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // === Arreglos sobre la parte de Socios ===

    // === Arreglos sobre las Clases grupales ===

    // === Estadísticas del día ===

    public static void main(String[] args) {
        // PENDIENTE: si el inicio de sesión falla, avisar del bloqueo y terminar (RF-01)

        // PENDIENTE: cargar los socios y las clases iniciales (RF-03)

        // PENDIENTE: repetir mostrarMenu(), leer la opción y llamar al método con un switch (RF-02)

        // PENDIENTE: al salir, pedir confirmación y llamar a mostrarEstadisticas() (RF-11)
    }

    static boolean iniciarSesion() {
        // PENDIENTE: RF-01, usuario predefinido y 3 intentos
        return false;
    }

    static void mostrarMenu() {
        // PENDIENTE: RF-02, imprimir las opciones
    }

    static void registrarSocio() {
        // PENDIENTE: RF-04, validar cupo del arreglo y nombre repetido, guardar y cobrar
    }

    static void consultarSocios() {
        // PENDIENTE: RF-05, recorrer los socios y usar mostrarSocio()
    }

    static void buscarSocio() {
        // PENDIENTE: RF-06, usar pedirSocio() y mostrarSocio()
    }

    static void renovarMembresia() {
        // PENDIENTE: RF-07, cobrar solo la membresía y actualizar los días
    }

    static void registrarEntrada() {
        // PENDIENTE: RF-08, rechazar si está vencida y contar la asistencia
    }

    static void inscribirClase() {
        // PENDIENTE: RF-09, validar vigencia, cupo e inscripción repetida
    }

    static int pedirSocio() {
        // PENDIENTE: pedir el número de socio y devolver su posición, o -1 si no existe
        return -1;
    }

    static void mostrarSocio(int posicion) {
        // PENDIENTE: mostrar nombre, tipo, número, días restantes y estado
    }

    static void cobrar(String concepto, double monto) {
        // PENDIENTE: RF-10, sumar a totalCobrado y mostrar el comprobante
    }

    static void mostrarEstadisticas() {
        // PENDIENTE: RF-11, mostrar registrados, renovaciones, asistencias y total cobrado
    }
}
