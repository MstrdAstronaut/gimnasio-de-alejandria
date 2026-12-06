import java.util.Scanner;

public class Main {

    // === Entrada de datos ===
    static Scanner input = new Scanner(System.in);

    // === Constantes ===
    static final int MAX_SOCIOS = 100;
    static final int PRIMER_NUMERO_SOCIO = 100000;
    static final int MAX_INTENTOS = 3;
    static final double PRECIO_INSCRIPCION = 200;
    static final double DESCUENTO_RENOVACION_ANUAL = 0.10;
    static final String[] NOMBRES_MEMBRESIA = {"Mensual", "Trimestral", "Anual"};
    static final int[] PRECIOS = {450, 1200, 4200};
    static final int[] DURACIONES = {30, 90, 365};
    static final int DIAS_POR_VENCER = 5;
    static final String[] NOMBRES_CLASES = {"Yoga", "Spinning", "Funcional"};
    static final int[] CUPOS_CLASES = {4, 6, 5};
    static final String USUARIO = "staff_gym";
    static final String CONTRASENA = "6767";

    // === Socios ===
    static String[] nombres = new String[MAX_SOCIOS];
    static int[] numerosSocio = new int[MAX_SOCIOS];
    static int[] tipos = new int[MAX_SOCIOS];
    static int[] diasRestantes = new int[MAX_SOCIOS];
    static int[] asistencias = new int[MAX_SOCIOS];
    static int totalSocios = 0;

    // === Clases grupales ===
    static int[] ocupados = new int[3];                      // lugares usados por clase
    static int[] claseDeSocio = new int[MAX_SOCIOS];         // 0 = sin clase, 1 a 3 = con clase (Yoga, Spinning, Funcional)

    // === Estadísticas del día ===
    static double totalCobrado = 0;
    static int registradosHoy = 0;
    static int asistenciasHoy = 0;
    static int renovacionesHoy = 0;

    public static void main(String[] args) {
        if (!iniciarSesion()) {
            System.out.println("Cuenta bloqueada. Saliendo del sistema.");
            return;
        }

        nombres[0] = "Juan Rulfo";
        tipos[0] = 3;
        asistencias[0] = 25;
        diasRestantes[0] = 200;

        nombres[1] = "Guadalupe Nettel";
        tipos[1] = 1;
        asistencias[1] = 8;
        diasRestantes[1] = 4;

        nombres[2] = "Amparo Dávila";
        tipos[2] = 2;
        asistencias[2] = 12;
        diasRestantes[2] = 0;

        totalSocios = 3;

        for (int i = 0; i < totalSocios; i++) {
            numerosSocio[i] = PRIMER_NUMERO_SOCIO + i; // su número de socio es PRIMER_NUMERO_SOCIO + su posición
        }

        boolean confirmaSalida = false;

        while (!confirmaSalida) {
            mostrarMenu();
            switch (leerEntero("Elige una opción: ", 1, 7)) {
                case 1:
                    registrarSocio();
                    break;
                case 2:
                    consultarSocios();
                    break;
                case 3:
                    buscarSocio();
                    break;
                case 4:
                    renovarMembresia();
                    break;
                case 5:
                    registrarEntrada();
                    break;
                case 6:
                    inscribirClase();
                    break;
                case 7:
                    if (leerEntero("¿Seguro que deseas salir?\n1. Si\n2. No\n", 1, 2) == 1) {
                        confirmaSalida = true;
                    }
                    break;
            }
        }

        mostrarEstadisticas();
    }

    static boolean iniciarSesion() {

        int intentos = 0;

        System.out.println("==================================");
        System.out.println("  GIMNASIO DE ALEJANDRÍA");
        System.out.println("==================================");

        while (intentos < MAX_INTENTOS) {

            System.out.print("\nUsuario: ");
            String usuario = input.nextLine();

            System.out.print("Contraseña: ");
            String contrasena = input.nextLine();

            if (usuario.equals(USUARIO) &&
                    contrasena.equals(CONTRASENA)) {

                System.out.println("\nInicio de sesión exitoso.");
                return true;

            } else {

                intentos++;

                System.out.println("\nUsuario o contrasena incorrectos.");
                System.out.println("Intentos restantes: " + (MAX_INTENTOS - intentos));
            }
        }

        // PENDIENTE: RF-01, MAX_INTENTOS intentos (agregar USUARIO y CONTRASENA a las constantes)
        return false;
    }

    static void mostrarMenu() {
        System.out.println("\n==================================");
        System.out.println("       MENU PRINCIPAL");
        System.out.println("==================================");
        System.out.println("1. Registrar socio");
        System.out.println("2. Consultar socios");
        System.out.println("3. Buscar socio");
        System.out.println("4. Renovar membresia");
        System.out.println("5. Registrar entrada");
        System.out.println("6. Inscribir a clase");
        System.out.println("7. Salir");
        System.out.println("==================================");
    }

