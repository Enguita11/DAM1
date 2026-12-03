import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una frase");
        String frase = sc.nextLine();

        String[] fraseFormat = frase.toLowerCase().trim().split("\\s+");
        Arrays.sort(fraseFormat);
        fraseFormat=formatearPalabras(fraseFormat);
        for (String f: fraseFormat){
            System.out.print(f + " ");
        }
    }
    public static String[] formatearPalabras(String[] frase){

        String[] fraseFormat = new String[frase.length];
        int i = 0;
        for (int j = 0; j < frase.length; j++) {
            StringBuilder frasecilla = new StringBuilder();
            String primera = frase[j].substring(0,1).toUpperCase();
            String ultima = frase[j].substring(frase[j].length()-1).toUpperCase();
            String resto = frase[j].substring(1,frase[j].length()-1);
            fraseFormat[j] = frasecilla.append(primera).append(resto).append(ultima).toString();
        }
        return fraseFormat;
    }
}
