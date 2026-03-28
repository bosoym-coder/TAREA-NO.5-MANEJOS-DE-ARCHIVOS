import java.io.*;

public class EscribirAppend {
    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("archivo.txt", true);
            PrintWriter pw = new PrintWriter(writer);

            pw.println("Nueva linea agregada");

            pw.close();
            writer.close();

            System.out.println("Texto agregado");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}