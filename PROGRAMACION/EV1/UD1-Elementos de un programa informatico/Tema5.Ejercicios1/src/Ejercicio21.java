import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una frase: ");
        String frase = sc.nextLine();
        buscarAIndependiente(frase);
    }
    public static void buscarAIndependiente(String frase){
        frase = frase.toLowerCase().replace('á', 'a');
        int contadorA = 0;
        ArrayList<Integer> pos = new ArrayList<>();
        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == 'a'){
                pos.add(i);
                contadorA++;
            }
        }
        System.out.println("Numero de a: " + contadorA);
        for (int a : pos){
            System.out.println("Posiciones de las a: " + a);
        }

    }
}
