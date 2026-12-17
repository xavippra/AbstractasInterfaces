package ejer5;

public abstract class Personaje {
    private String nombre;
    private int nivel, puntosVida, fuerza, defensa;

    public Personaje(String nombre, int nivel, int puntosVida, int fuerza, int defensa) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntosVida = puntosVida;
        this.fuerza = fuerza;
        this.defensa = defensa;
    }

    public String getNombre() { return nombre; }
    public int getPuntosVida() { return puntosVida; }
    public int getFuerza() { return fuerza; }
    public int getDefensa() { return defensa; }

    public abstract int atacar();

    public void recibirDanio(int ataque) {
        int danioReal = Math.max(ataque - defensa, 0);
        // Evita que la vida quede en números negativos
        puntosVida = Math.max(puntosVida - danioReal, 0);
    }

    public boolean estaVivo() {
        return puntosVida > 0;
    }

    public void subirNivel() {
        // Quitamos "* nivel" para que en niveles altos no se dispare la vida exponencialmente
        puntosVida += (int) Math.round(puntosVida * 0.15);
        fuerza += (int) Math.round(fuerza * 0.10);
        defensa += (int) Math.round(defensa * 0.10);
        nivel++;
        System.out.printf("%s ha subido al nivel %d%n", nombre, nivel);
    }
}