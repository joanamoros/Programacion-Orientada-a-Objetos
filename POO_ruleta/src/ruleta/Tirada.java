package ruleta;

import java.util.Random;

public class Tirada {
    
    private static Random random = new Random();
    private static final int[] VALORES = {0, 10, 20, 30, 40};
    
    public static int tirar() {
        int indice = random.nextInt(VALORES.length);
        return VALORES[indice];
    }
}