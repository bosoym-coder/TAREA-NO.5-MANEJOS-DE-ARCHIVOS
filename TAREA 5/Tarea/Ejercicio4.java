package Tarea;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Ejercicio4 {
    public static void main(String[] args) {
        String origen = "Restaurants.csv";
        String destino = "Restaurants2.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(origen));
             BufferedWriter bw = new BufferedWriter(new FileWriter(destino))) {

            String linea = br.readLine();
            if (linea != null) {
                bw.write(linea);
            }

            while ((linea = br.readLine()) != null) {
                String[] campos = linea.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                if (campos.length >= 5 && !campos[4].trim().startsWith("6")) {
                    bw.newLine();
                    bw.write(linea);
                }
            }

            System.out.println("Fichero Restaurants2.csv creado correctamente.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}