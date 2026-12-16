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

    public int getPuntosVida() {
        return puntosVida;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setPuntosVida(int puntosVida) {
        this.puntosVida = puntosVida;
    }

    public int getDefensa() {
        return defensa;
    }

    public abstract int atacar();

    public abstract void recibirDanio(int ataque);

    public boolean estaVivo() {
        return puntosVida > 0;
    }

    public void subirNivel() {
        puntosVida += (int) Math.round(puntosVida * 0.1 * nivel);
        fuerza += (int) Math.round(fuerza * 0.05 * nivel);
        defensa += (int) Math.round(defensa * 0.05 * nivel);
        nivel++;
        System.out.printf("Tu personaje ha subido al nivel %d%n", nivel);
    }
}