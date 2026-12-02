public class Ejercicio15 {
    static void main(String[] args) {
        String holaMundo = "Hola mundo";
        System.out.println(reverse(holaMundo));
    }
    public static String reverse(String saludo){
        return new StringBuilder(saludo).reverse().toString();
    }

}
