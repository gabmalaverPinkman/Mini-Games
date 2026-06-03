import java.util.Random;
import java.util.Scanner;

public class BatallaNaval {


    static char[][] tablero1 = {
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'}
    };

    static char[][] tablero2 = {
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'},
            {'-', '-', '-', '-', '-', '-', '-', '-', '-', '-'}
    };

    static Random random = new Random();
    static Scanner sc = new Scanner(System.in);


    public static void main(String[] args) {

        System.out.println("======= BATALLA NAVAL =======");



        generarBarcos(tablero1);
        generarBarcos(tablero2);

        boolean juego = true;

        while (juego) {



            System.out.println("\n=========== TURNO JUGADOR 1 ===========");

            mostrarTurnoJugador(tablero1, tablero2);

            disparar(tablero2, "Jugador 1");

            // VERIFICAR GANADOR

            if (barcosRestantes(tablero2) == 0) {

                System.out.println("\n¡¡ GANÓ EL JUGADOR 1 !!");
                break;
            }



            System.out.println("\n=========== TURNO JUGADOR 2 ===========");

            mostrarTurnoJugador(tablero2, tablero1);

            disparar(tablero1, "Jugador 2");



            if (barcosRestantes(tablero1) == 0) {

                System.out.println("\n¡¡ GANÓ EL JUGADOR 2 !!");
                break;
            }
        }
    }



    public static void generarBarcos(char[][] tablero) {

        colocarBarco(tablero, 1);
        colocarBarco(tablero, 2);
        colocarBarco(tablero, 3);
    }



    public static void colocarBarco(char[][] tablero, int tamaño) {

        boolean colocado = false;

        while (!colocado) {

            int fila = random.nextInt(10);
            int columna = random.nextInt(10);

            boolean horizontal = random.nextBoolean();



            if (horizontal) {

                if (columna + tamaño <= 10) {

                    boolean espacioLibre = true;

                    for (int i = 0; i < tamaño; i++) {

                        if (tablero[fila][columna + i] != '-') {

                            espacioLibre = false;
                        }
                    }

                    if (espacioLibre) {

                        for (int i = 0; i < tamaño; i++) {

                            tablero[fila][columna + i] = 'X';
                        }

                        colocado = true;
                    }
                }
            }



            else {

                if (fila + tamaño <= 10) {

                    boolean espacioLibre = true;

                    for (int i = 0; i < tamaño; i++) {

                        if (tablero[fila + i][columna] != '-') {

                            espacioLibre = false;
                        }
                    }

                    if (espacioLibre) {

                        for (int i = 0; i < tamaño; i++) {

                            tablero[fila + i][columna] = 'X';
                        }

                        colocado = true;
                    }
                }
            }
        }
    }



    public static void disparar(char[][] tablero, String jugador) {

        int fila;
        int columna;

        System.out.println("\n" + jugador + " dispara");

        System.out.print("Fila (0-9): ");
        fila = sc.nextInt();

        System.out.print("Columna (0-9): ");
        columna = sc.nextInt();



        if (fila < 0 || fila > 9 || columna < 0 || columna > 9) {

            System.out.println("Posición inválida");
            return;
        }


        if (tablero[fila][columna] == 'X') {

            System.out.println("¡¡ IMPACTO !!");

            tablero[fila][columna] = '*';
        }


        else if (tablero[fila][columna] == '*' || tablero[fila][columna] == 'O') {

            System.out.println("Ya disparaste ahí");
        }


        else {

            System.out.println("AGUA");

            tablero[fila][columna] = 'O';
        }
    }



    public static int barcosRestantes(char[][] tablero) {

        int contador = 0;

        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 10; j++) {

                if (tablero[i][j] == 'X') {

                    contador++;
                }
            }
        }

        return contador;
    }


    public static void mostrarTurnoJugador(char[][] tableroPropio, char[][] tableroEnemigo) {


        System.out.println("\n==============================");
        System.out.println("TU TABLERO");
        System.out.println("==============================");

        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 10; j++) {

                System.out.print(tableroPropio[i][j] + " ");
            }

            System.out.println();
        }


        System.out.println("\n==============================");
        System.out.println("TABLERO ENEMIGO");
        System.out.println("==============================");

        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 10; j++) {


                if (tableroEnemigo[i][j] == 'X') {

                    System.out.print("- ");
                }

                else {

                    System.out.print(tableroEnemigo[i][j] + " ");
                }
            }

            System.out.println();
        }

        System.out.println();
    }
}