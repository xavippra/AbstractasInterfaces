package ejer2;

// Clase abstracta: sirve de plantilla y NO se pueden crear objetos de ella con new
public abstract class Empleado {

    // protected: las clases hijas pueden usar estos atributos directamente
    protected String nombre;
    protected int id;
    protected double salarioBase;



    public Empleado(String nombre, int id, double salarioBase) {

        this.nombre = nombre;
        this.id = id;
        this.salarioBase = salarioBase;
    }



    public abstract double calcularSalario();


    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Salario base: " + salarioBase + " €");
        // Polimorfismo: se ejecutará el calcularSalario() de la hija concreta
        System.out.println("Salario calculado: " + calcularSalario() + " €");
    }
}