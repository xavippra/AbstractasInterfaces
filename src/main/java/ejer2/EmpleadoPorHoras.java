package ejer2;

public class EmpleadoPorHoras extends Empleado {


    private int horasTrabajadas;
    private double tarifaPorHora;


    public EmpleadoPorHoras(String nombre, int id, double salarioBase, int horasTrabajadas, double tarifaPorHora) {
        super(nombre, id, salarioBase); // solo lleva los datos de Empleado
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaPorHora = tarifaPorHora;
    }

    @Override
    public double calcularSalario() {
        // Aquí NO se usa salarioBase: el sueldo depende solo de las horas
        return horasTrabajadas * tarifaPorHora;
    }
}