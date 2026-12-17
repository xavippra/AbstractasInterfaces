package ejer5;

public class Guerrero extends Personaje {
    private int arma;
    private int energia;

    public Guerrero(String nombre, int nivel, int puntosVida, int fuerza, int defensa, int arma) {
        super(nombre, nivel, puntosVida, fuerza, defensa);
        this.arma = arma;
        this.energia = 1;
    }

    public int getEnergia() {
        return energia;
    }

    @Override
    public int atacar() {
        return getFuerza() * 2;
    }

    public int golpeFuerte() {
        // Solo hace el golpe fuerte si tiene al menos 2 de energía
        if (energia >= 2) {
            int danio = atacar() + arma + (energia * 2);
            energia = 0; // Gasta la energía acumulada
            return danio;
        }
        return atacar(); // Si no tiene energía, hace un ataque normal
    }

    public void aumentarEnergia() {
        // Tope de energía para no hacer "one-shot"
        if (energia < 5) {
            energia++;
        }
    }
}