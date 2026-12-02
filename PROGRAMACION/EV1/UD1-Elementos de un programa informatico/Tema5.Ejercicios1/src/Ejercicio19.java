import java.util.Scanner;

public class Ejercicio19 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime numeros separados por comas");
        String numeros = sc.nextLine();
        System.out.println(sumaNumeros(numeros));
    }
    public static int sumaNumeros(String n){
        String[] numeros = n.split(",");
        int suma = 0;
        for (int i = 0; i < numeros.length; i++) {
            suma  += Integer.parseInt(numeros[i].trim());
        }
        return suma;
    }
}
