package TicTacToe;
import java.util.Scanner;

public class TresEnRaya {
    public enum VALORESPOSIBLES {VACIO, CIRCULO, CRUZ}
    public static VALORESPOSIBLES[][] tablero;
    public enum RESULTADOSPOSIBLES {EN_JUEGO, GANADOR_A, GANADOR_B, EMPATE}
    public static RESULTADOSPOSIBLES resultado;
    public enum TURNOJUGADOR {JUGADOR_A, JUGADOR_B}
    public static TURNOJUGADOR turno;
    public static int numTiradas;
    public static int DIMENSIONES_TABLERO;

    static void main() {
        Scanner input = new Scanner(System.in);
        configuracionPartida();
        mostrarTablero(tablero);
        while (!partidaAcabada()) {
            hacerTiradas(input, turno, tablero);
            mostrarTablero(tablero);
            resultado = comprobarResultado(tablero);
            turno = cambiarTurno(turno);
        }
        mostrarResultado(resultado);
    }

    public static void configuracionPartida() {
        System.out.println("¡Bienvenido/a a TicTacToe! A continuación, elija como desea configurar su partida.");
        System.out.print("Elija la dimensión del tablero de juego (mínimo 3x3):  ");
        Scanner input = new Scanner(System.in);
        DIMENSIONES_TABLERO = input.nextInt();
        if (DIMENSIONES_TABLERO >= 3) inicializarPartida();
        else {System.out.println("Dimensiones no aceptadas.");}
    }

    public static void inicializarPartida() {
        tablero = new VALORESPOSIBLES[DIMENSIONES_TABLERO][DIMENSIONES_TABLERO];
        for(int i=0; i<tablero.length; i++) {
            for(int j=0; j<tablero[0].length; j++) {tablero[i][j] = VALORESPOSIBLES.VACIO;}
        }
        resultado = RESULTADOSPOSIBLES.EN_JUEGO;
        turno = TURNOJUGADOR.JUGADOR_A;
        numTiradas = 0;
    }
    public static void mostrarTablero(VALORESPOSIBLES[][] tablero) {
        for(int i=0; i<tablero.length; i++) {
            for(int j=0; j<tablero[0].length; j++) {
                System.out.print("|");
                switch(tablero[i][j]) {
                    case VACIO  : System.out.print(" "); break;
                    case CRUZ   : System.out.print("╳"); break;
                    case CIRCULO: System.out.print('⭕');
                }
                if (j == tablero[0].length - 1) {System.out.print("|");}
            }
            System.out.println();
        }
    }
    public static boolean partidaAcabada() {return (numTiradas == tablero.length * tablero[0].length ||
            resultado != RESULTADOSPOSIBLES.EN_JUEGO);}
    public static void hacerTiradas(Scanner input, TURNOJUGADOR turno, VALORESPOSIBLES[][] tablero) {
        int fila, columna;
        System.out.println("Turno: " + turno);
        do {
            fila = pedir("Indica la fila: ", input);
            columna = pedir("Indica la columna: ", input);
        } while (!tiradaValida(fila, columna, tablero));
        tablero[fila][columna] = (turno == TURNOJUGADOR.JUGADOR_A) ? VALORESPOSIBLES.CRUZ : VALORESPOSIBLES.CIRCULO;
        numTiradas++;
    }
    public static int pedir(String mensaje, Scanner input) {
        System.out.print(mensaje);
        return input.nextInt();
    }
    public static boolean tiradaValida(int fila, int columna, VALORESPOSIBLES[][] tablero) {
        return (fila >= 0 && fila < tablero.length &&
                columna >= 0 && columna < tablero.length &&
                tablero[fila][columna] == VALORESPOSIBLES.VACIO);
    }
    public static RESULTADOSPOSIBLES comprobarResultado(VALORESPOSIBLES[][] tablero) {
        boolean ganarFila = false;
        for(int fila = 0; fila < TresEnRaya.tablero.length; fila++) {
            boolean bool = true;
            for(int columna = 0; columna<tablero.length-1; columna++) {
                bool = bool && (tablero[fila][columna] == tablero[fila][columna + 1] &&
                        tablero[fila][columna] != VALORESPOSIBLES.VACIO);
            }
            ganarFila = bool || ganarFila;
        }

        boolean ganarColumna = false;
        for(int columna = 0; columna < TresEnRaya.tablero.length-1; columna++) {
            boolean bool = true;
            for(int fila = 0; fila < tablero.length-1; fila++) {
                bool = bool && (tablero[fila][columna] == tablero[fila + 1][columna] &&
                        tablero[fila][columna] != VALORESPOSIBLES.VACIO);
            }
            ganarColumna = bool || ganarColumna;
        }

        boolean bDA = true;
        for(int columna=0, fila = tablero.length-1; columna<tablero.length; columna++, fila--) {
            bDA = bDA && (tablero[fila][columna] == tablero[fila-1][columna+1] &&
                    tablero[fila][columna] != VALORESPOSIBLES.VACIO);
        }
        boolean ganarDiagonalA = bDA;

        boolean bDD = true;
        for(int i=0; i<tablero.length; i++) {
            bDD = bDD && (tablero[i][i] == tablero[0][0] && tablero[i][i] != VALORESPOSIBLES.VACIO);
        }
        boolean ganarDiagonalD = bDD;

        if (ganarFila || ganarColumna || ganarDiagonalA || ganarDiagonalD) {
            return (turno==TURNOJUGADOR.JUGADOR_A) ? RESULTADOSPOSIBLES.GANADOR_A : RESULTADOSPOSIBLES.GANADOR_B;
        }
        else if (numTiradas == tablero.length * tablero.length) {return RESULTADOSPOSIBLES.EMPATE;}
        else {return RESULTADOSPOSIBLES.EN_JUEGO;}
    }
    public static TURNOJUGADOR cambiarTurno(TURNOJUGADOR turno) {
        if (turno == TURNOJUGADOR.JUGADOR_A) {return TURNOJUGADOR.JUGADOR_B;}
        else {return TURNOJUGADOR.JUGADOR_A;}
    }

    public static void mostrarResultado(RESULTADOSPOSIBLES res) {
        if (res == RESULTADOSPOSIBLES.EMPATE) {System.out.println("Empate, no hay ganadores.");}
        else if (res == RESULTADOSPOSIBLES.GANADOR_A) {System.out.println("El ganador es Jugador A.");}
        else if (res == RESULTADOSPOSIBLES.GANADOR_B) {System.out.println("El ganador es Jugador B:");}
    }
}