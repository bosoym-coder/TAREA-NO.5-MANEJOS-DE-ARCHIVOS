import java.io.*;
import java.util.*;

public class LibreriaArchivos {

    

    public static class Archivo implements Serializable {
        private static final long serialVersionUID = 1L;
        String titulo;
        String detalle;
        String genero;
        String tipo; // "Pelicula", "Musica", "PDF", "Foto", "Programa"

        public Archivo(String titulo, String detalle, String genero, String tipo) {
            this.titulo  = titulo;
            this.detalle = detalle;
            this.genero  = genero;
            this.tipo    = tipo;
        }

        @Override
        public String toString() {
            return "[" + tipo + "] " + titulo + " | " + detalle + " | " + genero;
        }
    }

   

    static List<Archivo> biblioteca = new ArrayList<>();
    static final String ARCHIVO_BINARIO = "biblioteca.dat";
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));



    public static void main(String[] args) {
        cargarDesdeBinario();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerInt("Seleccione su opcion");

            switch (opcion) {
                case 1: registrarArchivo();        break;
                case 2: borrarArchivo();           break;
                case 3: corregirArchivo();         break;
                case 4: listadoPorNumero();        break;
                case 5: listadoOrdenadoPorTitulo();break;
                case 6: buscarPorTitulo();         break;
                case 7: buscarPorNumero();         break;
                case 8: System.out.println("\nprograma completado!"); break;
                default: System.out.println("Opcion invalida. Intente de nuevo.");
            }

        } while (opcion != 8);
    }

   

    static void mostrarMenu() {
        System.out.println("\n============================================");
        System.out.println("          LIBRERIA DE ARCHIVOS              ");
        System.out.println("============================================");
        System.out.println(" 1. Registrar Datos o Informacion");
        System.out.println(" 2. Borrar Datos o Informacion");
        System.out.println(" 3. Corregir Datos o Informacion");
        System.out.println(" 4. Listado General por Numero");
        System.out.println(" 5. Listado Ordenado por Titulo");
        System.out.println(" 6. Buscar por Titulo");
        System.out.println(" 7. Buscar por Numero");
        System.out.println(" 8. Salir");
        System.out.println("============================================");
    }

    

    static void registrarArchivo() {
        try {
            int cantidad;
            do {
                cantidad = leerInt("Cuantos archivos desea registrar? (1-100)");
            } while (cantidad < 1 || cantidad > 100);

            for (int i = 0; i < cantidad; i++) {
                System.out.println("\n--- Archivo " + (i + 1) + " de " + cantidad + " ---");
                System.out.println("Tipo de contenido:");
                System.out.println(" 1. Pelicula");
                System.out.println(" 2. Musica");
                System.out.println(" 3. PDF");
                System.out.println(" 4. Fotografia");
                System.out.println(" 5. Programa");

                int tipo = leerInt("Seleccione el tipo");
                Archivo a = null;

                switch (tipo) {
                    case 1: a = leerPelicula();   break;
                    case 2: a = leerMusica();     break;
                    case 3: a = leerPDF();        break;
                    case 4: a = leerFoto();       break;
                    case 5: a = leerPrograma();   break;
                    default:
                        System.out.println("Tipo invalido, se omitira este archivo.");
                        continue;
                }

                if (a != null) {
                    biblioteca.add(a);
                    System.out.println("Archivo registrado correctamente.");
                }
            }

            guardarEnBinario();

        } catch (Exception e) {
            System.out.println("Error al registrar: " + e.getMessage());
        }
    }

    static Archivo leerPelicula() throws IOException {
        System.out.println("-- PELICULA --");
        System.out.print("Titulo: ");       String t = br.readLine();
        System.out.print("Detalles: ");     String d = br.readLine();
        System.out.print("Genero: ");       String g = br.readLine();
        return new Archivo(t, d, g, "Pelicula");
    }

    static Archivo leerMusica() throws IOException {
        System.out.println("-- MUSICA --");
        System.out.print("Titulo de la cancion: ");  String t = br.readLine();
        System.out.print("Detalles: ");              String d = br.readLine();
        System.out.print("Genero musical: ");        String g = br.readLine();
        return new Archivo(t, d, g, "Musica");
    }

    static Archivo leerPDF() throws IOException {
        System.out.println("-- PDF --");
        System.out.print("Titulo del PDF: ");                        String t = br.readLine();
        System.out.print("Detalles: ");                              String d = br.readLine();
        System.out.print("Tipo (Libro, Revista, Periodico, etc.): "); String g = br.readLine();
        return new Archivo(t, d, g, "PDF");
    }

    static Archivo leerFoto() throws IOException {
        System.out.println("-- FOTOGRAFIA --");
        System.out.print("Titulo de la foto: ");                      String t = br.readLine();
        System.out.print("Detalles: ");                               String d = br.readLine();
        System.out.print("Estilo (Retrato, Paisaje, Varios, etc.): "); String g = br.readLine();
        return new Archivo(t, d, g, "Fotografia");
    }

    static Archivo leerPrograma() throws IOException {
        System.out.println("-- PROGRAMA --");
        System.out.print("Nombre del programa/archivo: ");               String t = br.readLine();
        System.out.print("Detalles: ");                                   String d = br.readLine();
        System.out.print("Tipo (Tutorial, Programa, Instalador, etc.): "); String g = br.readLine();
        return new Archivo(t, d, g, "Programa");
    }

  

    static void borrarArchivo() {
        if (biblioteca.isEmpty()) {
            System.out.println("No hay archivos registrados.");
            return;
        }
        listadoPorNumero();
        int num = leerInt("Ingrese el numero del archivo a borrar (0 para cancelar)");
        if (num == 0) return;

        if (num < 1 || num > biblioteca.size()) {
            System.out.println("Numero invalido.");
            return;
        }

        Archivo eliminado = biblioteca.remove(num - 1);
        System.out.println("Archivo eliminado: " + eliminado.titulo);
        guardarEnBinario();
    }

    

    static void corregirArchivo() {
        if (biblioteca.isEmpty()) {
            System.out.println("No hay archivos registrados.");
            return;
        }
        listadoPorNumero();
        int num = leerInt("Ingrese el numero del archivo a corregir (0 para cancelar)");
        if (num == 0) return;

        if (num < 1 || num > biblioteca.size()) {
            System.out.println("Numero invalido.");
            return;
        }

        Archivo a = biblioteca.get(num - 1);
        System.out.println("Editando: " + a);
        System.out.println("(Presione ENTER para conservar el valor actual)");

        try {
            System.out.print("Nuevo titulo [" + a.titulo + "]: ");
            String t = br.readLine();
            if (!t.trim().isEmpty()) a.titulo = t;

            System.out.print("Nuevos detalles [" + a.detalle + "]: ");
            String d = br.readLine();
            if (!d.trim().isEmpty()) a.detalle = d;

            System.out.print("Nuevo genero/tipo [" + a.genero + "]: ");
            String g = br.readLine();
            if (!g.trim().isEmpty()) a.genero = g;

            System.out.println("Archivo actualizado correctamente.");
            guardarEnBinario();

        } catch (IOException e) {
            System.out.println("Error al leer entrada: " + e.getMessage());
        }
    }

    

    static void listadoPorNumero() {
        if (biblioteca.isEmpty()) {
            System.out.println("No hay archivos registrados.");
            return;
        }

        System.out.println("\n--- LISTADO GENERAL (por numero) ---");

        // Opcion de filtrar por tipo
        System.out.println("Filtrar por tipo:");
        System.out.println(" 1. Peliculas  2. Musica  3. PDFs  4. Fotografias  5. Programas  6. Todos");
        int filtro = leerInt("Seleccione");

        String tipoBuscado = switch (filtro) {
            case 1 -> "Pelicula";
            case 2 -> "Musica";
            case 3 -> "PDF";
            case 4 -> "Fotografia";
            case 5 -> "Programa";
            default -> "Todos";
        };

        int contador = 1;
        for (int i = 0; i < biblioteca.size(); i++) {
            Archivo a = biblioteca.get(i);
            if (tipoBuscado.equals("Todos") || a.tipo.equals(tipoBuscado)) {
                System.out.printf(" %3d. [%-10s] %-30s | %-25s | %s%n",
                        i + 1, a.tipo, a.titulo, a.detalle, a.genero);
                contador++;
            }
        }
        if (contador == 1) System.out.println("No se encontraron archivos de ese tipo.");
    }

    

    static void listadoOrdenadoPorTitulo() {
        if (biblioteca.isEmpty()) {
            System.out.println("No hay archivos registrados.");
            return;
        }

        List<Archivo> copia = new ArrayList<>(biblioteca);
        copia.sort(Comparator.comparing(a -> a.titulo.toLowerCase()));

        System.out.println("\n--- LISTADO ORDENADO POR TITULO ---");
        for (int i = 0; i < copia.size(); i++) {
            Archivo a = copia.get(i);
            System.out.printf(" %3d. [%-10s] %-30s | %-25s | %s%n",
                    i + 1, a.tipo, a.titulo, a.detalle, a.genero);
        }
    }



    static void buscarPorTitulo() {
        if (biblioteca.isEmpty()) {
            System.out.println("No hay archivos registrados.");
            return;
        }
        try {
            System.out.print("Ingrese el titulo (o parte del titulo) a buscar: ");
            String busqueda = br.readLine().toLowerCase();
            boolean encontrado = false;

            System.out.println("\n--- RESULTADOS DE BUSQUEDA ---");
            for (int i = 0; i < biblioteca.size(); i++) {
                Archivo a = biblioteca.get(i);
                if (a.titulo.toLowerCase().contains(busqueda)) {
                    System.out.printf(" Num %d - [%-10s] %s | %s | %s%n",
                            i + 1, a.tipo, a.titulo, a.detalle, a.genero);
                    encontrado = true;
                }
            }
            if (!encontrado) System.out.println("No se encontro ningun archivo con ese titulo.");

        } catch (IOException e) {
            System.out.println("Error al leer entrada: " + e.getMessage());
        }
    }

    

    static void buscarPorNumero() {
        if (biblioteca.isEmpty()) {
            System.out.println("No hay archivos registrados.");
            return;
        }
        int num = leerInt("Ingrese el numero del archivo a buscar");
        if (num < 1 || num > biblioteca.size()) {
            System.out.println("Numero fuera de rango. Total de archivos: " + biblioteca.size());
            return;
        }
        Archivo a = biblioteca.get(num - 1);
        System.out.println("\n--- ARCHIVO ENCONTRADO ---");
        System.out.println(" Numero  : " + num);
        System.out.println(" Tipo    : " + a.tipo);
        System.out.println(" Titulo  : " + a.titulo);
        System.out.println(" Detalle : " + a.detalle);
        System.out.println(" Genero  : " + a.genero);
    }

    

    @SuppressWarnings("unchecked")
    static void cargarDesdeBinario() {
        File f = new File(ARCHIVO_BINARIO);
        if (!f.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            biblioteca = (List<Archivo>) ois.readObject();
            System.out.println("Biblioteca cargada: " + biblioteca.size() + " archivo(s) encontrado(s).");
        } catch (FileNotFoundException e) {
            System.out.println("Archivo de datos no encontrado, se iniciara una nueva biblioteca.");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo binario: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Error de clase al cargar datos: " + e.getMessage());
        }
    }

    static void guardarEnBinario() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_BINARIO))) {
            oos.writeObject(biblioteca);
            System.out.println("Datos guardados correctamente en '" + ARCHIVO_BINARIO + "'.");
        } catch (IOException e) {
            System.out.println("Error al guardar en archivo binario: " + e.getMessage());
        }
    }

   

    static int leerInt(String mensaje) {
        while (true) {
            try {
                System.out.println(mensaje + ": ");
                String linea = br.readLine();
                return Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Por favor ingrese un numero entero.");
            } catch (IOException e) {
                System.out.println("Error de lectura: " + e.getMessage());
            }
        }
    }
}