    static void registrarSocio() {
        if (totalSocios == MAX_SOCIOS) {
            System.out.println("No hay espacio para más socios.");
            return;
        }
        System.out.print("Nombre: ");
        String nombre = input.nextLine();
        if (nombre.equals("")) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }
        for (int i = 0; i < totalSocios; i++) {
            if (nombres[i].equalsIgnoreCase(nombre)) {
                System.out.println("Ya existe un socio con ese nombre.");
                return;
            }
        }
        String mensaje = "Tipo de membresía (+$200 de inscripción):\n";
        for (int i = 0; i < NOMBRES_MEMBRESIA.length; i++) {
            mensaje += (i + 1) + ". " + NOMBRES_MEMBRESIA[i] + " ($" + PRECIOS[i] + ")" + "\n";
        }
        int tipo = leerEntero(mensaje, 1, 3);
        int posicion = totalSocios;
        nombres[posicion] = nombre;
        numerosSocio[posicion] = PRIMER_NUMERO_SOCIO + posicion;
        tipos[posicion] = tipo;
        diasRestantes[posicion] = DURACIONES[tipo - 1];
        totalSocios++;
        registradosHoy++;
        cobrar(posicion, PRECIO_INSCRIPCION + PRECIOS[tipo - 1]);
    }

    static void consultarSocios() {
        System.out.println("=== LISTA DE SOCIOS ===");
        for (int i = 0; i < totalSocios; i++) {
            mostrarSocio(i);
            System.out.println();
        }
    }

    static void buscarSocio() {
        int posicion = pedirSocio();
        if (posicion == -1) {
            return;
        }
        mostrarSocio(posicion);
    }

    static void renovarMembresia() {
        int posicion = pedirSocio();

        if (posicion == -1){
            return;
        }

        int tipo = tipos [posicion];
        diasRestantes[posicion] += DURACIONES[tipo -1];
        double monto = PRECIOS[tipo -1];

        if (tipo == 3){
            monto -= monto * DESCUENTO_RENOVACION_ANUAL;
        }

        renovacionesHoy++;
        cobrar(posicion, monto);

        System.out.println("Membresía renovada con exito");
        System.out.println("Tipo de membresia: " + NOMBRES_MEMBRESIA [tipo -1]);
        System.out.println("Nuevos dias restantes: " + diasRestantes[posicion]);
        // PENDIENTE: RF-07, mismo tipo, sumar los días, cobrar solo la membresía
    }

    static void registrarEntrada() {
        int posicion = pedirSocio();
        if (posicion == -1) {
            return;
        }
        String estado = obtenerEstado(diasRestantes[posicion]);
        if (estado.equals("Vencida")) {
            System.out.println("No se permite la entrada. La membresía ha vencido.");
            return;
        }
        System.out.println("Entrada registrada. Puede ingresar.");
        asistencias[posicion]++;
        asistenciasHoy++;
    }

    static void inscribirClase() {
        int posicion = pedirSocio();
        if (posicion == -1) {
            return;
        }
        String estado = obtenerEstado(diasRestantes[posicion]);
        if (estado.equals("Vencida")) {
            System.out.println("No se puede inscribir. La membresía ha vencido.");
            return;
        }
        if (claseDeSocio[posicion] != 0) {
            System.out.println("El socio ya está registrado en una clase.");
            return;
        }
        System.out.println("===== CLASES =====");
        String mensaje = "Elige una clase:\n";
        for (int i = 0; i < NOMBRES_CLASES.length; i++) {
            mensaje += (i + 1) + ". " + NOMBRES_CLASES[i] + "\n";
        }
        int clase = leerEntero(mensaje, 1, 3);
        if (ocupados[clase - 1] == CUPOS_CLASES[clase - 1]) {
            System.out.println("No hay cupo en esa clase.");
            return;
        }
        ocupados[clase - 1]++;
        claseDeSocio[posicion] = clase;
        System.out.println("Clase registrada con éxito.");
    }

    static int pedirSocio() {
        int numero = leerEntero("Número de socio: ", 100000, 999999); // por poner un límite
        for (int i = 0; i < totalSocios; i++) {
            if (numerosSocio[i] == numero) {
                return i;
            }
        }
        System.out.println("No existe un socio con ese número.");
        return -1; // valor centinela, que indica que un valor no fue encontrado o no existe
    }

    static String obtenerEstado(int dias) {
        if (dias <= 0) {
            return "Vencida";
        } else if (dias <= DIAS_POR_VENCER) {
            return "Por vencer";
        }
        return "Vigente";
    }

    static void mostrarSocio(int posicion) {
        System.out.println("Socio: " + numerosSocio[posicion]);
        System.out.println("Nombre: " + nombres[posicion]);
        System.out.println("Membresía: " + NOMBRES_MEMBRESIA[tipos[posicion] - 1]);
        System.out.println("Días restantes: " + diasRestantes[posicion]);
        System.out.println("Estado: " + obtenerEstado(diasRestantes[posicion]));
    }

    static void cobrar(int posicion, double monto) {
        totalCobrado += monto;

        System.out.println("===== COMPROBANTE =====");
        System.out.println("Nombre: " + nombres[posicion]);
        System.out.println("Socio: " + numerosSocio[posicion]);
        System.out.println("Monto: $" + monto);
        System.out.println("=======================");
    }

    static void mostrarEstadisticas() {
            System.out.println("\n==================================");
            System.out.println("       ESTADÍSTICAS DEL DÍA");
            System.out.println("==================================");
            System.out.println("Socios registrados: " + registradosHoy);
            System.out.println("Membresías renovadas: " + renovacionesHoy);
            System.out.println("Asistencias registradas: " + asistenciasHoy);
            System.out.printf("Total cobrado: $%.2f%n", totalCobrado);
            System.out.println("==================================");
    }

    static int leerEntero(String mensaje, int min, int max) {
        int numeroEntero;
        do {
            System.out.print(mensaje);
            numeroEntero = input.nextInt();
            input.nextLine();
            if (numeroEntero < min || numeroEntero > max) {
                System.out.println("ERROR: Valor no válido. Debe ser un número entre " + min + " y " + max + ".");
            }
        } while (numeroEntero < min || numeroEntero > max);
        return numeroEntero;
    }
}
