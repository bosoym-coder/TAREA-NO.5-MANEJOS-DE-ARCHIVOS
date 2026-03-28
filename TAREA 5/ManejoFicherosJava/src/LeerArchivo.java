import java.io.*;

public class LeerArchivo {
    public static void main(String[] args) {

        try {
            FileReader reader = new FileReader("archivo.txt");
            BufferedReader br = new BufferedReader(reader);

            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }

            br.close();
            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}