import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Variables relacionadas a las dimensiones de la matriz

        int fA;
        int cA;
        int fB;
        int cB;

        //Solicitud de las dimensiones de la matriz A y B

        System.out.print("Introduzca las filas de la matriz A: ");
        fA = sc.nextInt();

        System.out.print("Introduzca las columnas de la matriz A: ");
        cA = sc.nextInt();

        System.out.print("Introduzca las filas de la matriz B: ");
        fB = sc.nextInt();

        System.out.print("Introduzca las columnas de la matriz B: ");
        cB = sc.nextInt();

        //Declaracion de las matrices con las dimensiones introducidas

        int A[][] = new int [fA][cA];
        int B[][] = new int [fB][cB];

        //Para poder ejecutar la multiplicacion el numero de columnas en A ha de ser igual a el numero de filas en B
        //Las dimensiones seran iguales a el numero de filas en A y las columnas en B

        int AB[][] = new int[fA][cB];

        //Solicitud de los valores de la matriz A

        for (int i = 0; i < A.length ; i++) {

            for (int j = 0; j < A[i].length ; j++) {

                System.out.print("Introduzca la posicion " + i + "-" + j + " de la matriz A: ");
                A[i][j] = sc.nextInt();
                System.out.println(A[i][j]);

            }

        }

        //Solicitud de los valores de la matriz B

        for (int k = 0; k < B.length ; k++) {

            for (int l = 0; l < B[k].length ; l++) {

                System.out.print("Introduzca la posicion " + k + "-" + l + " de la matriz B: ");
                B[k][l] = sc.nextInt();

                System.out.println(B[k][l]);
            }

        }



        //Calculo de la multiplicacion y asignacion de valores de la Matriz AB

        for (int f = 0 ; f < AB.length ; f++) {

            for (int c = 0; c < AB[f].length ; c++) {

                for (int a = 0; a < cA ; a++) {

                    AB[f][c] = AB[f][c] + (A[f][a] * B[a][c]);

                }

                System.out.println(AB[f][c]);
            }

        }




    }
}
