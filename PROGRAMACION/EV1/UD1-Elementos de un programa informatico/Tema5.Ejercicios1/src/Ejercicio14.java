import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio14 {
    static void main(String[] args) {
        String[] huesca = {
                "Jaca", "Barbastro", "Monzón", "Fraga", "Sabiñánigo",
                "Aínsa", "Benasque", "Graus", "Binéfar", "Sariñena"
        };

        String[] teruel = {
                "Alcañiz", "Cella", "Albarracín", "Calamocha", "Andorra",
                "Utrillas", "Mora de Rubielos", "Valderrobres", "Calanda", "Monreal del Campo"
        };

        String[] zaragoza = {
                "Calatayud", "Ejea de los Caballeros", "Tarazona", "Caspe", "Utebo",
                "Cariñena", "Daroca", "Borja", "La Almunia de Doña Godina", "Zuera"
        };

        Scanner sc = new Scanner(System.in);
        System.out.println("Elige una provincia");
        System.out.println("(1-Huesca, 2-Teruel, 3-Zaragoza)");
        int decision = sc.nextInt();
        switch (decision) {
            case 1:
                Arrays.sort(huesca);
                for (String pueblo : huesca) {
                    System.out.print(pueblo + " ");
                }
                break;
            case 2:
                Arrays.sort(teruel);
                for (String pueblo : teruel) {
                    System.out.print(pueblo + " ");
                }
                break;
            case 3:
                Arrays.sort(zaragoza);
                for (String pueblo : zaragoza) {
                    System.out.print(pueblo + " ");
                }
                break;
        }
        System.out.println("\n" + "Elige una provincia");
        System.out.println("(1-Huesca, 2-Teruel, 3-Zaragoza)");
        decision = sc.nextInt();
        System.out.println("Numero de pueblos que vas a introducir: ");
        int numeroPueblos = sc.nextInt();
        sc.nextLine();
        String[] pueblosAnadir = new String[numeroPueblos];

        switch (decision) {
            case 1:
                for (int i = 0; i < numeroPueblos; i++) {
                    System.out.println("Pueblo numero: " + (i + 1));
                    pueblosAnadir[i] = sc.nextLine();
                    boolean repetido = false;
                    for (int j = 0; j < huesca.length; j++) {
                        if (pueblosAnadir[i].equalsIgnoreCase(huesca[j])) {
                            repetido = true;
                            break;
                        }
                    }
                    if (!repetido) {
                        huesca = Arrays.copyOf(huesca, huesca.length + 1);
                        huesca[huesca.length - 1] = pueblosAnadir[i];
                    }
                }
                break;
            case 2:
                for (int i = 0; i < numeroPueblos; i++) {
                    System.out.println("Pueblo numero: " + (i + 1));
                    pueblosAnadir[i] = sc.nextLine();
                    boolean repetido = false;
                    for (int j = 0; j < teruel.length; j++) {
                        if (pueblosAnadir[i].equalsIgnoreCase(teruel[j])) {
                            repetido = true;
                            break;
                        }
                    }
                    if (!repetido) {
                        teruel = Arrays.copyOf(teruel, teruel.length + 1);
                        teruel[teruel.length - 1] = pueblosAnadir[i];
                    }
                }
                break;
            case 3:
                for (int i = 0; i < numeroPueblos; i++) {
                    System.out.println("Pueblo numero: " + (i + 1));
                    pueblosAnadir[i] = sc.nextLine();
                    boolean repetido = false;
                    for (int j = 0; j < zaragoza.length; j++) {
                        if (pueblosAnadir[i].equalsIgnoreCase(zaragoza[j])) {
                            repetido = true;
                            break;
                        }
                    }
                    if (!repetido) {
                        zaragoza = Arrays.copyOf(zaragoza, zaragoza.length + 1);
                        zaragoza[zaragoza.length - 1] = pueblosAnadir[i];
                    }
                }
                break;
        }

        String[] pueblos = new String[huesca.length + zaragoza.length + teruel.length];
        int pos = 0;
        for (int i = 0; i < huesca.length; i++) {
            pueblos[pos] = huesca[i];
            pos++;
        }
        for (int i = 0; i < teruel.length; i++) {
            pueblos[pos] = teruel[i];
            pos++;
        }
        for (int i = 0; i < zaragoza.length; i++) {
            pueblos[pos] = zaragoza[i];
            pos++;
        }
        Arrays.sort(pueblos);
        for (String p : pueblos){
            System.out.print(p + " ");
        }
    }
}
