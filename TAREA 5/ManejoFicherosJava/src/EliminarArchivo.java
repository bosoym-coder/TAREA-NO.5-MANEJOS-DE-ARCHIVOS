import java.io.File;

public class EliminarArchivo {
    public static void main(String[] args) {

        File archivo = new File("archivo.txt");

        if (archivo.exists()) {
            if (archivo.delete()) {
                System.out.println("Archivo eliminado");
            } else {
                System.out.println("No se pudo eliminar");
            }
        } else {
            System.out.println("El archivo no existe");
        }
    }
}