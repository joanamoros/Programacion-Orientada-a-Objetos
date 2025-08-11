package ruleta;

import java.util.Random;
import java.util.ArrayList;
import java.util.Arrays;

public class Frase {
    
    private static final ArrayList<String> frasesNovato = new ArrayList<>(Arrays.asList(
        "mi barba tiene tres pelos",
        "estadio del camp nou", 
        "programacion en java"
    ));
    
    private static final ArrayList<String> frasesMedio = new ArrayList<>(Arrays.asList(
        "no dejes para mañana lo que puedas hacer hoy",
        "medicina alternativa tu saliva en mi saliva",
        "hay catorce montañas de mas de ocho mil metros"
    ));
    
    private static final ArrayList<String> frasesExperto = new ArrayList<>(Arrays.asList(
        "no intentes convertirte en un hombre de exito sino en un hombre de valor",
        "Leo Messi ha ganado tanto el mundial como la copa america",
        "por lo que parece las asignaturas mas complicadas de segundo son redes y sistemas operativos"
    ));
    
    private static Random random = new Random();
    
    public static String dameFrase(Nivel nivel) {
        ArrayList<String> frasesSeleccionadas;
        
        switch(nivel) {
            case NOVATO:
                frasesSeleccionadas = frasesNovato;
                break;
            case MEDIO:
                frasesSeleccionadas = frasesMedio;
                break;
            case EXPERTO:
                frasesSeleccionadas = frasesExperto;
                break;
            default:
                frasesSeleccionadas = frasesNovato;
                break;
        }
        
        int indiceAleatorio = random.nextInt(frasesSeleccionadas.size());
        return frasesSeleccionadas.get(indiceAleatorio);
    }
}