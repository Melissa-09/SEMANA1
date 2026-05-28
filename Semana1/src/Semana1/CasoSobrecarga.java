package Semana1;

class Operacion {
    // Sobrecarga: mismo nombre de método, diferentes parámetros [cite: 10, 11]
    public int sumar(int a, int b) { return a + b; }
    
    public double sumar(double a, double b) { return a + b; }
    
    public int sumar(int a, int b, int c) { return a + b + c; }
}

public class CasoSobrecarga {
    public static void main(String[] args) {
        System.out.println("=== CASO 3: SOBRECARGA DE MÉTODOS ===");
        Operacion op = new Operacion();

        // Llamadas a los diferentes métodos sobrecargados [cite: 10]
        System.out.println("Suma de 2 enteros (5 + 10): " + op.sumar(5, 10));
        System.out.println("Suma de 2 doubles (4.5 + 3.2): " + op.sumar(4.5, 3.2));
        System.out.println("Suma de 3 enteros (10 + 20 + 30): " + op.sumar(10, 20, 30));
    }
}
