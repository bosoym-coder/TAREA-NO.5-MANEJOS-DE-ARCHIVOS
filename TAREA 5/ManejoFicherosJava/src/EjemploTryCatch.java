import java.io.FileReader;

public class EjemploTryCatch {
    public static void main(String[] args) {

        try {
            FileReader reader = new FileReader("no_existe.txt");
        } catch (Exception e) {
            System.out.println("Ocurrió un error:");
            e.printStackTrace();
        } finally {
            System.out.println("Esto siempre se ejecuta");
        }
    }
}