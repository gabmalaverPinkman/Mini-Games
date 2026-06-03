import java.util.Random;
import java.util.Scanner;

public class BuscaMinas {

	    static final int SIZE  = 9;
	    static final int MINES = 12;


	    static boolean[][] mines  = new boolean[SIZE][SIZE];
	    static int[][]     board  = new int[SIZE][SIZE];
	    static boolean[][] revealed = new boolean[SIZE][SIZE];
	    static boolean[][] flagged  = new boolean[SIZE][SIZE];

	    public static void main(String[] args) {
	        placeMines();
	        calcNumbers();

	        Scanner sc = new Scanner(System.in);
	        boolean gameOver = false;

	        System.out.println("=== BUSCAMINAS 9x9 — 12 minas ===");

	        while (!gameOver) {
	            printBoard(false);

	            System.out.print("Escribe 'R' para revelar espacios o 'F' para ubicar una bandera\n ");
	            String cmd = sc.next().toUpperCase();
	            System.out.println("Ingresa la fila: ");
	            int row = sc.nextInt();
	            System.out.println("Ingresa la columna: ");
	            int col = sc.nextInt();

	            if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
	                System.out.println("Posición fuera del tablero.\n");
	                continue;
	            }

	            if (cmd.equals("F")) {
	                if (!revealed[row][col])
	                    flagged[row][col] = !flagged[row][col];
	                continue;
	            }

	            if (cmd.equals("R")) {
	                if (flagged[row][col]) {
	                    System.out.println("Celda con bandera. Quítala primero (F).\n");
	                    continue;
	                }
	                if (revealed[row][col]) {
	                    System.out.println("Celda ya revelada\n");
	                    continue;
	                }

	                if (mines[row][col]) {
	                    printBoard(true);
	                    System.out.println("Pisaste una mina, juego terminado");
	                    gameOver = true;
	                } else {
	                    reveal(row, col);
	                    if (checkWin()) {
	                        printBoard(false);
	                        System.out.println("Ganaste, revelaste todas las minas");
	                        gameOver = true;
	                    }
	                }
	            }
	        }
	        sc.close();
	    }

	    static void placeMines() {
	        Random rng = new Random();
	        int placed = 0;
	        while (placed < MINES) {
	            int r = rng.nextInt(SIZE);
	            int c = rng.nextInt(SIZE);
	            if (!mines[r][c]) {
	                mines[r][c] = true;
	                placed++;
	            }
	        }
	    }

	    static void calcNumbers() {
	        for (int r = 0; r < SIZE; r++) {
	            for (int c = 0; c < SIZE; c++) {
	                if (mines[r][c]) {
	                    board[r][c] = -1;
	                } else {
	                    board[r][c] = countNeighborMines(r, c);
	                }
	            }
	        }
	    }

	    static int countNeighborMines(int r, int c) {
	        int count = 0;
	        for (int dr = -1; dr <= 1; dr++) {
	            for (int dc = -1; dc <= 1; dc++) {
	                if (dr == 0 && dc == 0) continue;
	                int nr = r + dr;
	                int nc = c + dc;
	                if (nr >= 0 && nr < SIZE && nc >= 0 && nc < SIZE && mines[nr][nc])
	                    count++;
	            }
	        }
	        return count;
	    }

	    static void reveal(int r, int c) {
	        if (r < 0 || r >= SIZE || c < 0 || c >= SIZE) return;
	        if (revealed[r][c] || flagged[r][c]) return;

	        revealed[r][c] = true;

	        if (board[r][c] == 0) {
	            for (int dr = -1; dr <= 1; dr++)
	                for (int dc = -1; dc <= 1; dc++)
	                    if (dr != 0 || dc != 0)
	                        reveal(r + dr, c + dc);
	        }
	    }

	    static boolean checkWin() {
	        for (int r = 0; r < SIZE; r++)
	            for (int c = 0; c < SIZE; c++)
	                if (!mines[r][c] && !revealed[r][c])
	                    return false;
	        return true;
	    }

	    static void printBoard(boolean showAll) {
	        System.out.println();
	        System.out.print("    ");
	        for (int c = 0; c < SIZE; c++) System.out.print(c + " ");
	        System.out.println();
	        System.out.print("    ");
	        for (int c = 0; c < SIZE; c++) System.out.print("- ");
	        System.out.println();

	        for (int r = 0; r < SIZE; r++) {
	            System.out.print(r + " | ");
	            for (int c = 0; c < SIZE; c++) {
	                if (showAll && mines[r][c]) {
	                    System.out.print("M ");
	                } else if (flagged[r][c] && !revealed[r][c]) {
	                    System.out.print("F ");
	                } else if (!revealed[r][c]) {
	                    System.out.print(". ");
	                } else if (board[r][c] == 0) {
	                    System.out.print("* ");
	                } else {
	                    System.out.print(board[r][c] + " ");
	                }
	            }
	            System.out.println();
	        }
	        System.out.println();
	    }
	}