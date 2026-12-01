import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {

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

        Scanner teclado = new Scanner(System.in);

        while (true) {

            dibujarMundo(mundo, mosaicos, filaCampesino,
                    columnaCampesino, gallinas, turno, capturadas);

            System.out.println("Mover con W, A, S, D (Q para salir):");
            String entrada = teclado.nextLine().toLowerCase();

            if (entrada.equals("q")) {
                break;
            }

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
                continue;
            }

            if (mundo[nuevaFila][nuevaColumna] != 1) {

                filaCampesino = nuevaFila;
                columnaCampesino = nuevaColumna;
                turno++;

                // Comprobar si hay una gallina en la nueva posición
                for (int i = 0; i < gallinas.length; i++) {

                    if (gallinas[i][0] == filaCampesino
                            && gallinas[i][1] == columnaCampesino) {

                        // Capturar gallina
                        gallinas[i][0] = -1;
                        gallinas[i][1] = -1;

                        capturadas++;

                        System.out.println("¡Has capturado una gallina!");
                    }
                }

            } else {
                System.out.println("No puedes atravesar la valla.");
            }
        }

        teclado.close();
        System.out.println("Juego terminado.");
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
        System.out.println("Turno: " + turno
                + " / Gallinas capturadas: " + capturadas
                + "/" + gallinas.length);
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}