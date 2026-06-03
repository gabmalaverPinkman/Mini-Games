import java.util.Scanner;

public class Conecta4 {

    static final int FILAS = 4;
    static final int COLUMNAS = 4;
    static final char VACIO = '.';
    static final char JUGADOR1 = 'X';
    static final char JUGADOR2 = 'O';

    static char[][] tablero = new char[FILAS][COLUMNAS];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        inicializarTablero();

        char jugadorActual = JUGADOR1;
        boolean juegoTerminado = false;

        System.out.println("=== CONECTA 4 ===");
        System.out.println("Jugador 1: X  |  Jugador 2: O");

        while (!juegoTerminado) {
            imprimirTablero();
            System.out.print("Jugador " + jugadorActual + ", elige columna (1-4): ");

            int columna = -1;
            try {
                columna = scanner.nextInt() - 1;
            } catch (Exception e) {
                scanner.nextLine();
                System.out.println("Caracter invalido, escoje de nuevo");
                continue;
            }

            if (columna < 0 || columna >= COLUMNAS) {
                System.out.println("Columna invalida escoje un numero entre el 1 y el 4");
                continue;
            }

            if (columnaLlena(columna)) {
                System.out.println("La columna esta llena, elige otra");
                continue;
            }

            int fila = soltarFicha(columna, jugadorActual);

            if (hayGanador(fila, columna, jugadorActual)) {
                imprimirTablero();
                System.out.println("El Jugador " + jugadorActual + " gano");
                juegoTerminado = true;
            } else if (tableroLleno()) {
                imprimirTablero();
                System.out.println("Empate, el tablero esta lleno");
                juegoTerminado = true;
            } else {
                jugadorActual = (jugadorActual == JUGADOR1) ? JUGADOR2 : JUGADOR1;
            }
        }

        scanner.close();
    }

    static void inicializarTablero() {
        for (int i = 0; i < FILAS; i++)
            for (int j = 0; j < COLUMNAS; j++)
                tablero[i][j] = VACIO;
    }

    static void imprimirTablero() {
        System.out.println();
        System.out.println(" 1 2 3 4");
        System.out.println("---------");
        for (int i = 0; i < FILAS; i++) {
            System.out.print("|");
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print(tablero[i][j] + "|");
            }
            System.out.println();
        }
        System.out.println("---------");
    }

    static boolean columnaLlena(int columna) {
        return tablero[0][columna] != VACIO;
    }

    static int soltarFicha(int columna, char ficha) {
        for (int fila = FILAS - 1; fila >= 0; fila--) {
            if (tablero[fila][columna] == VACIO) {
                tablero[fila][columna] = ficha;
                return fila;
            }
        }
        return -1;
    }

    static boolean hayGanador(int fila, int columna, char ficha) {
        return contarConsecutivos(fila, columna, ficha, 1, 0) >= 4  
            || contarConsecutivos(fila, columna, ficha, 0, 1) >= 4  
            || contarConsecutivos(fila, columna, ficha, 1, 1) >= 4  
            || contarConsecutivos(fila, columna, ficha, 1, -1) >= 4; 
    }

    static int contarConsecutivos(int fila, int col, char ficha, int df, int dc) {
        int count = 1;
        for (int i = 1; i < 4; i++) {
            int f = fila + df * i, c = col + dc * i;
            if (f < 0 || f >= FILAS || c < 0 || c >= COLUMNAS || tablero[f][c] != ficha) break;
            count++;
        }
        for (int i = 1; i < 4; i++) {
            int f = fila - df * i, c = col - dc * i;
            if (f < 0 || f >= FILAS || c < 0 || c >= COLUMNAS || tablero[f][c] != ficha) break;
            count++;
        }
        return count;
    }

    static boolean tableroLleno() {
        for (int j = 0; j < COLUMNAS; j++)
            if (tablero[0][j] == VACIO) return false;
        return true;
    }
}