import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una frase");
        String frase = sc.nextLine().trim().toLowerCase();
        if (frase.isEmpty()){
            System.out.println("No has introducido nada");
            sc.close();
            return;
        }
        String[] fraseSplit = frase.split(" ");
        Arrays.sort(fraseSplit);
        System.out.println(Arrays.toString(fraseSplit));

        String[] fraseFormat = formatearPalabras(fraseSplit);
        for (String p : fraseFormat) {
            System.out.print(p + " ");
        }
    }

    public static String[] formatearPalabras(String[] frase) {

        String[] palabrasFormateadas = new String[frase.length];
        for (int i = 0; i < frase.length; i++) {
            StringBuilder palabras = new StringBuilder();
            String letraFinal = frase[i].substring(frase[i].length() - 1, frase[i].length()).toUpperCase();
            String resto = frase[i].substring(0, frase[i].length() - 1);
            palabrasFormateadas[i] = palabras.append(resto).append(letraFinal).toString();
        }

        return palabrasFormateadas;
    }
}
