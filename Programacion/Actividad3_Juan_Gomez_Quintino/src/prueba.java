import java.util.Scanner;

public class prueba {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int entrada = 0;
        while (true) {
            if (!scan.hasNextInt()) {
                System.out.println("Error");
                scan.next();
                continue;
            }
            entrada = scan.nextInt();
            if (entrada < 1 || entrada > 3) {
                System.out.println("Fuera de rango");
            } else {
                break;
            }
        }
    }
}
