/** Juan Gómez Quintino
 * 1 º DAW Programacion
 *Programa que realiza operaciones con los valores de una matriz con tamaño variable y valores generados aleatoriamente
 * 09/12/2026*/

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);


        //Variables
        int opcion;
        int filas = 0;
        int columnas = 0;
        int matriz[][] = null;
        int vector[] = null;
        boolean matrizExiste = false;
        boolean operacionExiste = false;
        int factorial = 1;
        int aux = 0;



        while (true) {

                //Printeo del menu en bucle hasta que se elija la opcion 6.
            System.out.print("\n\n1.Generar matriz");
            System.out.print("\n2.Suma de los cuadrados");
            System.out.print("\n3.Suma de los divisores");
            System.out.print("\n4.Suma de los factoriales");
            System.out.print("\n5.Mostrar array resultante");
            System.out.print("\n6.Salir");

            do { //Validacion de la opcion elegida del menu//
                System.out.print("\nElige una opción: ");

                if (sc.hasNextInt()) {
                    opcion= sc.nextInt();
                    if (opcion > 0 && opcion < 7) {
                        break;
                    }else {
                        System.out.print("Opción no válida. Introduce un número entre 1 y 6.");
                    }
                }else {
                    sc.next();
                    System.out.print("Error: debes introducir un número entero.");
                }
            } while (true);

            switch (opcion) { //Switch con las distintas opciones del menu//

                case 1 : //Generacion de la matriz, con la comprobacion de que los valores para filas y columnas sean correctos y con una variable auxiliar para saber cuano se ha generado y cuando no//
                    do {
                        System.out.print("Introduce el número de filas: ");

                        if (sc.hasNextInt()) {
                            filas = sc.nextInt();
                            if (filas < 11 && filas > 0) {
                                break;
                            }else {
                                System.out.println("Error: debes introducir un número entre 1 y 10.");
                            }
                        }else {
                            System.out.println("Error: debes introducir un número entero.");
                            sc.next();
                        }
                    } while (true);
                    do {
                        System.out.print("Introduce el número de columnas: ");

                        if (sc.hasNextInt()) {
                            columnas = sc.nextInt();
                            if (columnas < 11 && columnas > 0) {
                                break;
                            }else {
                                System.out.println("Error: debes introducir un número entre 1 y 10.");
                            }
                        }else {
                            System.out.println("Error: debes introducir un número entero.");
                            sc.next();
                        }
                    }while (true);

                    System.out.println("Matriz generada correctamente.");

                    //Creacion de la matriz con las dimensiones introducidad y posterior printeo//

                    matriz = new int[filas][columnas];

                    for (int i = 0; i < filas ; i++) {
                        for (int j = 0 ; j < columnas ; j++) {
                            matriz[i][j] = (int) (Math.random() *(11 - i))+ i;
                        }
                    }

                    System.out.print("Matriz:");
                    for (int i = 0; i < filas ; i++) {
                        for (int j = 0 ; j < columnas ; j++) {
                            if (j == 0) {
                                System.out.print("\n" + matriz[i][j] + " ");
                            } else {
                                System.out.print(matriz[i][j] + " ");
                            }
                        }
                    }
                    matrizExiste = true;
                    break;

                case 2 : //Suma de los cuadrados//

                    if (matrizExiste) {
                        vector = new int [filas];

                        for (int i = 0; i < filas ; i++) {
                            for (int j = 0 ; j < columnas ; j++) {
                                vector[i] = matriz[i][j] * matriz[i][j] + vector[i];
                            }
                        }
                        System.out.print("Operacion realizada correctamente.");
                        operacionExiste = true;
                    } else {
                        System.out.print("La matriz todavía no ha sido generada.");
                    }

                    break;

                case 3 ://Suma de los divisores//

                    if (matrizExiste) {
                        vector= new int [filas];

                        for (int i = 0; i < filas ; i++) {
                            for (int j = 0; j < columnas ; j++) {
                                for (int k = 1 ; k <= 10 ; k++) {
                                    if (matriz[i][j] % k == 0) {
                                        vector[i] = k + vector[i];
                                    }
                                }
                            }
                        }
                        System.out.print("Operacion realizada correctamente.");
                        operacionExiste = true;
                    } else {
                        System.out.print("La matriz todavía no ha sido generada.");
                    }
                    break;

                case 4: // Suma de los factoriales//
                    if (matrizExiste) {
                        vector = new int [filas];

                        for (int i = 0; i < filas ; i++) {
                            for (int j = 0 ; j < columnas ; j++) {
                                factorial = 1;
                                if (matriz[i][j] == 0){
                                    vector[i] = vector[i] +1;
                                } else {
                                    aux = matriz[i][j];
                                    while (aux > 1) {
                                        factorial = factorial * aux;
                                        aux--;

                                    }
                                    vector[i] = vector[i] + factorial;
                                }
                            }
                        }

                        System.out.print("Operacion realizada correctamente.");
                        operacionExiste = true;
                    } else {
                        System.out.print("La matriz todavia no ha sido generada.");
                    }
                    break;

                case 5 : //Chekeo con la variable que me dice si se ha realizado una operacion, y en caso de que si, muestro el correspondiente vector//
                    if (operacionExiste) {
                        System.out.println("Array resultante:");
                        for (int i = 0; i < filas ; i++) {
                            if (i + 1 == filas) {
                                System.out.print(vector[i]);
                            } else{
                                System.out.print(vector[i] + "|");
                            }
                            Thread.sleep(1000);
                        }
                    } else {
                        System.out.print("Todavía no se ha realizado ninguna operación.");
                    }
                    break;
            }

            if (opcion == 6) { //Para abandonar el buvle del menu//
                System.out.print("Programa finalizado.");
                break;
            }

        }

    }
}