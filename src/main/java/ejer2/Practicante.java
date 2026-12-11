package ejer2;

public class Practicante extends Empleado {

    // Duración de las prácticas en meses
    private int duracionPracticas;

    public Practicante(String nombre, int id, double salarioBase, int duracionPracticas) {
        super(nombre, id, salarioBase);
        this.duracionPracticas = duracionPracticas;
    }

    @Override
    public double calcularSalario() {
        // Sin cambios: cobra exactamente el salario base
        return salarioBase;
    }
}