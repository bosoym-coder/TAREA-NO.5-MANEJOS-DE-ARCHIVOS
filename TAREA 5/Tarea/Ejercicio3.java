package Tarea;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        String ruta = "Restaurants.csv";
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del restaurante: ");
        String nombre = sc.nextLine();
        System.out.print("Dirección: ");
        String direccion = sc.nextLine();
        System.out.print("Ciudad: ");
        String ciudad = sc.nextLine();
        System.out.print("Estado: ");
        String estado = sc.nextLine();
        System.out.print("Código postal: ");
        String cp = sc.nextLine();

        String nuevaLinea = nombre + "," + direccion + "," + ciudad + "," + estado + "," + cp;

        try (FileWriter fw = new FileWriter(ruta, true)) {
            fw.write("\n" + nuevaLinea);
            System.out.println("Datos añadidos correctamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero: " + e.getMessage());
        }

        sc.close();
    }
}