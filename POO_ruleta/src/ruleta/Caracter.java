package ruleta;

public class Caracter {
    
    private static final String VOCALES = "aeiouAEIOU";
    private static final String CONSONANTES = "bcdfghjklmnñpqrstvwxyzBCDFGHJKLMNÑPQRSTVWXYZ";
    
    public static boolean esVocal(char caracter) {
        return VOCALES.indexOf(caracter) != -1;
    }
    
    public static boolean esConsonante(char caracter) {
        return CONSONANTES.indexOf(caracter) != -1;
    }
}
