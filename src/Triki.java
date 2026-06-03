import java.util.Scanner;

public class Triki {

	static char[] tablero = {'1','2','3','4','5','6','7','8','9'};
    static char jugadorActual = 'X';
	
	public static void main(String[] args) {
		int movimientos = 0;

		Scanner sc = new Scanner(System.in);
		System.out.println("-------TRIKI-------");
		System.out.println("Elige una casilla (1-9): ");
		
		while(true) {
			mostrarTablero();
			System.out.println("Turno de: "+jugadorActual);
			System.out.println("escoga la casilla: ");
			int casilla = sc.nextInt();
			if (casilla < 1 || casilla > 9) {
				System.out.println("Casilla invalida!!");
				System.out.println("Elija nuevamente (1-9)");
				continue;
			}
			if(tablero[casilla - 1] == 'X' || tablero[casilla-1] == 'O') {
				System.out.println("Casilla ocupada, intenta con una diferente");
				continue;
			}
			
			tablero[casilla - 1] = jugadorActual;
			movimientos++;
			if (hayGanador()) {
				mostrarTablero();
				System.out.println("Ha ganado el jugador: "+jugadorActual +"=D ");
				break;
			}
			if(movimientos == 9) {
				mostrarTablero();
				System.out.println("Ha habido un empate D=");
				break;
			}
			jugadorActual = (jugadorActual == 'X') ? 'O' : 'X';
		}
		sc.close();
		
	}
	
	   public static void mostrarTablero() {
	        System.out.println();
	        System.out.println(" " + tablero[0] + " | " + tablero[1] + " | " + tablero[2]);
	        System.out.println("---+---+---");
	        System.out.println(" " + tablero[3] + " | " + tablero[4] + " | " + tablero[5]);
	        System.out.println("---+---+---");
	        System.out.println(" " + tablero[6] + " | " + tablero[7] + " | " + tablero[8]);
	        System.out.println();
	    }
	   static boolean hayGanador() {
	        int[][] combinaciones = {
	            {0,1,2}, {3,4,5}, {6,7,8}, 
	            {0,3,6}, {1,4,7}, {2,5,8}, 
	            {0,4,8}, {2,4,6}   
	        };

	        for (int[] combo : combinaciones) {
	            if (tablero[combo[0]] == jugadorActual &&
	                tablero[combo[1]] == jugadorActual &&
	                tablero[combo[2]] == jugadorActual) {
	                return true;
	            }
	        }
	        return false;
	    }
}
