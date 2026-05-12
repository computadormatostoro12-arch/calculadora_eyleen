import java.util.Scanner;

public class calculadora1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        double num1 = scanner.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        double num2 = scanner.nextDouble();

        suma s = new suma();
        resta r = new resta();
        multiplicacion m = new multiplicacion();
        division d = new division();

        System.out.println("Suma: " + s.calcular(num1, num2));
        System.out.println("Resta: " + r.calcular(num1, num2));
        System.out.println("Multiplicación: " + m.calcular(num1, num2));

        if (num2 != 0) {
            System.out.println("División: " + d.calcular(num1, num2));
        } else {
            System.out.println("No se puede dividir entre cero.");
        }

        scanner.close();
    }
}