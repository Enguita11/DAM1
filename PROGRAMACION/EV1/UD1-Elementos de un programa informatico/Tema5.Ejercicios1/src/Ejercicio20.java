import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una frase: ");
        String frase = sc.nextLine();
        buscarEses(frase);
    }
    public static void buscarEses(String frase){
        frase = frase.toLowerCase();
        int contadorS = 0;
        ArrayList<Integer> pos = new ArrayList<>();
        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == 's'){
                contadorS += 1;
                pos.add(i);
            }
        }
        System.out.println("Numero de s: " + contadorS);
        for (int s : pos){
            System.out.println("Posiciones de las s: " + s);
        }
    }
}
