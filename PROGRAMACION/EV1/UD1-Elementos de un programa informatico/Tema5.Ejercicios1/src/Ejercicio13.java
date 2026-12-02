import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio13 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cantidad de nombres: ");
        int cantidad = sc.nextInt();
        sc.nextLine();
        String[] nombres = new String[cantidad];
        for (int i = 0; i < nombres.length; i++) {
            System.out.println("Dime el nombre: ");
            nombres[i] = sc.nextLine();
        }
        Arrays.sort(nombres);
        for (String n : nombres){
            System.out.print(n + " ");
        }
    }
}
