import ejer2.Empleado;
import ejer2.EmpleadoTiempoCompleto;
import ejer2.EmpleadoPorHoras;
import ejer2.Practicante;
import ejer5.*;

void main() {
    Scanner scan = new Scanner(System.in);
    int opcion;

    // Configuración del marco (ancho total = 40, contenido interno = 38)
    String lineaSuperior = "╔" + "=".repeat(37) + "╗";
    String lineaInferior = "╚" + "=".repeat(37) + "╝";
    String separador = "╠" + "=".repeat(37) + "╣";

    do {
        // Mostrar menú con marco (cada línea tiene 38 caracteres de contenido)
        System.out.println("\n" + lineaSuperior);
        System.out.println("║" + " ".repeat(10) + "MENÚ DE EJERCICIOS" + " ".repeat(9) + "║");
        System.out.println(separador);
        System.out.println("║ 1. Ejercicio 1" + " ".repeat(22) + "║");
        System.out.println("║ 2. Ejercicio 2" + " ".repeat(22) + "║");
        System.out.println("║ 3. Ejercicio 3" + " ".repeat(22) + "║");
        System.out.println("║ 4. Ejercicio 4" + " ".repeat(22) + "║");
        System.out.println("║ 5. Ejercicio 5" + " ".repeat(22) + "║");
        System.out.println("║ 6. Ejercicio 6" + " ".repeat(22) + "║");
        System.out.println(separador);
        System.out.println("║ 0. Salir" + " ".repeat(28) + "║");
        System.out.println(lineaInferior);
        System.out.print("Elige una opción: ");

        while (!scan.hasNextInt()) {
            System.out.println("¡¡¡ERROR: Valor no numerico!!!");
            System.out.print("Elige una opción: ");
            scan.nextLine();
        }

        opcion = scan.nextInt();

        // Switch moderno con flechas
        switch (opcion) {
            case 1 -> {
                System.out.println("\n--- Ejecutando Ejercicio 1 ---");
                //ejercicio1();
            }
            case 2 -> {
                System.out.println("\n--- Ejecutando Ejercicio 2 ---");
                ejercicio2();
            }
            case 3 -> {
                System.out.println("\n--- Ejecutando Ejercicio 3 ---");
                //ejercicio3();
            }
            case 4 -> {
                System.out.println("\n--- Ejecutando Ejercicio 4 ---");
                //ejercicio4();
            }
            case 5 -> {
                System.out.println("\n--- Ejecutando Ejercicio 5 ---");
                ejercicio5();
            }
            case 6 -> {
                System.out.println("\n--- Ejecutando Ejercicio 6 ---");
                ejercicio6();
            }
            case 0 -> System.out.println("\nSaliendo del programa...");
            default -> System.out.println("\nOpción no válida. Por favor, elige entre 0 y 6.");
        }
    } while (opcion != 0);

    scan.close();
    System.out.println("Programa finalizado");
}

/*
void ejercicio1(){
}
*/

void ejercicio2(){
        System.out.println();
        System.out.println("===== EJERCICIO 2: NÓMINA =====");

        // Empleado e = new Empleado("X", 0, 0); // ERROR: Empleado es abstracta

        // Array de Empleado con distintos tipos
        Empleado[] empleados = new Empleado[5];
        empleados[0] = new EmpleadoTiempoCompleto("Ana López", 1, 2000, 2400);
        empleados[1] = new EmpleadoTiempoCompleto("Luis Pérez", 2, 2500, 3600);
        empleados[2] = new EmpleadoPorHoras("Marta Ruiz", 3, 0, 120, 15);
        empleados[3] = new EmpleadoPorHoras("Pablo Gil", 4, 0, 80, 18.5);
        empleados[4] = new Practicante("Khalil", 5, 600, 6);

        double nominaTotal = 0;
        for (int i = 0; i < empleados.length; i++) {
            empleados[i].mostrarInformacion();                 // polimorfismo
            nominaTotal += empleados[i].calcularSalario();     // polimorfismo
            System.out.println("-----------------------------");
        }

        System.out.println("NÓMINA TOTAL: " + nominaTotal + " €");
}


