package ejer2;


public class EmpleadoTiempoCompleto extends Empleado {


    private double bonoAnual;


    public EmpleadoTiempoCompleto(String nombre, int id, double salarioBase, double bonoAnual) {
        // super(...) llama al constructor de Empleado; debe ser la PRIMERA línea
        super(nombre, id, salarioBase);
        this.bonoAnual = bonoAnual;
    }


    @Override
    public double calcularSalario() {

        return salarioBase + bonoAnual / 12;
    }
}