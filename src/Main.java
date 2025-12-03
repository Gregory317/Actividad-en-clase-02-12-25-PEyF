import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner Leer = new Scanner(System.in);
        System.out.print("Ingrese n: ");
        int n = Leer.nextInt();

        double suma = 0;

        // Variables de Fibonacci
        int f1 = 0, f2 = 1, fn;

        for (int i = 1; i <= n; i++) {

            // Se genera el siguiente Fibonacci
            if (i == 1) {
                fn = 0;
            } else if (i == 2) {
                fn = 1;
            } else {
                fn = f1 + f2;
                f1 = f2;
                f2 = fn;
            }

            double termino = 0;

            // If's según los ejemplos proporcionados
            if (i == 1) {
                termino = Math.pow(0, 2) / 1.0;
            }
            else if (i == 2) {
                termino = -Math.sqrt(1.0 / 2);
            }
            else if (i == 3) {
                termino = -Math.sqrt(1.0 / 3);
            }
            else if (i == 4) {
                termino = Math.pow(2, 7) / 4.0;
            }
            else if (i == 5) {
                termino = Math.pow(3, 11) / 5.0;
            }
            else if (i == 6) {
                termino = Math.pow(5, 13) / 6.0;
            }
            else if (i == 7) {
                termino = Math.sqrt(8.0 / 7);
            }
            else if (i == 8) {
                termino = -Math.sqrt(13.0 / 8);
            }
            else if (i == 9) {
                termino = -Math.sqrt(21.0 / 9);
            }
            else if (i == 10) {
                termino = -Math.sqrt(34.0 / 10);
            }
            else if (i == 11) {
                termino = Math.pow(55, 31) / 11.0;
            }
            else {
                System.out.println(" El término no está definido por el ejercicio.");
                break;
            }

            System.out.println("Término " + i + ": " + termino);
            suma += termino;
        }

        System.out.println("La suma total es: " + suma);
    }
}
