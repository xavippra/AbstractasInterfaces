package ejer5;

public class Arquero extends Personaje {
    private int precision, flechas;

    public Arquero(String nombre, int nivel, int puntosVida, int fuerza, int defensa, int precision, int flechas) {
        super(nombre, nivel, puntosVida, fuerza, defensa);
        this.precision = precision;
        this.flechas = flechas;
    }

    @Override
    public int atacar() {
        return getFuerza() + (precision / 2);
    }

    public int disparoRapido() {
        if (flechas <= 0) {
            return getFuerza(); // Sin flechas solo hace daño básico
        }
        // Dispara hasta 3 flechas a la vez y las descuenta
        int flechasUsadas = Math.min(flechas, 3);
        flechas -= flechasUsadas;
        return atacar() + (flechasUsadas * 5);
    }

    public int getFlechas() {
        return flechas;
    }
}