import java.util.Scanner;

public class Ejercicio25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una palabra o expresion");
        String frase = sc.nextLine();
        String textoLimpio = quitarEspacios(frase.toLowerCase().replace('á', 'a').replace('é', 'e').replace('í', 'i').replace('ó', 'o').replace('ú', 'u'));
        if (palindromoRecursivo(textoLimpio)){
            System.out.println("Es palindromo");
        } else {
            System.out.println("No es palindromo");
        }
    }

    public static boolean palindromoRecursivo(String textoLimpio) {


        if (textoLimpio.length() == 0 || textoLimpio.length() == 1){
            return true;
        }
        if (textoLimpio.charAt(0) == textoLimpio.charAt(textoLimpio.length() -1 )) {
            return  palindromoRecursivo(textoLimpio.substring(1, textoLimpio.length() - 1));
        }
        return false;

    }

    public static String quitarEspacios(String original) {

        original = original.replace(" ", "");
        return original;
    }
}
