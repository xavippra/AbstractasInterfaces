package ejer5;

public class Mago extends Personaje {
    private int mana, hechizos;

    public Mago(String nombre, int nivel, int puntosVida, int fuerza, int defensa, int mana, int hechizos) {
        super(nombre, nivel, puntosVida, fuerza, defensa);
        this.mana = mana;
        this.hechizos = hechizos;
    }

    @Override
    public int atacar() {
        // Si tiene maná, hace daño mágico extra; si no, solo su fuerza física
        if (mana >= 2) {
            mana -= 2;
            return getFuerza() + 8;
        }
        return getFuerza();
    }

    public void lanzarHechizo(int ataque) {
        if (hechizos > 0) {
            // Reduce el daño un 40% (más justo que un -10 fijo que anula ataques débiles)
            ataque = (int) Math.round(ataque * 0.6);
            hechizos--;
        }
        recibirDanio(ataque);
    }

    @Override
    public void subirNivel() {
        super.subirNivel();
        mana += 4;
        hechizos++;
    }

    public int getMana() {
        return mana;
    }

    public int getHechizos() {
        return hechizos;
    }
}