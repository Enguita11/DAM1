import java.util.Scanner;

public class NumeroCarmico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inicio: ");
        int inicio = sc.nextInt();
        System.out.println("Final: ");
        int fin = sc.nextInt();

        int cont = 0;

        for (int i = inicio; i <= fin; i++) {
            if (esCarmico(i)) {
                System.out.print(i + " ");
                cont++;
            }
        }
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