void ejercicio5 () {
    Scanner sc = new Scanner(System.in);
    int ready = 0;
    int[] pjs = {0,0};
    Personaje[] personajes = {
            new Guerrero("Churumbel", 1, 120, 15, 10, 12),
            new Guerrero("Alonso",   1, 135, 14, 12, 10),
            new Mago("Khalil",     1, 95,  10, 8,  10, 3),
            new Mago("Neymar",     1, 90,  11, 7,  12, 3),
            new Arquero("Cupido",  1, 100, 13, 8,  14, 9),
            new Arquero("Arcoflechero",    1, 105, 12, 9,  12, 12)
    };


    System.out.println("=== SELECCIÓN DE PERSONAJES ===");
    for (int i = 0; i < personajes.length; i++) {
        Personaje p = personajes[i];
        System.out.printf("%d. %s (%s) - Vida: %d | Fuerza: %d | Defensa: %d%n",
                i + 1, p.getNombre(), p.getClass().getSimpleName(),
                p.getPuntosVida(), p.getFuerza(), p.getDefensa());
    }

    while(ready != 2){
        try {
            ready = 0;
            for (int i = 0; i < pjs.length; i++) {
                System.out.printf("=== Seleccione Jugador PJ%d: ===\nSeleccion: ", i + 1);
                pjs[i] = sc.nextInt();
                if(pjs[i] <0  || pjs[i] > 7){

                }
                ready++;
            }
        }catch (IllegalArgumentException e){
            System.out.println("Valor Invalido!!!");
        }catch (InputMismatchException e){
            System.out.println("Numero Invalido!!!");
        }
    }



   /* System.out.println("Inicio del combate");
    System.out.printf("Vida Personaje1: %d\nVida Personaje2: %d\n", personaje1.getPuntosVida(), personaje2.getPuntosVida());
    System.out.println("*".repeat(20));
    System.out.println();

    int turno = 1;

    do {
        System.out.println("*".repeat(20));
        System.out.println("Turno: " + turno);
        personaje2.lanzarHechizo(personaje1.disparoRapido());
        System.out.printf("Vida Personaje1: %d\nVida Personaje2: %d\n", personaje1.getPuntosVida(), personaje2.getPuntosVida());
        if (!personaje2.estaVivo()) {
            System.out.println("*".repeat(20));
            break;
        }
        System.out.println();
        Random aleatorio = new Random();
        int critico = aleatorio.nextInt(2);
        personaje1.recibirDanio(personaje2.atacar());
        System.out.printf("Vida Personaje1: %d\nVida Personaje2: %d\n", personaje1.getPuntosVida(), personaje2.getPuntosVida());
        System.out.println("*".repeat(20));
        System.out.println();
        turno++;
    } while (personaje1.estaVivo());

    System.out.printf("\nHa ganado el guerrero %d", (personaje2.estaVivo()) ? 2 : 1);*/
}

void ejercicio6(){
    Scanner sc = new Scanner(System.in);

    // Array con 6 personajes predefinidos (2 Guerreros, 2 Magos, 2 Arqueros)
    Personaje[] personajes = {
            new Guerrero("Aragorn", 1, 120, 15, 10, 12),
            new Guerrero("Gimli",   1, 135, 14, 12, 10),
            new Mago("Gandalf",     1, 95,  10, 8,  10, 3),
            new Mago("Saruman",     1, 90,  11, 7,  12, 3),
            new Arquero("Legolas",  1, 100, 13, 8,  14, 9),
            new Arquero("Robin",    1, 105, 12, 9,  12, 12)
    };

    System.out.println("=== SELECCIÓN DE PERSONAJES ===");
    for (int i = 0; i < personajes.length; i++) {
        Personaje p = personajes[i];
        System.out.printf("%d. %s (%s) - Vida: %d | Fuerza: %d | Defensa: %d%n",
                i + 1, p.getNombre(), p.getClass().getSimpleName(),
                p.getPuntosVida(), p.getFuerza(), p.getDefensa());
    }

    // Selección del Jugador 1
    int eleccion1 = pedirPersonaje(sc, "Jugador 1", -1, personajes.length);
    // Selección del Jugador 2 (no puede repetir el del Jugador 1)
    int eleccion2 = pedirPersonaje(sc, "Jugador 2", eleccion1, personajes.length);

    Personaje j1 = personajes[eleccion1];
    Personaje j2 = personajes[eleccion2];

    System.out.printf("%n¡Comienza el combate: %s vs %s!%n", j1.getNombre(), j2.getNombre());

    // Bucle del combate por turnos
    int turno = 1;
    while (j1.estaVivo() && j2.estaVivo()) {
        System.out.println("\n--- TURNO " + turno + " ---");

        // Turno del Jugador 1
        ejecutarTurno(sc, j1, j2, "Jugador 1");
        if (!j2.estaVivo()) break;

        // Turno del Jugador 2
        ejecutarTurno(sc, j2, j1, "Jugador 2");
        turno++;
    }

    // Resultado final
    System.out.println("\n=== FIN DEL COMBATE ===");
    if (j1.estaVivo()) {
        System.out.println("¡Gana el Jugador 1 con " + j1.getNombre() + "!");
        j1.subirNivel();
    } else {
        System.out.println("¡Gana el Jugador 2 con " + j2.getNombre() + "!");
        j2.subirNivel();
    }

    sc.close();
}

