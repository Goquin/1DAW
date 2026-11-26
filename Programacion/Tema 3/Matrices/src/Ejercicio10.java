import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int i = 1;

        //Solicitud de N (como es un cuadrado la matriz sera de NxN

        System.out.print("Introduzca el valor de N: ");
        int N = sc.nextInt();

        int cuadrado[][] = new int[N][N];

        //Guardamos los valores para cada posicion//

        for (int f = 0; f < cuadrado.length ; f++) {

            for (int c = 0; c < cuadrado[f].length ; c++) {

            if ((f-1 == c)) {
                cuadrado[f][c] = N;
            }else if (f > c) {
                cuadrado[f][c] = N - (f-(c+1));
            } else {
                cuadrado[f][c] = c + i;
            }

            System.out.print(cuadrado[f][c]);

            }
            i--;
            System.out.println();
        }

    }
}
