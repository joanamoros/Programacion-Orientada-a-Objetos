package ruleta;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static Scanner scanner;
    
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        
        System.out.println("-----------------------------------------------------------");
        System.out.println("|     BIENVENIDO AL JUEGO DE LA RULETA DE LA FORTUNA      |");
        System.out.println("-----------------------------------------------------------");
        
        // Autenticación del jugador
        Jugador jugador = autenticarJugador();
        if (jugador == null) {
            System.out.println("Acceso denegado. ¡Hasta la próxima!");
            return;
        }
        
        // Configuración del juego
        configurarJuego(jugador);
        
        // Jugar partidas
        jugarPartidas(jugador);
        
        scanner.close();
    }
    
    private static Jugador autenticarJugador() {
        System.out.println("\n--- AUTENTICACIÓN ---");
        System.out.println("1. Iniciar sesión");
        System.out.println("2. Registrarse");
        System.out.println("3. Jugar como invitado");
        
        int opcion = solicitarNumero("Seleccione una opción (1-3): ");
        
        switch(opcion) {
            case 1:
                return iniciarSesion();
            case 2:
                return registrarJugador();
            case 3:
                return Jugador.crearInvitado();
            default:
                System.out.println("Opción no válida.");
                return null;
        }
    }
    
    private static Jugador iniciarSesion() {
        String alias = solicitarDato("Introduce tu alias: ");
        String password = solicitarDato("Introduce tu contraseña: ");
        
        Jugador jugador = Jugador.buscarJugador(alias, password);
        if (jugador != null) {
            System.out.println("¡Bienvenido de nuevo, " + alias + "!");
            return jugador;
        } else {
            System.out.println("Credenciales incorrectas.");
            return null;
        }
    }
    
    private static Jugador registrarJugador() {
        String alias = solicitarDato("Introduce tu alias: ");
        
        if (Jugador.existeJugador(alias)) {
            System.out.println("El alias ya está en uso.");
            return null;
        }
        
        String nombre = solicitarDato("Introduce tu nombre: ");
        String password = "";
        boolean passwordValido = false;
        
        while (!passwordValido) {
            password = solicitarDato("Introduce tu contraseña (mínimo 6 caracteres): ");
            if (password.length() >= 6) {
                passwordValido = true;
            } else {
                System.out.println("La contraseña debe tener al menos 6 caracteres.");
            }
        }
        
        LocalDate fechaNacimiento = null;
        boolean fechaValida = false;
        
        while (!fechaValida) {
            try {
                String fechaStr = solicitarDato("Introduce tu fecha de nacimiento (dd/MM/yyyy): ");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                fechaNacimiento = LocalDate.parse(fechaStr, formatter);
                
                if (!fechaNacimiento.isAfter(LocalDate.now())) {
                    fechaValida = true;
                } else {
                    System.out.println("La fecha no puede ser futura.");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Formato de fecha incorrecto. Usa dd/MM/yyyy");
            }
        }
        
        Jugador jugador = new Jugador(alias, password, fechaNacimiento);
        jugador.setNombre(nombre);
        
        // Verificar edad mínima
        if (!jugador.comprobarEdad()) {
            System.out.println("Debes tener al menos 10 años para jugar.");
            return null;
        }
        
        Jugador.agregarJugador(jugador);
        System.out.println("¡Registro completado! Bienvenido, " + alias);
        return jugador;
    }
    
    private static void configurarJuego(Jugador jugador) {
        System.out.println("\n--- CONFIGURACIÓN DEL JUEGO ---");
        
        // Seleccionar nivel
        boolean nivelValido = false;
        while (!nivelValido) {
            String nivelStr = solicitarDato("Selecciona nivel (NOVATO/MEDIO/EXPERTO): ").toUpperCase();
            try {
                Nivel nivel = Nivel.valueOf(nivelStr);
                jugador.setNivel(nivel);
                nivelValido = true;
            } catch (IllegalArgumentException e) {
                System.out.println("Nivel no válido. Usa NOVATO, MEDIO o EXPERTO.");
            }
        }
        
        // Número de partidas
        int numPartidas = solicitarNumero("¿Cuántas partidas deseas jugar? (por defecto 3): ");
        if (numPartidas <= 0) {
            numPartidas = 3;
        }
        jugador.setNumeroPartidas(numPartidas);
        
        System.out.println("Configuración completada. ¡Buena suerte!");
    }
    
    private static void jugarPartidas(Jugador jugador) {
        int partidasGanadas = 0;
        int puntuacionTotal = 0;
        
        for (int i = 1; i <= jugador.getNumeroPartidas(); i++) {
            System.out.println("\n=== PARTIDA " + i + " ===");
            boolean ganada = jugarPartida(jugador);
            if (ganada) {
                partidasGanadas++;
            }
        }
        
        System.out.println("\n=== RESULTADOS FINALES ===");
        System.out.println("Partidas jugadas: " + jugador.getNumeroPartidas());
        System.out.println("Partidas ganadas: " + partidasGanadas);
        System.out.println("Partidas perdidas: " + (jugador.getNumeroPartidas() - partidasGanadas));
    }
    
    private static boolean jugarPartida(Jugador jugador) {
        JuegoRuletaFortuna juego = new JuegoRuletaFortuna(jugador.getNivel());
        
        System.out.println("Frase a adivinar: " + juego.getPanelMostrado());
        System.out.println("Nivel: " + juego.getNivel());
        
        while (juego.puedeSeguirJugando()) {
            mostrarEstadoJuego(juego);
            
            System.out.println("\n--- MENÚ DE JUEGO ---");
            System.out.println("1. Tirar ruleta y probar consonante");
            System.out.println("2. Comprar vocal (30 puntos)");
            System.out.println("3. Resolver frase");
            
            int opcion = solicitarNumero("Selecciona una opción (1-3): ");
            
            switch(opcion) {
                case 1:
                    jugarTurnoConsonante(juego);
                    break;
                case 2:
                    jugarTurnoVocal(juego);
                    break;
                case 3:
                    if (intentarResolver(juego)) {
                        System.out.println("¡Felicidades! Has resuelto la frase.");
                        return true;
                    }
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        
        if (juego.esGanador()) {
            System.out.println("¡Enhorabuena! Has adivinado la frase: " + juego.getFraseSecreta());
            return true;
        } else {
            System.out.println("¡Se acabaron los intentos! La frase era: " + juego.getFraseSecreta());
            return false;
        }
    }
    
    private static void mostrarEstadoJuego(JuegoRuletaFortuna juego) {
        System.out.println("\n--- ESTADO ACTUAL ---");
        System.out.println("Panel: " + juego.getPanelMostrado());
        System.out.println("Puntuación: " + juego.getPuntuacion());
        System.out.println("Intentos restantes: " + juego.getIntentosRestantes());
        System.out.println("Vocales compradas: " + juego.getVocalesCompradas());
        System.out.println("Consonantes usadas: " + juego.getConsonantesUsadas());
    }
    
    private static void jugarTurnoConsonante(JuegoRuletaFortuna juego) {
        char consonante = solicitarCaracter("Introduce una consonante: ");
        
        if (!Caracter.esConsonante(consonante)) {
            System.out.println("Eso no es una consonante válida.");
            return;
        }
        
        if (juego.probarConsonante(consonante)) {
            System.out.println("Has probado la consonante: " + consonante);
            if (juego.esPerdedor()) {
                System.out.println("¡Bancarrota o sin intentos!");
            }
        } else {
            System.out.println("Consonante ya usada o no válida.");
        }
    }
    
    private static void jugarTurnoVocal(JuegoRuletaFortuna juego) {
        if (!juego.puedeComprarVocal()) {
            System.out.println("No tienes suficientes puntos para comprar una vocal (necesitas 30).");
            return;
        }
        
        char vocal = solicitarCaracter("Introduce una vocal (30 puntos): ");
        
        if (!Caracter.esVocal(vocal)) {
            System.out.println("Eso no es una vocal válida.");
            return;
        }
        
        if (juego.comprarVocal(vocal)) {
            System.out.println("Has comprado la vocal: " + vocal);
        } else {
            System.out.println("No se pudo comprar la vocal.");
        }
    }
    
    private static boolean intentarResolver(JuegoRuletaFortuna juego) {
        String intento = solicitarDato("Introduce tu solución: ");
        return intento.equalsIgnoreCase(juego.getFraseSecreta());
    }
    
    private static String solicitarDato(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }
    
    private static int solicitarNumero(String mensaje) {
        while (true) {
            try {
                String input = solicitarDato(mensaje);
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Por favor, introduce un número válido.");
            }
        }
    }
    
    private static char solicitarCaracter(String mensaje) {
        while (true) {
            String input = solicitarDato(mensaje);
            if (input.length() == 1) {
                return input.charAt(0);
            } else {
                System.out.println("Por favor, introduce solo un carácter.");
            }
        }
    }
}