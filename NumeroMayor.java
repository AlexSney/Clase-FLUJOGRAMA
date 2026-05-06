import java.util.Scanner;

public class NumeroMayor {

    public void NumeroM() {

        Scanner scanner = new Scanner(System.in);

        double a, b, c;

        System.out.println("¿Cuál es el número mayor?");

        System.out.print("Ingrese el primer número: ");
        a = scanner.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        b = scanner.nextDouble();

        System.out.print("Ingrese el tercer número: ");
        c = scanner.nextDouble();

        if (a > b && a > c) {

            System.out.println("El número mayor es: " + a);

        } else if (b > a && b > c) {

            System.out.println("El número mayor es: " + b);

        } else if (c > a && c > b) {

            System.out.println("El número mayor es: " + c);

        } else {

            System.out.println("Hay números iguales");
        }
    }
}