private static int pedirPersonaje(Scanner sc, String jugador, int prohibido, int total) {
    int indice;
    while (true) {
        System.out.printf("%s, elige tu personaje (1-%d): ", jugador, total);
        if (sc.hasNextInt()) {
            indice = sc.nextInt() - 1;
            if (indice >= 0 && indice < total && indice != prohibido) {
                return indice;
            }
        } else {
            sc.next(); // Limpiar entrada no numérica
        }
        System.out.println("Selección no válida. Inténtalo de nuevo.");
    }
}

private static void ejecutarTurno(Scanner sc, Personaje atacante, Personaje defensor, String etiqueta) {
    System.out.printf("%nTurno de %s (%s | Vida: %d)%n", etiqueta, atacante.getNombre(), atacante.getPuntosVida());
    System.out.println("1. Ataque normal");

    // Opciones dinámicas según la clase del personaje
    if (atacante instanceof Guerrero g) {
        System.out.printf("2. Golpe fuerte (Energía: %d/5)%n", g.getEnergia());
        System.out.println("3. Concentrar energía (+1)");
    } else if (atacante instanceof Mago m) {
        System.out.printf("2. Ataque mágico (Maná: %d | Hechizos def.: %d)%n", m.getMana(), m.getHechizos());
    } else if (atacante instanceof Arquero a) {
        System.out.printf("2. Disparo rápido (Flechas: %d)%n", a.getFlechas());
    }

    System.out.print("Elige acción: ");
    int opcion = sc.hasNextInt() ? sc.nextInt() : 1;

    int danio = 0;
    if (opcion == 3 && atacante instanceof Guerrero g) {
        g.aumentarEnergia();
        System.out.printf("%s se concentra y aumenta su energía a %d.%n", g.getNombre(), g.getEnergia());
        return; // Pasa el turno sin atacar
    } else if (opcion == 2) {
        if (atacante instanceof Guerrero g) {
            danio = g.golpeFuerte();
            System.out.printf("%s usa Golpe Fuerte.%n", g.getNombre());
        } else if (atacante instanceof Arquero a) {
            danio = a.disparoRapido();
            System.out.printf("%s usa Disparo Rápido.%n", a.getNombre());
        } else {
            danio = atacante.atacar();
            System.out.printf("%s ataca.%n", atacante.getNombre());
        }
    } else {
        danio = atacante.atacar();
        System.out.printf("%s hace un ataque normal.%n", atacante.getNombre());
    }

    // Si el defensor es Mago y le quedan hechizos, puede reducir el daño recibido
    if (defensor instanceof Mago m && m.getHechizos() > 0) {
        System.out.printf("¡%s usa un hechizo para reducir el daño!%n", m.getNombre());
        m.lanzarHechizo(danio);
    } else {
        defensor.recibirDanio(danio);
    }

    System.out.printf("%s tiene ahora %d de vida.%n", defensor.getNombre(), defensor.getPuntosVida());
}