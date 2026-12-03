public class Ejercicio23 {
    public static void main(String[] args) {
        String fichero = "/home/dam/Documents/UD05_Ejercicios.pdf";
        pathNombreExtension(fichero);
    }
    public static void pathNombreExtension(String fichero){
        int posPath = fichero.lastIndexOf("/");
        int posExtension = fichero.lastIndexOf(".");
        String path = fichero.substring(0,posPath+1);
        String nombreArchivo = fichero.substring(posPath+1, posExtension);
        String extension = fichero.substring(posExtension+1);
        System.out.println("Path: " + path);
        System.out.println("Nombre del archivo: " + nombreArchivo);
        System.out.println("Nombre de la extension: " + extension);
    }
}
