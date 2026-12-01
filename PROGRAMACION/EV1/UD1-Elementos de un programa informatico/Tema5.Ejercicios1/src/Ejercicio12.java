import java.util.Random;

public class Ejercicio12 {
    static void main(String[] args) {

    }
    public static int[] createRandom(int length, int min, int bound){
        Random r = new Random();
        int[] array = new int[length];
        for (int i = 0; i < array.length; i++) {
            array[i] = r.nextInt(bound) + min;
        }
        return array;
    }
    public static void showArray(int[] array){
        for (int a : array){
            System.out.print(a + " ");
        }
    }
    public static int find(int[] a, int search){
        for (int i = 0; i < a.length; i++) {
            if (a[i] == search){
                return i;
            }
        }
        return -1;
    }
    public static int find(int[] a, int search, int fromIndex){
        for (int i = fromIndex; i < a.length; i++) {
            if (a[i] == search){
                return i;
            }
        }
        return -1;
    }
    public static int getMin(int[] a){
        int min = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] < min){
                min = a[i];
            }
        }
        return min;
    }
    public static int getMax(int[] a){
        int max = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max){
                max = a[i];
            }
        }
        return max;
    }
    public static int getSum(int[] a){
        int suma = 0;
        for (int i = 0; i < a.length; i++) {
            suma += a[i];
        }
        return suma;
    }
    public static double getAvg(int[] a){
        return (double) getSum(a) / a.length;
    }
    public static double[] getStats(int[] a){
        int suma = 0;
        int min = a[0];
        int max = a[0];
        for (int i = 0; i < a.length; i++) {
            suma += a[i];

        }
    }
}
