package ruleta;

import java.util.ArrayList;
import java.util.Arrays;

public class JuegoRuletaFortuna {
    private Nivel nivel;
    private String fraseSecreta;
    private char[] panel;
    private ArrayList<Character> vocalesCompradas;
    private ArrayList<Character> consonantesUsadas;
    private int intentosRestantes;
    private int puntuacion;
    
    // Constructor
    public JuegoRuletaFortuna(Nivel nivel) {
        this.nivel = nivel;
        this.vocalesCompradas = new ArrayList<>();
        this.consonantesUsadas = new ArrayList<>();
        this.puntuacion = 0;
        inicializarJuego();
    }
    
    private void inicializarJuego() {
        this.fraseSecreta = Frase.dameFrase(nivel);
        this.panel = crearPanel(fraseSecreta);
        
        switch(nivel) {
            case NOVATO:
                this.intentosRestantes = 10;
                break;
            case MEDIO:
                this.intentosRestantes = 8;
                break;
            case EXPERTO:
                this.intentosRestantes = 5;
                break;
        }
    }
    
    private char[] crearPanel(String frase) {
        char[] panel = new char[frase.length()];
        Arrays.fill(panel, '*');
        
        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == ' ') {
                panel[i] = ' ';
            }
        }
        return panel;
    }
    
    public boolean puedeComprarVocal() {
        return puntuacion >= 30;
    }
    
    public boolean comprarVocal(char vocal) {
        if (puedeComprarVocal() && Caracter.esVocal(vocal) && !vocalesCompradas.contains(vocal)) {
            puntuacion -= 30;
            vocalesCompradas.add(vocal);
            
            // Revelar la vocal en el panel
            for (int i = 0; i < fraseSecreta.length(); i++) {
                if (Character.toLowerCase(fraseSecreta.charAt(i)) == Character.toLowerCase(vocal)) {
                    panel[i] = fraseSecreta.charAt(i);
                }
            }
            return true;
        }
        return false;
    }
    
    public int tirarRuleta() {
        return Tirada.tirar();
    }
    
    public boolean probarConsonante(char consonante) {
        if (!Caracter.esConsonante(consonante) || consonantesUsadas.contains(consonante)) {
            return false;
        }
        
        consonantesUsadas.add(consonante);
        int puntuacionTirada = tirarRuleta();
        
        if (puntuacionTirada == 0) {
            // Bancarrota
            puntuacion = 0;
            intentosRestantes--;
            return true; // Aunque sea bancarrota, es un intento válido
        }
        
        boolean encontrada = false;
        int contador = 0;
        
        for (int i = 0; i < fraseSecreta.length(); i++) {
            if (Character.toLowerCase(fraseSecreta.charAt(i)) == Character.toLowerCase(consonante)) {
                panel[i] = fraseSecreta.charAt(i);
                contador++;
                encontrada = true;
            }
        }
        
        if (encontrada) {
            puntuacion += puntuacionTirada * contador;
        } else {
            intentosRestantes--;
        }
        
        return true;
    }
    
    public boolean esGanador() {
        for (char c : panel) {
            if (c == '*') {
                return false;
            }
        }
        return true;
    }
    
    public boolean esPerdedor() {
        return intentosRestantes <= 0;
    }
    
    public boolean puedeSeguirJugando() {
        return !esGanador() && !esPerdedor();
    }
    
    // Getters
    public String getPanelMostrado() {
        return new String(panel);
    }
    
    public String getFraseSecreta() {
        return fraseSecreta;
    }
    
    public int getIntentosRestantes() {
        return intentosRestantes;
    }
    
    public int getPuntuacion() {
        return puntuacion;
    }
    
    public ArrayList<Character> getVocalesCompradas() {
        return new ArrayList<>(vocalesCompradas);
    }
    
    public ArrayList<Character> getConsonantesUsadas() {
        return new ArrayList<>(consonantesUsadas);
    }
    
    public Nivel getNivel() {
        return nivel;
    }
}
