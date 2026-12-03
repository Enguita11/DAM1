import java.util.Scanner;

public class NumeroCarmico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("inicio: ");
        int inicio = sc.nextInt();
        System.out.println("fin: ");
        int fin = sc.nextInt();
        if (inicio <= 0 || fin <= 0 || inicio > fin) {
            System.out.println("Error: ambos números deben ser positivos y el inicio menor o igual que el fin.");
            sc.close();
            return;
        }
        int contador = 0;
        for (int i = inicio; i <= fin; i++) {
            if (esCarmico(i)) {
                System.out.print(i + " ");
                contador++;
            }
        }
        System.out.println();
        System.out.print("Numero de carmicos enconctrados: " + contador);
        sc.close();
    }

    public static boolean esCarmico(int n) {
        while (n >= 10) {
            if (n == 13 || n == 14 || n == 16 || n == 19) {
                return true;
            }
            int suma = 0;
            while (n > 0) {
                suma += n % 10;
                n /= 10;
            }
            n = suma;
        }
        return false;
    }
}

