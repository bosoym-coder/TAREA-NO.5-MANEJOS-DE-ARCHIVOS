import java.io.*;

public class EscribirArchivo {
    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("archivo.txt");
            PrintWriter pw = new PrintWriter(writer);

            for (int i = 1; i <= 5; i++) {
                pw.println("Linea " + i);
            }

            pw.close();
            writer.close();

            System.out.println("Datos escritos correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}