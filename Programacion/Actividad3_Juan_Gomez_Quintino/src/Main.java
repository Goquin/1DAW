import java.util.Scanner;

/**Juan Gomez Quintino
 * Juego de tres en raya
 * 30/11/2026*/

public class Main {
    public static void main(String[] args) throws InterruptedException{

        Scanner sc = new Scanner(System.in);

        //Declaracion de la matriz del tablero//

        char tablero[][] = {{' ',' ',' '},{' ',' ',' '},{' ',' ',' '}};

        //Variables//
        String jugador1;
        String jugador2;
        char fichaJugador1;
        char fichaJugador2;
        boolean ganador = false;
        int posicion;
        int columna;
        int fila;

        //Introduccion de los nombres de los jugadores//
        System.out.print("Introduzca el nombre del Jugador 1: ");
        jugador1 = sc.nextLine();

        System.out.print("Introduzca el nombre del jugador 2: ");
        jugador2 = sc.nextLine();

        // Seleccion de X o O, incluyendo validacion para comprobar que selleciona una ficha valida//

        do {
            System.out.print("¿Qué ficha deseas ser, " + jugador1 + "(x/o)?");
            if (sc.hasNext()) {
                fichaJugador1=sc.next().charAt(0);
                if (fichaJugador1 == 'x' || fichaJugador1 == 'o' ) {
                    System.out.print(jugador1 + " sera " + fichaJugador1);
                    if (fichaJugador1 == 'x') {
                        fichaJugador2 = 'o';
                        System.out.print("\n" + jugador2 + " sera " + fichaJugador2);
                    } else {
                        fichaJugador2 = 'x';
                        System.out.print("\n" + jugador2 + " sera " + fichaJugador2);
                    }
                    break;
                }else {
                    System.out.print("Error, no has selecionado una ficha valida.");
                }

            }else {
                System.out.print("No has seleccionado una ficha.");
                sc.nextLine();
            }
        }while(true);

        //Sorteo para ver quien empieza, junto con animacion para informarlo//

        int sorteo = (int) (Math.random()*2) + 1 ;

        System.out.print("\nDecididiendo quien empieza");
        for (int i = 0; i < 5 ; i++) {
            System.out.print("...");
            Thread.sleep(1000);

        }
        if (sorteo == 1) {
            System.out.print("\nEmpiezan las " + fichaJugador1);
            while (!ganador) {
                for (int j = 0; j < 9; j++) {
                    if (j % 2 == 0) {
                        do {
                            System.out.print("\nTurno de " + jugador1 + ". ¿Que casilla quieres marcar? (fc) : ");
                            if (sc.hasNextInt()) {
                                posicion = sc.nextInt();
                                if (posicion == 11 || posicion == 12 || posicion == 13 || posicion == 21 || posicion == 22 || posicion == 23 || posicion == 31 || posicion == 32 || posicion == 33) {

                                    fila = posicion / 10 - 1;
                                    columna = posicion % 10 - 1;

                                    if (tablero[fila][columna] == ' ') {
                                        tablero[fila][columna] = fichaJugador1;
                                        break;
                                    } else {
                                        System.out.println("Error, esa casilla ya esta marcada.");
                                    }

                                } else {
                                    System.out.println("Combinacion no valida, error.");
                                }
                            } else {
                                System.out.println("Error.Introduzca numeros validos.");
                                sc.next();
                            }

                        } while (true);

                        imprimirTablero(tablero);

                    } else {
                        do {
                            System.out.print("\nTurno de " + jugador2 + ". ¿Que casilla quieres marcar? (fc) : ");
                            if (sc.hasNextInt()) {
                                posicion = sc.nextInt();
                                if (posicion == 11 || posicion == 12 || posicion == 13 || posicion == 21 || posicion == 22 || posicion == 23 || posicion == 31 || posicion == 32 || posicion == 33) {
                                    String texto = String.valueOf(posicion);
                                    fila = posicion / 10 - 1;
                                    columna = posicion % 10 - 1;
                                    if (tablero[fila][columna] == ' ') {
                                        tablero[fila][columna] = fichaJugador2;
                                        break;
                                    } else {
                                        System.out.println("Error, esa casilla ya esta marcada.");
                                    }
                                } else {
                                    System.out.println("Combinacion no valida, error.");
                                }
                            } else {
                                System.out.println("Error.Introduzca numeros validos.");
                                sc.next();
                            }
                        } while (true);
                        imprimirTablero(tablero);
                    }
                    if (haGanado(tablero, fichaJugador1)) {
                        ganador = true;
                        System.out.println("\n¡Felicidades, " + jugador1 + "! Has ganado con las " + fichaJugador1 + ".");
                        break;
                    }
                    if (haGanado(tablero, fichaJugador2)) {
                        ganador = true;
                        System.out.println("\n¡Felicidades, " + jugador2 + "! Has ganado con las " + fichaJugador2 + ".");
                        break;
                    }
                }

                tablero = new char[][]{
                        {' ', ' ', ' '},
                        {' ', ' ', ' '},
                        {' ', ' ', ' '}
                };
                if (!ganador) {
                    System.out.print("Nadie ha ganado, empezando de nuevo.");
                    for (int i = 0; i < 5; i++) {
                        System.out.print("...");
                        Thread.sleep(1000);

                    }
                }
            }
        } else {
            System.out.print("\nEmpiezan las " + fichaJugador2);
            while (!ganador) {
                for (int j = 0; j < 9; j++) {
                    if (j % 2 == 0) {
                        do {
                            System.out.print("\nTurno de " + jugador2 + ". ¿Que casilla quieres marcar? (fc) : ");
                            if (sc.hasNextInt()) {
                                posicion = sc.nextInt();
                                if (posicion == 11 || posicion == 12 || posicion == 13 || posicion == 21 || posicion == 22 || posicion == 23 || posicion == 31 || posicion == 32 || posicion == 33) {

                                    fila = posicion/10 - 1;
                                    columna = posicion%10 - 1;

                                    if (tablero[fila][columna] == ' ') {
                                        tablero[fila][columna] = fichaJugador2;
                                        break;
                                    } else {
                                        System.out.println("Error, esa casilla ya esta marcada.");
                                    }

                                } else {
                                    System.out.println("Combinacion no valida, error.");
                                }
                            } else {
                                System.out.println("Error.Introduzca numeros validos.");sc.next();
                            }
                        } while (true);

                        imprimirTablero(tablero);
                    } else {
                        do {
                            System.out.print("\nTurno de " + jugador1 + ". ¿Que casilla quieres marcar? (fc) : ");
                            if (sc.hasNextInt()) {
                                posicion = sc.nextInt();
                                if (posicion == 11 || posicion == 12 || posicion == 13 || posicion == 21 || posicion == 22 || posicion == 23 || posicion == 31 || posicion == 32 || posicion == 33) {

                                    fila = posicion/10 - 1;
                                    columna = posicion%10 - 1;

                                    if (tablero[fila][columna] == ' ') {
                                        tablero[fila][columna] = fichaJugador1;
                                        break;
                                    } else {
                                        System.out.println("Error, esa casilla ya esta marcada.");
                                    }

                                } else {
                                    System.out.println("Combinacion no valida, error.");
                                }
                            } else {
                                System.out.println("Error.Introduzca numeros validos.");
                                sc.next();
                            }

                        } while (true);

                        imprimirTablero(tablero);
                    }
                    if (haGanado(tablero, fichaJugador1)) {
                        ganador = true;
                        System.out.println("\n¡Felicidades, " + jugador1 + "! Has ganado con las " + fichaJugador1 + ".");
                        break;
                    }
                    if (haGanado(tablero, fichaJugador2)) {
                        ganador = true;
                        System.out.println("\n¡Felicidades, " + jugador2 + "! Has ganado con las " + fichaJugador2 + ".");
                        break;
                    }
                }
                tablero = new char[][] {
                        {' ', ' ', ' '},
                        {' ', ' ', ' '},
                        {' ', ' ', ' '}
                };
                if (!ganador) {
                    System.out.print("Nadie ha ganado, empezando de nuevo.");
                    for (int i = 0; i < 5 ; i++) {
                        System.out.print("...");
                        Thread.sleep(1000);

                    }
                }
            }
        }
    }

