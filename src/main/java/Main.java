import ejer2.Empleado;
import ejer2.EmpleadoTiempoCompleto;
import ejer2.EmpleadoPorHoras;
import ejer2.Practicante;
import ejer3.*;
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
                //ejercicio6();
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
    Guerrero guerrero1 = new Guerrero("Connan", 1, 200, 20, 10, 25);
    Guerrero guerrero2 = new Guerrero("Thorin", 1, 200, 20, 10, 25);

    System.out.println("Inicio del combate");
    System.out.printf("Vida Guerrero1: %d\nVida Guerrero2: %d\n", guerrero1.getPuntosVida(), guerrero2.getPuntosVida());
    System.out.println("*".repeat(20));
    System.out.println();

    int turno = 1;

    do {
        guerrero1.aumentarEnergia();
        guerrero2.aumentarEnergia();
        System.out.println("*".repeat(20));
        System.out.println("Turno: " + turno);
        guerrero2.recibirDanio((guerrero1.getEnergia() % 5 == 0) ? guerrero1.golpeFuerte() : guerrero1.atacar());
        System.out.printf("Vida Guerrero1: %d\nVida Guerrero2: %d\n", guerrero1.getPuntosVida(), guerrero2.getPuntosVida());
        if (!guerrero2.estaVivo()) {
            System.out.println("*".repeat(20));
            break;
        }
        System.out.println();
        Random aleatorio = new Random();
        int critico = aleatorio.nextInt(2);
        guerrero1.recibirDanio((critico == 0 && guerrero2.getEnergia() >= 2) ? guerrero2.golpeFuerte() : guerrero2.atacar());
        System.out.printf("Vida Guerrero1: %d\nVida Guerrero2: %d\n", guerrero1.getPuntosVida(), guerrero2.getPuntosVida());
        System.out.println("*".repeat(20));
        System.out.println();
        turno++;
    } while (guerrero1.estaVivo());

    System.out.printf("\nHa ganado el guerrero %d", (guerrero2.estaVivo()) ? 2 : 1);
}