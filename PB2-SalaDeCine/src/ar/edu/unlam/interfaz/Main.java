package ar.edu.unlam.interfaz;

import java.util.*;
import ar.edu.unlam.dominioSalaCine.*;
import ar.edu.unlam.excepcionesSalaCine.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static SalaCine sala;
    private static Pelicula[] peliculas = new Pelicula[10];
    private static final String SEPARADOR = "========================================";

    public static void main(String[] args) {
        inicializarSistema();
        mostrarMenuPrincipal();
    }

    private static void inicializarSistema() {
        System.out.println("🎬 BIENVENIDOS AL SISTEMA DE GESTIÓN DE CINEMA 🎬");

        int filas = leerEntero("Ingrese el número de filas de la sala: ");
        int columnas = leerEntero("Ingrese el número de columnas de la sala: ");

        sala = new SalaCine(filas, columnas);
        cargarPeliculasDefault();

        System.out.println("\n✅ Sistema inicializado correctamente!");
        System.out.println("Sala de " + filas + "x" + columnas + " creada exitosamente.");
        System.out.println("📽️  " + peliculas.length + " películas cargadas en el sistema.\n");
    }

    private static void cargarPeliculasDefault() {
        peliculas[0] = new PeliculaAccion("Misión Imposible", 150, 13);
        peliculas[1] = new PeliculaAccion("John Wick 4", 169, 16);
        peliculas[2] = new PeliculaAccion("Top Gun: Maverick", 130, 13);
        peliculas[3] = new PeliculaComedia("La Máscara", 120, 7);
        peliculas[4] = new PeliculaComedia("Shrek", 90, 0);
        peliculas[5] = new PeliculaDrama("Forrest Gump", 142, 13);
        peliculas[6] = new PeliculaDrama("El Padrino", 175, 16);
        peliculas[7] = new PeliculaTerror("El Conjuro", 112, 16);
        peliculas[8] = new PeliculaTerror("Scream", 111, 18);
        peliculas[9] = new PeliculaInfantil("Frozen", 102, 0);
    }

    private static void mostrarMenuPrincipal() {
        int opcion;
        do {
            System.out.println(SEPARADOR);
            System.out.println("🎭 MENU PRINCIPAL - GESTIÓN DE SALA DE CINE 🎭");
            System.out.println(SEPARADOR);
            System.out.println("1. 🎬 Gestionar películas");
            System.out.println("2. 🎫 Vender boleto");
            System.out.println("3. 🔓 Liberar asiento");
            System.out.println("4. 👀 Ver estado de la sala");
            System.out.println("5. 📋 Ver información de película actual");
            System.out.println("6. 👥 Ver detalle de compradores");
            System.out.println("7. 🎪 Reiniciar sala (liberar todos los asientos)");
            System.out.println("0. 🚪 Salir del sistema");
            System.out.println(SEPARADOR);

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> gestionarPeliculas();
                case 2 -> venderBoleto();
                case 3 -> liberarAsiento();
                case 4 -> mostrarButacas();
                case 5 -> mostrarInfoPelicula();
                case 6 -> mostrarButacasDetalle();
                case 7 -> reiniciarSala();
                case 0 -> System.out.println("¡Gracias por usar nuestro sistema de cinema! 🍿");
                default -> System.out.println("❌ Opción inválida. Intente de nuevo.");
            }

            if (opcion != 0) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }

        } while (opcion != 0);
    }

    private static void gestionarPeliculas() {
        System.out.println("\n🎬 CATÁLOGO DE PELÍCULAS DISPONIBLES");
        System.out.println(SEPARADOR);

        for (int i = 0; i < peliculas.length; i++) {
            String genero = obtenerGenero(peliculas[i]);
            System.out.printf("%2d. [%s] %s (%d años+)\n",
                    (i + 1), genero, peliculas[i].getTitulo(), peliculas[i].getEdadMinima());
        }

        int opcion = leerEntero("Seleccione una película (1-10): ");

        if (opcion >= 1 && opcion <= 10) {
            Pelicula peliculaSeleccionada = peliculas[opcion - 1];
            sala.cambiarPelicula(peliculaSeleccionada);
            System.out.println("🎬 Película actual: " + peliculaSeleccionada.getTitulo());
        } else {
            System.out.println("❌ Opción inválida.");
        }
    }

    private static String obtenerGenero(Pelicula pelicula) {
        if (pelicula instanceof PeliculaAccion) return "ACCIÓN";
        if (pelicula instanceof PeliculaComedia) return "COMEDIA";
        if (pelicula instanceof PeliculaDrama) return "DRAMA";
        if (pelicula instanceof PeliculaTerror) return "TERROR";
        if (pelicula instanceof PeliculaInfantil) return "INFANTIL";
        return "GENERAL";
    }

    private static void venderBoleto() {
        if (sala.getPeliculaActual() == null) {
            System.out.println("❌ No hay película en cartelera. Primero seleccione una película.");
            return;
        }

        mostrarButacas();

        String nombreComprador = leerTexto("Ingrese el nombre del comprador: ");
        String fila = leerTexto("Ingrese la fila del asiento (Ej: A): ");
        int columna = leerEntero("Ingrese la columna del asiento: ");
        int edad = leerEntero("Ingrese la edad del cliente: ");

        try {
            boolean exito = sala.venderBoleto(fila, columna, edad, nombreComprador);
            if (exito) {
                System.out.println("🎉 ¡Boleto vendido exitosamente!");
            } else {
                System.out.println("❌ No se pudo vender el boleto.");
            }
        } catch (AsientoOcupadoException | AsientoInexistenteException | EdadNoPermitidaException e) {
            System.out.println("⚠️ " + e.getMessage());
        }
    }

    private static void liberarAsiento() {
        mostrarButacas();
        String fila = leerTexto("Ingrese la fila del asiento a liberar: ");
        int columna = leerEntero("Ingrese la columna del asiento a liberar: ");

        boolean exito = sala.liberarAsiento(fila, columna);
        if (exito)
            System.out.println("🎉 ¡Asiento liberado exitosamente!");
        else
            System.out.println("❌ El asiento no existe o ya estaba libre.");
    }

    private static void mostrarButacas() {
        System.out.println("\n=== ESTADO DE LA SALA ===");
        if (sala.getPeliculaActual() != null) {
            System.out.println("🎬 Película: " + sala.getTitulo());
        }
        System.out.println("📊 Ocupación: " + sala.contarAsientosOcupados() + "/" + sala.getTotalAsientos());

        // Agrupar por filas
        Map<Character, List<Asiento>> filas = new TreeMap<>();
        for (Map.Entry<String, Asiento> entry : sala.getButacasEnMap().entrySet()) {
            char fila = entry.getKey().charAt(0);
            filas.put(fila, new ArrayList<>());
            filas.get(fila).add(entry.getValue());
        }

        for (var entry : filas.entrySet()) {
            System.out.print(entry.getKey() + " ");
            for (Asiento a : entry.getValue()) {
                System.out.print(a.estaOcupado() ? "[X]" : "[O]");
            }
            System.out.println();
        }

        System.out.println("🪑 = Libre, ❌ = Ocupado\n");
    }

    private static void mostrarButacasDetalle() {
        System.out.println("\n=== DETALLE DE COMPRADORES ===");
        boolean hayOcupados = false;
        for (Map.Entry<String, Asiento> entry : sala.getButacasEnMap().entrySet()) {
            Asiento a = entry.getValue();
            if (a.estaOcupado()) {
                System.out.println(entry.getKey() + " → " + a.getNombreComprador());
                hayOcupados = true;
            }
        }
        if (!hayOcupados) System.out.println("❌ No hay asientos ocupados.");
    }

    private static void mostrarInfoPelicula() {
        if (sala.getPeliculaActual() != null) {
            System.out.println("\n📋 INFORMACIÓN DE LA PELÍCULA ACTUAL");
            sala.getPeliculaActual().mostrarSinopsis();
        } else {
            System.out.println("❌ No hay película en cartelera actualmente.");
        }
    }

    
    
    
    private static void reiniciarSala() {
        String confirmacion = leerTexto("⚠️ ¿Está seguro que desea liberar todos los asientos? (s/n): ");
        if (confirmacion.equalsIgnoreCase("s")) {
            sala.liberarTodosLosAsientos();
            System.out.println("✅ Todos los asientos han sido liberados.");
        } else {
            System.out.println("❌ Operación cancelada.");
        }
    }

    // 📘 Métodos auxiliares
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.println("❌ Ingrese un número válido.");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }
}
