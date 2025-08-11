package ruleta;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

public class Jugador {
    private String alias;
    private String password;
    private String nombre;
    private LocalDate fechaNacimiento;
    private int numeroPartidas;
    private Nivel nivel;
    
    private static ArrayList<Jugador> jugadores = new ArrayList<>();
    
    // Constructor por defecto
    public Jugador() {
        this.numeroPartidas = 3; // Por defecto
    }
    
    // Constructor con parámetros obligatorios
    public Jugador(String alias, String password, LocalDate fechaNacimiento) {
        this.alias = alias;
        this.setPassword(password);
        this.fechaNacimiento = fechaNacimiento;
        this.numeroPartidas = 3; // Por defecto
    }
    
    // Getters y Setters
    public String getAlias() {
        return alias;
    }
    
    public void setAlias(String alias) {
        this.alias = alias;
    }
    
    public String getPassword() {
        return password;
    }
    
    public boolean setPassword(String password) {
        if (password != null && password.length() >= 6) {
            this.password = password;
            return true;
        }
        return false;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    
    public boolean setFechaNacimiento(LocalDate fechaNacimiento) {
        LocalDate hoy = LocalDate.now();
        if (fechaNacimiento != null && !fechaNacimiento.isAfter(hoy)) {
            this.fechaNacimiento = fechaNacimiento;
            return true;
        }
        return false;
    }
    
    public int getNumeroPartidas() {
        return numeroPartidas;
    }
    
    public void setNumeroPartidas(int numeroPartidas) {
        if (numeroPartidas > 0) {
            this.numeroPartidas = numeroPartidas;
        } else {
            this.numeroPartidas = 3; // Valor por defecto
        }
    }
    
    public Nivel getNivel() {
        return nivel;
    }
    
    public void setNivel(Nivel nivel) {
        this.nivel = nivel != null ? nivel : Nivel.NOVATO; // Por defecto
    }
    
    // Métodos de validación
    public boolean comprobarEdad() {
        if (fechaNacimiento != null) {
            LocalDate hoy = LocalDate.now();
            Period periodo = Period.between(fechaNacimiento, hoy);
            return periodo.getYears() >= 10;
        }
        return false;
    }
    
    // Gestión de jugadores
    public static void agregarJugador(Jugador jugador) {
        if (jugador != null && jugador.getAlias() != null) {
            jugadores.add(jugador);
        }
    }
    
    public static boolean existeJugador(String alias) {
        if (alias == null) return false;
        
        for (Jugador jugador : jugadores) {
            if (alias.equals(jugador.getAlias())) {
                return true;
            }
        }
        return false;
    }
    
    public static Jugador buscarJugador(String alias, String password) {
        if (alias == null || password == null) return null;
        
        for (Jugador jugador : jugadores) {
            if (alias.equals(jugador.getAlias()) && password.equals(jugador.getPassword())) {
                return jugador;
            }
        }
        return null;
    }
    
    // Método para jugador invitado
    public static Jugador crearInvitado() {
        Jugador invitado = new Jugador("invitado", "invitado", LocalDate.now().minusYears(20));
        invitado.setNivel(Nivel.NOVATO);
        return invitado;
    }
}