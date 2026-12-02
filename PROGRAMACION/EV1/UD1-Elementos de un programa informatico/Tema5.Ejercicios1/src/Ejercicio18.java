import java.util.ArrayList;
import java.util.Arrays;

public class Ejercicio18 {
    static void main(String[] args) {
        String saludo = "Hola mundo";
        String[] saludoSplit = separarPalabras(saludo);
        System.out.println(Arrays.toString(saludoSplit));
    }
    public static String[] separarPalabras(String s){
        String[] saludo = s.split(" ");
        return saludo;
    }
}