    static void imprimirTablero (char[][] tablero) {
        System.out.print("   " + tablero[0][0] + "   |   " + tablero[0][1] + "   |   " + tablero[0][2] + "   ");
        System.out.println("\n-------|-------|-------");
        System.out.println("   " + tablero[1][0] + "   |   " + tablero[1][1] + "   |   " + tablero[1][2] + "   ");
        System.out.println("-------|-------|-------");
        System.out.println("   " + tablero[2][0] + "   |   " + tablero[2][1] + "   |   " + tablero[2][2] + "   ");
    }


    static boolean haGanado(char[][]tablero, char fichaJugador) {
        return (tablero[0][0] == fichaJugador && tablero[0][1] == fichaJugador && tablero[0][2] == fichaJugador) ||
                (tablero[1][0] == fichaJugador && tablero[1][1] == fichaJugador && tablero[1][2] == fichaJugador) ||
                (tablero[2][0] == fichaJugador && tablero[2][1] == fichaJugador && tablero[2][2] == fichaJugador) ||
                (tablero[0][0] == fichaJugador && tablero[1][0] == fichaJugador && tablero[2][0] == fichaJugador) ||
                (tablero[0][1] == fichaJugador && tablero[1][1] == fichaJugador && tablero[2][1] == fichaJugador) ||
                (tablero[0][2] == fichaJugador && tablero[1][2] == fichaJugador && tablero[2][2] == fichaJugador) ||
                (tablero[0][0] == fichaJugador && tablero[1][1] == fichaJugador && tablero[2][2] == fichaJugador) ||
                (tablero[0][2] == fichaJugador && tablero[1][1] == fichaJugador && tablero[2][0] == fichaJugador);
    }



}

