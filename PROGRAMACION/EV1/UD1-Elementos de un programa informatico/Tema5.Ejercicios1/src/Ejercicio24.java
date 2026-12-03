import java.util.Scanner;

public class Ejercicio24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Dime una palabra y te dire si es capicúa: ");
        String palabra = sc.nextLine();
        String textoLimpio = quitarEspacios(palabra.toLowerCase().replace('á', 'a').replace('é', 'e').replace('í', 'i').replace('ó', 'o').replace('ú', 'u'));
        StringBuilder palabraReverse = new StringBuilder(textoLimpio);
        String palabraReverseString = palabraReverse.reverse().toString();

        if (textoLimpio.equals(palabraReverseString)) {
            System.out.println("Es capicua");
        } else {
            System.out.println("No es capicua");
        }
        sc.close();
    }
    public static String quitarEspacios(String original){

        original = original.replace(" ", "");
        return original;
    }
}
