import java.util.Scanner;

public class Main {

    // === Entrada de datos ===
    static Scanner input = new Scanner(System.in);

    // === Constantes ===
    static final int MAX_SOCIOS = 10;
    static final int PRIMER_NUMERO_SOCIO = 100000; // el primer socio tiene este número, el siguiente 100001 y así
    static final int MAX_INTENTOS = 3;
    static final int PRECIO_INSCRIPCION = 200; // se paga una vez, al registrarte
    static final double DESCUENTO_RENOVACION_ANUAL = 0.10; // 10%, solo al renovar una membresía anual
    static final String[] NOMBRES_MEMBRESIA = {"Mensual", "Trimestral", "Anual"};
    static final int[] PRECIOS = {450, 1200, 4200}; // van en el mismo orden que NOMBRES_MEMBRESIA
    static final int[] DURACIONES = {30, 90, 365}; // días que dura cada membresía, en el mismo orden
    static final int DIAS_POR_VENCER = 5; // con 5 días o menos, la membresía está "Por vencer"
    static final String[] NOMBRES_CLASES = {"Yoga", "Spinning", "Funcional"};
    static final int[] CUPOS_CLASES = {4, 6, 5}; // lugares de cada clase, en el mismo orden que NOMBRES_CLASES
    static final String USUARIO = "staff_gym";
    static final String CONTRASENA = "6767";

    // === Socios ===
    // Cada socio ocupa la misma posición en todos estos arreglos (el de la posición 0 tiene su nombre en nombres[0], su tipo en tipos[0] etc.)
    static String[] nombres = new String[MAX_SOCIOS];
    static int[] numerosSocio = new int[MAX_SOCIOS];
    static int[] tipos = new int[MAX_SOCIOS]; // 1 = Mensual, 2 = Trimestral, 3 = Anual
    static int[] diasRestantes = new int[MAX_SOCIOS];
    static int[] asistencias = new int[MAX_SOCIOS]; // entradas que lleva cada socio en total
    static int totalSocios = 0; // socios registrados, y también la siguiente posición libre

    // === Clases grupales ===
    static int[] ocupados = new int[3]; // lugares usados por clase
    static int[] claseDeSocio = new int[MAX_SOCIOS]; // 0 = sin clase, 1 = Yoga, 2 = Spinning, 3 = Funcional

    // === Estadísticas del día ===
    static int totalCobrado = 0;
    static int registradosHoy = 0;
    static int asistenciasHoy = 0; // entradas de todos los socios hoy (no es la de cada socio)
    static int renovacionesHoy = 0;

    public static void main(String[] args) {
        // Si se acaban los intentos, avisa y cierra el programa
        if (!iniciarSesion()) {
            System.out.println("Cuenta bloqueada. Saliendo del sistema.");
            return;
        }

        // === Valores precargados ===
        // Tres socios de ejemplo. Uno vigente, uno por vencer y uno vencido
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

        // El menú se repite hasta que el usuario confirme que quiere salir
        boolean confirmaSalida = false;
        while (!confirmaSalida) {
            mostrarMenu();
            // leerEntero ya asegura que la opción va de 1 a 7, por eso este switch no lleva default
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
                    // 1 = Si, 2 = No, vuelve al menú
                    if (leerEntero("¿Seguro que deseas salir?\n1. Si\n2. No\n", 1, 2) == 1) {
                        confirmaSalida = true;
                    }
                    break;
            }
        }

