public class Ejercicio16 {
    public static void main(String[] args) {
        int num = 125;
        int numN = -26;
        System.out.println(reverse(num));
        System.out.println(reverse(numN));

    }
    public static int reverse(int num){
        boolean esNegativo = false;
        if(num < 0){
            esNegativo = true;
            num = Math.abs(num);
        }
        String texto = String.valueOf(num);
        String invertido = new StringBuilder(texto).reverse().toString();
        num = Integer.parseInt(invertido);
        if (esNegativo){
            return num *-1;
        }
        return num;
    }
}
