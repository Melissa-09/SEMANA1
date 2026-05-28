package Semana1;

class Persona {
    // Atributos encapsulados (Buenas prácticas) [cite: 7, 8]
    private String nombre;
    private int edad;

    // Constructor [cite: 8]
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Método para mostrar datos [cite: 7]
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre + " | Edad: " + edad + " años");
    }
}

public class CasoPersona {
    public static void main(String[] args) {
        System.out.println("=== CASO 2: CLASE PERSONA ===");
        // Creación de 2 objetos [cite: 7]
        Persona persona1 = new Persona("Ana Gómez", 21);
        Persona persona2 = new Persona("Luis Pérez", 19);

        // Mostrar información [cite: 7]
        persona1.mostrarDatos();
        persona2.mostrarDatos();
    }
}