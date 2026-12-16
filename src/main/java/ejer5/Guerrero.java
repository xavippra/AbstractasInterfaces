package ejer5;

public class Guerrero extends Personaje {
    private int arma;
    private int energia;

    public Guerrero(String nombre, int nivel, int puntosVida, int fuerza, int defensa, int arma) {
        super(nombre, nivel, puntosVida, fuerza, defensa);
        this.arma = arma;
        energia = 1;
    }

    public int getEnergia() {
        return energia;
    }

    @Override
    public int atacar() {
        return getFuerza() * 2;
    }

    @Override
    public void recibirDanio(int ataque) {
        setPuntosVida(getPuntosVida() - Math.max(ataque - getDefensa(), 0));
    }

    public int golpeFuerte() {
        energia = 1;
        return atacar() + arma;
    }

    public void aumentarEnergia() {
        energia++;
    }
}