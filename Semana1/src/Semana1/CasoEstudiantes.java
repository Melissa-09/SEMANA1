package Semana1;

import java.util.ArrayList;
import java.util.Scanner;

public class CasoEstudiantes {
    public static void main(String[] args) {
        System.out.println("=== CASO 5: LISTA DE ESTUDIANTES ===");
        ArrayList<String> listaEstudiantes = new ArrayList<>(); // [cite: 16]
        Scanner teclado = new Scanner(System.in);
        
        try {
            System.out.print("¿Cuántos estudiantes desea registrar?: ");
            int cantidad = teclado.nextInt();
            teclado.nextLine(); // Limpiar buffer

            for (int i = 0; i < cantidad; i++) {
                System.out.print("Ingrese el nombre del estudiante " + (i + 1) + ": ");
                String nombre = teclado.nextLine();
                if (nombre.trim().isEmpty()) {
                    throw new IllegalArgumentException("El nombre no puede estar vacío.");
                }
                listaEstudiantes.add(nombre);
            }

            // Mostrar lista completa [cite: 16]
            System.out.println("\n--- Lista Completa de Estudiantes ---");
            for (String estudiante : listaEstudiantes) {
                System.out.println("- " + estudiante);
            }

        } catch (Exception e) { // Manejo de errores [cite: 16]
            System.out.println("Error detectado: Entrada de datos inválida o campo vacío.");
        } finally {
            teclado.close();
        }
    }
}