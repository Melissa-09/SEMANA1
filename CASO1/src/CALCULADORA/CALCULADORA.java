package CALCULADORA;
import java.util.Scanner;

public class CALCULADORA{

    public static void main(String[] args) {
        // Creamos el objeto Scanner para leer datos de la consola
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("=== CALCULADORA BÁSICA ===");
        
        // 1. Ingreso de datos
        System.out.print("Ingrese el primer número: ");
        double num1 = teclado.nextDouble();
        
        System.out.print("Ingrese el segundo número: ");
        double num2 = teclado.nextDouble();
        
        // 2. Menú de opciones
        System.out.println("\nSeleccione una operación:");
        System.out.println("1. Sumar (+)");
        System.out.println("2. Restar (-)");
        System.out.println("3. Multiplicar (*)");
        System.out.println("4. Dividir (/)");
        System.out.print("Opción: ");
        int opcion = teclado.nextInt();
        
        System.out.println("\n-------------------------");
        
        // 3. Estructura condicional (switch) para evaluar la opción
        switch (opcion) {
            case 1:
                System.out.println("Resultado: " + num1 + " + " + num2 + " = " + sumar(num1, num2));
                break;
            case 2:
                System.out.println("Resultado: " + num1 + " - " + num2 + " = " + restar(num1, num2));
                break;
            case 3:
                System.out.println("Resultado: " + num1 + " * " + num2 + " = " + multiplicar(num1, num2));
                break;
            case 4:
                // Validamos la división por cero mediante un método
                if (num2 == 0) {
                    System.out.println("Error: No se puede dividir entre cero.");
                } else {
                    System.out.println("Resultado: " + num1 + " / " + num2 + " = " + dividir(num1, num2));
                }
                break;
            default:
                System.out.println("Opción no válida. Intente de nuevo.");
                break;
        }
        
        System.out.println("-------------------------");
        // Cerramos el scanner para liberar memoria
        teclado.close();
    }

    // ==========================================
    // MÉTODOS DE LAS OPERACIONES MATEMÁTICAS
    // ==========================================

    public static double sumar(double a, double b) {
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        return a / b;
    }
}
