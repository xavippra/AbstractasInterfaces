package ejer3;

public abstract class AnimalBase {
    private String nombre;
    private int edad;

    public AnimalBase(String nombre,int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarInfo(){
        System.out.printf("Nombre %s \nEdad %d años\nEspecie %s (%s%s)\n",nombre,edad,getClass().getSimpleName(),"Animal","Mascota");
    }
}