        // Al salir, muestra el resumen del día
        mostrarEstadisticas();
    }

    // Devuelve true si el usuario entra, o false si se acaban los intentos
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

            if (usuario.equals(USUARIO) && contrasena.equals(CONTRASENA)) {
                System.out.println("\nInicio de sesión exitoso.");
                return true;
            } else {
                intentos++;
                System.out.println("\nUsuario o contraseña incorrectos.");
                System.out.println("Intentos restantes: " + (MAX_INTENTOS - intentos));
            }
        }
        return false;
    }

    static void mostrarMenu() {
        System.out.println("\n==================================");
        System.out.println("       MENÚ PRINCIPAL");
        System.out.println("==================================");
        System.out.println("1. Registrar socio");
        System.out.println("2. Consultar socios");
        System.out.println("3. Buscar socio");
        System.out.println("4. Renovar membresía");
        System.out.println("5. Registrar entrada");
        System.out.println("6. Inscribir a clase");
        System.out.println("7. Salir");
        System.out.println("==================================");
    }

    static void registrarSocio() {
        // No se puede registrar si ya no hay lugar para más socios
        if (totalSocios == MAX_SOCIOS) {
            System.out.println("No hay espacio para más socios.");
            return;
        }

        System.out.print("Nombre: ");
        // trim() quita los espacios de los lados. P.e. " Juan Rulfo " cuenta como "Juan Rulfo" y un nombre de puros espacios queda vacío
        String nombre = input.nextLine().trim();
        if (nombre.equals("")) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }
        // No se permiten dos socios con el mismo nombre (sin importar mayúsculas)
        for (int i = 0; i < totalSocios; i++) {
            if (nombres[i].equalsIgnoreCase(nombre)) {
                System.out.println("Ya existe un socio con ese nombre.");
                return;
            }
        }

        // Arma el menú de membresías con sus precios
        String mensaje = "Tipo de membresía (+$" + PRECIO_INSCRIPCION + " de inscripción):\n";
        for (int i = 0; i < NOMBRES_MEMBRESIA.length; i++) {
            mensaje += (i + 1) + ". " + NOMBRES_MEMBRESIA[i] + " ($" + PRECIOS[i] + ")" + "\n";
        }

        int tipo = leerEntero(mensaje, 1, 3);
        // El nuevo socio se guarda en la primera posición libre
        int posicion = totalSocios;

        nombres[posicion] = nombre;
        numerosSocio[posicion] = PRIMER_NUMERO_SOCIO + posicion;
        tipos[posicion] = tipo;
        diasRestantes[posicion] = DURACIONES[tipo - 1];
        totalSocios++;
        registradosHoy++;

        // Se cobra la inscripción más la membresía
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
        // Si el socio no existe, pedirSocio ya avisó y aquí solo se sale
        if (posicion == -1) {
            return;
        }
        mostrarSocio(posicion);
    }

    static void renovarMembresia() {
        int posicion = pedirSocio();
        if (posicion == -1) {
            return;
        }

        // La renovación es del mismo tipo de membresía que ya tiene
        int tipo = tipos[posicion];
        // Los días nuevos se suman a los que le quedan
        diasRestantes[posicion] += DURACIONES[tipo - 1];
        // El monto lo calcula calcularMontoRenovacion, que ya incluye el descuento de la anual
        int monto = calcularMontoRenovacion(tipo);

        renovacionesHoy++;
        // Solo se cobra la membresía, la inscripción no se vuelve a pagar
        cobrar(posicion, monto);

        System.out.println("Membresía renovada con éxito");
        System.out.println("Tipo de membresía: " + NOMBRES_MEMBRESIA[tipo - 1]);
        System.out.println("Nuevos días restantes: " + diasRestantes[posicion]);
    }

    // Devuelve cuanto cuesta renovar según el tipo (1 = Mensual, 2 = Trimestral, 3 = Anual)
    static int calcularMontoRenovacion(int tipo) {
        int monto = PRECIOS[tipo - 1];

        // Solo la membresía anual lleva 10% de descuento
        if (tipo == 3) {
            // (int) pasa el decimal a entero. 4200 - 420 = 3780
            monto = (int) (monto - (monto * DESCUENTO_RENOVACION_ANUAL));
        }
        return monto;
    }

    static void registrarEntrada() {
        int posicion = pedirSocio();
        if (posicion == -1) {
            return;
        }

        String estado = obtenerEstado(diasRestantes[posicion]);
        // Con la membresía vencida no se permite la entrada
        if (estado.equals("Vencida")) {
            System.out.println("No se permite la entrada. La membresía ha vencido.");
            return;
        }

        System.out.println("Entrada registrada. Puede ingresar.");

        // Suma una asistencia al socio y otra al total del día
        asistencias[posicion]++;
        asistenciasHoy++;
    }

    static void inscribirClase() {
        int posicion = pedirSocio();
        if (posicion == -1) {
            return;
        }

        String estado = obtenerEstado(diasRestantes[posicion]);
        // Con la membresía vencida no se puede inscribir a una clase
        if (estado.equals("Vencida")) {
            System.out.println("No se puede inscribir. La membresía ha vencido.");
            return;
        }

        // Cada socio puede estar en una sola clase
        if (claseDeSocio[posicion] != 0) {
            System.out.println("El socio ya está registrado en una clase.");
            return;
        }

        System.out.println("===== CLASES =====");
        // Arma el menú de clases con sus nombres
        String mensaje = "Elige una clase:\n";
        for (int i = 0; i < NOMBRES_CLASES.length; i++) {
            mensaje += (i + 1) + ". " + NOMBRES_CLASES[i] + "\n";
        }

        int clase = leerEntero(mensaje, 1, 3);
        // La clase está llena cuando los lugares usados igualan su cupo
        if (ocupados[clase - 1] == CUPOS_CLASES[clase - 1]) {
            System.out.println("No hay cupo en esa clase.");
            return;
        }

        // Ocupa un lugar y guarda la clase de socio
        ocupados[clase - 1]++;
        claseDeSocio[posicion] = clase;

        System.out.println("Clase registrada con éxito.");
    }

    // Pide el número del socio y devuelve su posición en los arreglos, o -1 si no existe
    static int pedirSocio() {
        int numero = leerEntero("Número de socio: ", 100000, 999999); // por poner un límite, porque ya está topado a MAX_SOCIOS
        for (int i = 0; i < totalSocios; i++) {
            if (numerosSocio[i] == numero) {
                return i;
            }
        }
        System.out.println("No existe un socio con ese número.");
        return -1; // valor centinela. -1 avisa que no se encontró el socio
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

    static void cobrar(int posicion, int monto) {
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
        System.out.println("Total cobrado: $" + totalCobrado);
        System.out.println("==================================");
    }

    // Pide un número y lo repite hasta que esté entre min y max
    static int leerEntero(String mensaje, int min, int max) {
        // Empieza fuera de rango para que, si escribe letras, el ciclo vuelva a pedir el dato
        // Ejemplo: en el menú (que va de 1 al 7), numeroEntero empieza en 0, si escribe "a" se queda en 0 y pide de nuevo el dato
        int numeroEntero = min - 1;
        do {
            System.out.print(mensaje);
            if (input.hasNextInt()) {
                numeroEntero = input.nextInt();
            }
            input.nextLine(); // borra el salto de línea que deja el número
            if (numeroEntero < min || numeroEntero > max) {
                System.out.println("ERROR: Valor no válido. Debe ser un número entre " + min + " y " + max + ".");
            }
        } while (numeroEntero < min || numeroEntero > max);
        return numeroEntero;
    }
}
