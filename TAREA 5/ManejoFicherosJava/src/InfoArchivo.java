import java.io.File;

public class InfoArchivo {
    public static void main(String[] args) {

        File fichero = new File("archivo.txt");

        if (fichero.exists()) {
            System.out.println("Nombre: " + fichero.getName());
            System.out.println("Ruta: " + fichero.getPath());
            System.out.println("Ruta absoluta: " + fichero.getAbsolutePath());
            System.out.println("Permiso lectura: " + fichero.canRead());
            System.out.println("Permiso escritura: " + fichero.canWrite());
            System.out.println("Tamaño: " + fichero.length());
        } else {
            System.out.println("No existe el archivo");
        }
    }
}