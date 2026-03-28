package Tarea;
import java.io.File;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la ruta del fichero a borrar: ");
        String ruta = sc.nextLine();

        File f = new File(ruta);

        if (!f.exists()) {
            System.out.println("El fichero no existe.");
        } else if (f.delete()) {
            System.out.println("Fichero eliminado correctamente.");
        } else {
            System.out.println("No se pudo eliminar el fichero.");
        }

        sc.close();
    }
}

