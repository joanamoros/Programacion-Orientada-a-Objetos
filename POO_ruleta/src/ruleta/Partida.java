package ruleta;

public class Partida {
    private Jugador jugador;
    private int numeroPartidas;
    private int puntuacionTotal;
    private int puntuacionActual;
    
    // Constructor por defecto
    public Partida() {
        this.numeroPartidas = 3;
        this.puntuacionTotal = 0;
        this.puntuacionActual = 0;
    }
    
    // Constructor con jugador
    public Partida(Jugador jugador) {
        this.jugador = jugador;
        this.numeroPartidas = jugador.getNumeroPartidas();
        this.puntuacionTotal = 0;
        this.puntuacionActual = 0;
    }
    
    // Getters y Setters
    public Jugador getJugador() {
        return jugador;
    }
    
    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }
    
    public int getNumeroPartidas() {
        return numeroPartidas;
    }
    
    public void setNumeroPartidas(int numeroPartidas) {
        this.numeroPartidas = numeroPartidas > 0 ? numeroPartidas : 3;
    }
    
    public int getPuntuacionTotal() {
        return puntuacionTotal;
    }
    
    public void setPuntuacionTotal(int puntuacionTotal) {
        this.puntuacionTotal = puntuacionTotal >= 0 ? puntuacionTotal : 0;
    }
    
    public int getPuntuacionActual() {
        return puntuacionActual;
    }
    
    public void setPuntuacionActual(int puntuacionActual) {
        this.puntuacionActual = puntuacionActual >= 0 ? puntuacionActual : 0;
    }
    
    public void agregarPuntos(int puntos) {
        if (puntos > 0) {
            this.puntuacionActual += puntos;
            this.puntuacionTotal += puntos;
        }
    }
    
    public void reiniciarPuntuacionActual() {
        this.puntuacionActual = 0;
    }
}