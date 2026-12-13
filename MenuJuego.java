/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buscaminas;

import java.util.Scanner;

// Clase encargada de la interaccion con el usuario y el flujo del juego
public class MenuJuego {

    // Atributo de instancia para leer texto desde la consola
    private Scanner entradaTeclado;

    // inicializa el lector de consola
    public MenuJuego() {
        entradaTeclado = new Scanner(System.in);
    }

    // Inicia el programa mostrando portada, presione Enter y abriendo el menu
    public void iniciar() {
        mostrarPortada();
        esperarEnter();
        bucleMenuPrincipal();
    }

    // Imprime la portada inicial con datos del estudiante
    private void mostrarPortada() {
        System.out.println("--------------------------------------------------");
        System.out.println("Nombre: Rodrigo Emilio Cos Matzir");
        System.out.println("Carne: 202505103");
        System.out.println("IPC1 \"A\" Practica 1");
        System.out.println("o_o");
        System.out.println("                 BUSCAMINAS!!!!");
        System.out.println("--------------------------------------------------");
        System.out.print("Presione la tecla Enter para continuar...");
    }

    // Pausa hasta que el usuario presione Enter
    // el nextLine lee toda la línea que el usuario escribe en la consola hasta que presiona Enter
    private void esperarEnter() {
        entradaTeclado.nextLine();
    }

    // Bucle principal del menu de niveles y salida
    private void bucleMenuPrincipal() {
        int opcionElegida = 0;

        while (opcionElegida != 4) {
            imprimirMenuPrincipal();
            String textoIngresado = entradaTeclado.nextLine().trim();

            if (!esNumeroEntero(textoIngresado)) {
                System.out.println("Error: ingrese un numero valido del 1 al 4.");
            } else {
                opcionElegida = Integer.parseInt(textoIngresado);
                procesarOpcionMenu(opcionElegida);
            }
        }
    }

    // Imprime las opciones 
    private void imprimirMenuPrincipal() {
        System.out.println();
        System.out.println("--------------------------------------------------");
        System.out.println("                 BUSCAMINAS!!!");
        System.out.println("                 1. Principiante");
        System.out.println("                 2. Intermedio");
        System.out.println("                 3. Hacker");
        System.out.println("                 4. Salir");
        System.out.println("--------------------------------------------------");
        System.out.print("Ingrese Opcion: ");
    }

    // Ejecuta la accion correspondiente a la opcion del menu principal
    private void procesarOpcionMenu(int opcionElegida) {
        if (opcionElegida == 1) {
            jugarPartida(1);
        } else if (opcionElegida == 2) {
            jugarPartida(2);
        } else if (opcionElegida == 3) {
            jugarPartida(3);
        } else if (opcionElegida == 4) {
            System.out.println("Saliendo de la aplicacion...");
        } else {
            System.out.println("Opcion incorrecta. Elija entre 1 y 4.");
        }
    }

    // Controla el bucle de turnos para el nivel seleccionado
    private void jugarPartida(int nivel) {
        TableroDelJuego tablero = new TableroDelJuego();
        tablero.inicializarNivel(nivel);

        boolean partidaActiva = true;

        while (partidaActiva) {
            tablero.imprimirTableroVisible();
// el comando toUpperCase nos convierte todas las letras a mayúsculas
            System.out.println("Acciones: [V] Voltear casilla | [R] Reiniciar | [S] Salir al menu");
            System.out.print("Ingrese accion: ");
            String accionElegida = entradaTeclado.nextLine().trim().toUpperCase();

            if (accionElegida.equals("V")) {
                partidaActiva = ejecutarTurnoVoltear(tablero);
            } else if (accionElegida.equals("R")) {
                System.out.println("Reiniciando nivel...");
                tablero.inicializarNivel(nivel);
            } else if (accionElegida.equals("S")) {
                System.out.println("Regresando al menu principal...");
                partidaActiva = false;
            } else {
                System.out.println("Accion no valida. Ingrese V, R o S.");
            }
        }
    }

    // Pide fila y columna, destapa la casilla y revisa si gano o perdio
    // Retorna true si la partida debe seguir, o false si termino
    private boolean ejecutarTurnoVoltear(TableroDelJuego tablero) {
        int filaElegida = leerNumeroEntero("Ingrese fila: ");
        int columnaElegida = leerNumeroEntero("Ingrese columna: ");

        boolean casillaSegura = tablero.destaparCasilla(filaElegida, columnaElegida);

        if (!casillaSegura) {
            tablero.revelarTodasLasMinas();
            tablero.imprimirTableroVisible();
            System.out.println("Perdiste! Pisaste una mina.");
            return false;
        }

        if (tablero.haGanado()) {
            tablero.imprimirTableroVisible();
            System.out.println("Ganaste! Destapaste todas las casillas seguras.");
            return false;
        }

        return true;
    }

    // Lee un numero entero desde consola usando nextLine y validacion 
    //el trim para eliminar los espacios 
    private int leerNumeroEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String textoIngresado = entradaTeclado.nextLine().trim();

            if (esNumeroEntero(textoIngresado)) {
                return Integer.parseInt(textoIngresado);
            }

            System.out.println("Error: ingrese un numero entero valido.");
        }
    }
    // el lengh nos devuelve cuántos caracteres tiene un String
    // Verifica caracter por caracter que el texto contenga solo digitos numericos
    private boolean esNumeroEntero(String texto) {
        if (texto == null || texto.length() == 0) {
            return false;
        }
// el char almacena un solo carácter
// el charAT devuelve el carácter (char) que está en la posición indice dentro del texto.
        for (int indice = 0; indice < texto.length(); indice++) {
            char caracterActual = texto.charAt(indice);
            if (!Character.isDigit(caracterActual)) {
                return false;
            }
        }

        return true;
    }
}