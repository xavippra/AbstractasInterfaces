package ejer5;

public abstract class Personaje {
    private String nombre;
    private int nivel;
    private int puntosvida;
    private int fuerza;
    private int defensa;

    public Personaje(String nombre,int nivel,int puntosvida,int fuerza,int defensa){
            this.nombre = nombre;
            this.nivel = nivel;
            this.puntosvida = puntosvida;
            this.fuerza = fuerza;
            this.defensa = defensa;
    }

    public Personaje(String nombre){
        this.nombre = nombre;
    }

    public abstract void atacar();
    public abstract void recibirDanio();
    public abstract boolean estaVivo();
    public abstract boolean subirNivel();




}
