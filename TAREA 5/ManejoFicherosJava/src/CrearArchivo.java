import java.io.File;
import java.io.IOException;

public class CrearArchivo {
    public static void main(String[] args) {

        File archivo = new File("archivo.txt");

        try {
            if (archivo.createNewFile()) {
                System.out.println("Archivo creado correctamente");
            } else {
                System.out.println("El archivo ya existe");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}