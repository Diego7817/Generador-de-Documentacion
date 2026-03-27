import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Generador de Documentacion Java ===\n");
        System.out.print("Nombre de la clase (Usuario, java.util.ArrayList, java.util.HashMap): ");
        String nombreClase = scanner.nextLine();
        
        try {
            Class<?> clase = Class.forName(nombreClase);
            System.out.println("\n🔍 Procesando: " + clase.getSimpleName());
            
            DocumentacionProcessor processor = new DocumentacionProcessor(clase);
            
            System.out.print("\nNombre del archivo de salida: ");
            String archivo = scanner.nextLine();
            
            MarkdownGenerator.generarDocumentacion(processor.getDocumentacion(), archivo);
            
        } catch (ClassNotFoundException e) {
            System.err.println(" Clase no encontrada: " + nombreClase);
        } catch (Exception e) {
            System.err.println(" Error: " + e.getMessage());
        }
        
        scanner.close();
    }
}