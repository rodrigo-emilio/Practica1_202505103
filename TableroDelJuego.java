/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buscaminas;

import java.util.Random;

// Clase encargada de construir el tablero, colocar minas y manejar las casillas
public class TableroDelJuego {

    // Atributos del objeto tablero
    private Random generadorAleatorio;
    private String[][] matrizMinas;
    private String[][] matrizVisible;
    private String nombreNivel;
    private int cantidadFilas;
    private int cantidadColumnas;
    private int totalMinas;

    //  crea el generador de numeros aleatorios
    public TableroDelJuego() {
        generadorAleatorio = new Random();
    }

    // Configura filas, columnas, minas y nombre segun el nivel elegido
    public void inicializarNivel(int nivel) {
        if (nivel == 1) {
            cantidadFilas = 4;
            cantidadColumnas = 4;
            totalMinas = 4;
            nombreNivel = "NIVEL PRINCIPIANTE";
        } else if (nivel == 2) {
            cantidadFilas = 6;
            cantidadColumnas = 6;
            totalMinas = 8;
            nombreNivel = "NIVEL INTERMEDIO";
        } else if (nivel == 3) {
            cantidadFilas = 8;
            cantidadColumnas = 8;
            totalMinas = 12;
            nombreNivel = "NIVEL hacker";
        } else {
            cantidadFilas = 4;
            cantidadColumnas = 4;
            totalMinas = 4;
            nombreNivel = "NIVEL PRINCIPIANTE";
        }

        matrizMinas = new String[cantidadFilas][cantidadColumnas];
        matrizVisible = new String[cantidadFilas][cantidadColumnas];

        limpiarTableros();
        colocarMinasAleatorias();
    }

    // Coloca "X" en todas las casillas visibles y vacia la matriz interna de minas
    private void limpiarTableros() {
        for (int filaTablero = 0; filaTablero < cantidadFilas; filaTablero++) {
            for (int columnaTablero = 0; columnaTablero < cantidadColumnas; columnaTablero++) {
                matrizVisible[filaTablero][columnaTablero] = "X";
                matrizMinas[filaTablero][columnaTablero] = "";
            }
        }
    }

    // Ubica totalMinas en posiciones distintas dentro del tablero 
    private void colocarMinasAleatorias() {
        int minasColocadas = 0;

        while (minasColocadas < totalMinas) {
            int filaAleatoria = generadorAleatorio.nextInt(cantidadFilas);
            int columnaAleatoria = generadorAleatorio.nextInt(cantidadColumnas);

            if (!matrizMinas[filaAleatoria][columnaAleatoria].equals("*")) {
                matrizMinas[filaAleatoria][columnaAleatoria] = "*";
                minasColocadas = minasColocadas + 1;
            }
        }
    }

    // Imprime el tablero visible para el jugador en consola
    public void imprimirTableroVisible() {
        System.out.println();
        System.out.println("                 " + nombreNivel);

        for (int filaTablero = 0; filaTablero < cantidadFilas; filaTablero++) {
            System.out.print("                 ");
            for (int columnaTablero = 0; columnaTablero < cantidadColumnas; columnaTablero++) {
                System.out.print("[" + matrizVisible[filaTablero][columnaTablero] + "] ");
            }
            System.out.println();
        }
    }

    // Cuenta cuantas minas rodean a una casilla en sus 8 direcciones vecinas
    public int contarMinasAlrededor(int fila, int columna) {
        int minasEncontradas = 0;

        for (int desplazamientoFila = -1; desplazamientoFila <= 1; desplazamientoFila++) {
            for (int desplazamientoColumna = -1; desplazamientoColumna <= 1; desplazamientoColumna++) {
                //el boolean nos sirve para validar cuando es un si y un no 
                boolean esMismaCasilla = (desplazamientoFila == 0 && desplazamientoColumna == 0);

                if (!esMismaCasilla) {
                    int vecinaFila = fila + desplazamientoFila;
                    int vecinaColumna = columna + desplazamientoColumna;

                    if (estaDentroDelTablero(vecinaFila, vecinaColumna)) {
                        if (matrizMinas[vecinaFila][vecinaColumna].equals("*")) {
                            minasEncontradas = minasEncontradas + 1;
                        }
                    }
                }
            }
        }

        return minasEncontradas;
    }

    // Revisa si una coordenada de fila y columna existe dentro de las matrices
    private boolean estaDentroDelTablero(int fila, int columna) {
        if (fila < 0 || fila >= cantidadFilas) {
            return false;
        }
        if (columna < 0 || columna >= cantidadColumnas) {
            return false;
        }
        return true;
    }

    // Determina el texto que se mostrara en una casilla sin mina
    private String obtenerTextoCasillaSegura(int fila, int columna) {
        int minasAlrededor = contarMinasAlrededor(fila, columna);
        if (minasAlrededor == 0) {
            return "0";
        } else {
            return String.valueOf(minasAlrededor);
        }
    }

    // Destapa la casilla elegida y revisa arriba, abajo, izquierda y derecha
    // Retorna false si el jugador piso una mina, o true si continua jugando
    public boolean destaparCasilla(int fila, int columna) {
        if (!estaDentroDelTablero(fila, columna)) {
            System.out.println("Coordenadas fuera de rango.");
            return true;
        }

        if (matrizMinas[fila][columna].equals("*")) {
            matrizVisible[fila][columna] = "*";
            return false;
        }

        matrizVisible[fila][columna] = obtenerTextoCasillaSegura(fila, columna);

        // Revisar casillas vecinas: arriba, abajo, izquierda y derecha
        destaparVecinaSiEsSegura(fila - 1, columna);
        destaparVecinaSiEsSegura(fila + 1, columna);
        destaparVecinaSiEsSegura(fila, columna - 1);
        destaparVecinaSiEsSegura(fila, columna + 1);

        return true;
    }

    // Destapa una casilla vecina solo si esta tapada con "X" y no tiene mina
    private void destaparVecinaSiEsSegura(int fila, int columna) {
        if (estaDentroDelTablero(fila, columna)) {
            boolean estaTapada = matrizVisible[fila][columna].equals("X");
            boolean noEsMina = !matrizMinas[fila][columna].equals("*");

            if (estaTapada && noEsMina) {
                matrizVisible[fila][columna] = obtenerTextoCasillaSegura(fila, columna);
            }
        }
    }

    // Verifica si ya no quedan casillas seguras tapadas con "X"
    public boolean haGanado() {
        for (int filaTablero = 0; filaTablero < cantidadFilas; filaTablero++) {
            for (int columnaTablero = 0; columnaTablero < cantidadColumnas; columnaTablero++) {
                boolean noEsMina = !matrizMinas[filaTablero][columnaTablero].equals("*");
                boolean sigueTapada = matrizVisible[filaTablero][columnaTablero].equals("X");

                if (noEsMina && sigueTapada) {
                    return false;
                }
            }
        }
        return true;
    }

    // Revela todas las minas en el tablero visible al perder la partida
    public void revelarTodasLasMinas() {
        for (int filaTablero = 0; filaTablero < cantidadFilas; filaTablero++) {
            for (int columnaTablero = 0; columnaTablero < cantidadColumnas; columnaTablero++) {
                if (matrizMinas[filaTablero][columnaTablero].equals("*")) {
                    matrizVisible[filaTablero][columnaTablero] = "*";
                }
            }
        }
    }
}
