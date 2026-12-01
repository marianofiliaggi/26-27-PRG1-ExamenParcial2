import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int opcion = 0;

        while (opcion != 2) {

            System.out.println("============================");
            System.out.println("      JUEGO DEL CAMPESINO");
            System.out.println("============================");
            System.out.println("1. Jugar");
            System.out.println("2. Salir");
            System.out.println("Elige una opcion:");

            opcion = Integer.parseInt(teclado.nextLine());

            if (opcion == 1) {

                jugar(teclado);

            } else if (opcion == 2) {

                System.out.println("Saliendo del juego...");

            } else {

                System.out.println("Opcion no valida.");
            }
        }

        teclado.close();
    }

    static void jugar(Scanner teclado) {

        int[][] mundo = {
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 4, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1 },
                { 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1 },
                { 1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }
        };

        String[] mosaicos = { " . ", "[#]", "^Y^", "~~~", "(U)" };

        int filaCampesino = 7;
        int columnaCampesino = 11;

        int[][] gallinas = {
                { 3, 4 },
                { 1, 19 },
                { 10, 2 },
                { 12, 15 },
                { 9, 15 }
        };

        int turno = 0;
        int capturadas = 0;

        boolean jugando = true;

        while (jugando) {

            dibujarMundo(mundo, mosaicos, filaCampesino,
                    columnaCampesino, gallinas, turno, capturadas);

            System.out.println();
            System.out.println("Mover con W, A, S, D");
            System.out.println("Q para salir de la partida");
            System.out.print("Movimiento: ");

            String entrada = teclado.nextLine().toLowerCase();

            if (entrada.equals("q")) {

                jugando = false;

                System.out.println("Has salido de la partida.");

            } else {

                int nuevaFila = filaCampesino;
                int nuevaColumna = columnaCampesino;

                if (entrada.equals("w")) {

                    nuevaFila--;

                } else if (entrada.equals("s")) {

                    nuevaFila++;

                } else if (entrada.equals("a")) {

                    nuevaColumna--;

                } else if (entrada.equals("d")) {

                    nuevaColumna++;

                } else {

                    System.out.println("Movimiento no reconocido.");
                }

                if (entrada.equals("w") || entrada.equals("s")
                        || entrada.equals("a") || entrada.equals("d")) {

                    if (mundo[nuevaFila][nuevaColumna] != 1) {

                        filaCampesino = nuevaFila;
                        columnaCampesino = nuevaColumna;

                        turno++;

                        // Comprobar si el campesino captura una gallina
                        for (int i = 0; i < gallinas.length; i++) {

                            if (gallinas[i][0] == filaCampesino
                                    && gallinas[i][1] == columnaCampesino) {

                                gallinas[i][0] = -1;
                                gallinas[i][1] = -1;

                                capturadas++;

                                System.out.println("¡Gallina capturada!");
                            }
                        }

                    } else {

                        System.out.println("No puedes atravesar la valla.");
                    }
                }

                // Comprobar si se han capturado todas las gallinas
                if (capturadas == gallinas.length) {

                    dibujarMundo(mundo, mosaicos, filaCampesino,
                            columnaCampesino, gallinas, turno, capturadas);

                    System.out.println();
                    System.out.println("¡FELICIDADES!");
                    System.out.println("Has capturado todas las gallinas.");
                    System.out.println("Turnos utilizados: " + turno);

                    jugando = false;
                }
            }
        }
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos,
            int filaCampesino, int columnaCampesino,
            int[][] gallinas, int turno, int capturadas) {

        limpiarPantalla();

        for (int fila = 0; fila < mundo.length; fila++) {

            for (int columna = 0; columna < mundo[fila].length; columna++) {

                if (fila == filaCampesino && columna == columnaCampesino) {

                    System.out.print("_0_");

                } else {

                    boolean hayGallina = false;

                    for (int i = 0; i < gallinas.length; i++) {

                        if (gallinas[i][0] == fila
                                && gallinas[i][1] == columna) {

                            hayGallina = true;
                        }
                    }

                    if (hayGallina) {

                        System.out.print(" G ");

                    } else {

                        System.out.print(mosaicos[mundo[fila][columna]]);
                    }
                }
            }

            System.out.println();
        }

        System.out.println();
        System.out.println("Turno: " + turno);
        System.out.println("Gallinas capturadas: "
                + capturadas + "/" + gallinas.length);
    }

    static void limpiarPantalla() {

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}