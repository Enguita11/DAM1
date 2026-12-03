import java.util.Scanner;

public class Ejercicio22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una frase: ");
        String frase = sc.nextLine();
        mostrarModos(frase);
    }

    public static void mostrarModos(String frase) {
        frase = frase.trim();

        String[] fraseSeparada = frase.split(" ");
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < fraseSeparada.length; i++) {
            String primera = fraseSeparada[i].substring(0, 1).toUpperCase();
            String resto = fraseSeparada[i].substring(1).toLowerCase();
            resultado.append(primera).append(resto).append(" ");
        }
        fraseSeparada = new String[]{resultado.toString().trim()};
        for (String fs: fraseSeparada){
            System.out.println(fs + " ");
        }
        System.out.println(frase.toUpperCase());
        System.out.println(frase.toLowerCase());
    }
}
