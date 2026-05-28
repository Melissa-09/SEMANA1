package Semana1;

class Contador {
    // Variable estática compartida por todas las instancias [cite: 13, 14]
    private static int contador = 0;

    // Constructor: incrementa la variable estática al crear un objeto [cite: 13]
    public Contador() {
        contador++;
    }

    // Método estático para obtener el valor actual [cite: 13, 14]
    public static int getContador() {
        return contador;
    }
}

public class CasoStatic {
    public static void main(String[] args) {
        System.out.println("=== CASO 4: USO DE STATIC ===");
        
        // Creando instancias del objeto [cite: 13]
        Contador obj1 = new Contador();
        Contador obj2 = new Contador();
        Contador obj3 = new Contador();

        // Mostrar cuántos objetos se han creado [cite: 13]
        System.out.println("Total de objetos creados de la clase Contador: " + Contador.getContador());
    }
}