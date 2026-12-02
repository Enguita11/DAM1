public class Ejercicio17 {
    static void main(String[] args) {
        String saludo = "Hola mundo";
        System.out.println(quitarEspacios(saludo));
    }
    public static String quitarEspacios(String s){

        String saludo = s.replace(" ", "");
        return saludo;
    }
}
