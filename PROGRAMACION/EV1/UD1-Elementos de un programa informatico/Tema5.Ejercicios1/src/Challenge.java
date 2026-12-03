
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Challenge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el nombre del torneo (puede llevar espacios sobrantes y mayúsculas mezcladas, por ejemplo: \"  copa de java  \").");
        String nombreTorneo = sc.nextLine();
        String nombreTorneoFormatoTitulo = formatoTitulo(nombreTorneo);
        System.out.println("Dime las puntuaciones en una sola línea separadas por comas (por ejemplo: \" 120, 85, 250, 90, 310 \").");
        String puntuaciones = sc.nextLine();
        int[] puntuacionesCorregidas = trocearPuntuaciones(puntuaciones);

        Arrays.sort(puntuacionesCorregidas);
        System.out.println(Arrays.toString(puntuacionesCorregidas));
        System.out.println();
        System.out.println("Dime una puntuacion que quieras buscar: ");
        int busqueda = sc.nextInt();
        sc.nextLine();
        int pos = Arrays.binarySearch(puntuacionesCorregidas, busqueda);

        if (pos < 0) {
            System.out.println("No se encuentra en la lista");
        } else {
            pos++;
            System.out.println("Esta en la posicion: " + pos);
        }
        double media = mediaPuntuaciones(puntuacionesCorregidas);

        ArrayList<Integer> puntuacionesMayoresALaMedia = new ArrayList<>();

        for (int i = 0; i < puntuacionesCorregidas.length; i++) {
            if (puntuacionesCorregidas[i] > media){
                puntuacionesMayoresALaMedia.add(puntuacionesCorregidas[i]);
            }
        }
        for (Integer p : puntuacionesMayoresALaMedia){
            System.out.println("Media: " + media + " | Clasificados (" + puntuacionesMayoresALaMedia.size() + "): " + puntuacionesMayoresALaMedia);
        }

        System.out.println("Dime la fecha del torneo en formato ISO yyyy-MM-dd (por ejemplo: \"2026-12-20\").");
        String fecha = sc.nextLine();

    }

    public static String formatoTitulo(String nombreTorneo) {
        nombreTorneo = nombreTorneo.trim();
        String[] nombreTorneoSplit = nombreTorneo.split("\\s+");
        StringBuilder resultado = new StringBuilder();
        for (String s : nombreTorneoSplit) {
            if (!s.isEmpty()) {
                String primera = s.substring(0, 1).toUpperCase();
                String resto = s.substring(1).toLowerCase();
                resultado.append(primera).append(resto).append(" ");
            }
        }
        return resultado.toString().trim();
    }

    public static int[] trocearPuntuaciones(String puntuacionesString) {
        String[] puntuacionesSplit = puntuacionesString.replace(" ", "").split(",");
        int[] puntuaciones = new int[puntuacionesSplit.length];
        for (int i = 0; i < puntuacionesSplit.length; i++) {
            puntuaciones[i] = Integer.parseInt(puntuacionesSplit[i]);
        }
        return puntuaciones;
    }

    public static double mediaPuntuaciones(int[] puntuaciones) {
        double suma = 0;
        for (int i = 0; i < puntuaciones.length; i++) {
            suma += puntuaciones[i];
        }
        return suma / puntuaciones.length;
    }
    public static String generarCodigoTorneo (String nombreTorneo, int[] puntuaciones){
        String tresPrimerasLetras = nombreTorneo.replace(" ", "").substring(0,3).toUpperCase().trim();
        int puntuacionMasAlta = puntuaciones[puntuaciones.length-1];
        String puntuacionMasAltaString = String.valueOf(puntuacionMasAlta);
        String puntuacionMasAltaReverse = new StringBuilder(puntuacionMasAltaString).reverse().toString();
        StringBuilder resultado = new StringBuilder();
        return resultado.append(tresPrimerasLetras).append("-").append(puntuacionMasAltaReverse).toString();

    }
}
