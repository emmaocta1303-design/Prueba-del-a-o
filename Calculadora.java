import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("=== Calculadora ===");
            System.out.print("Primer numero: ");
            double a = leerNumero(scanner);

            System.out.print("Operacion (+, -, *, /): ");
            String operacion = scanner.next();

            System.out.print("Segundo numero: ");
            double b = leerNumero(scanner);

            double resultado;

            switch (operacion) {
                case "+":
                    resultado = a + b;
                    break;
                case "-":
                    resultado = a - b;
                    break;
                case "*":
                    resultado = a * b;
                    break;
                case "/":
                    if (b == 0) {
                        System.out.println("Error: no se puede dividir entre cero.");
                        continuar = preguntarSiContinua(scanner);
                        continue;
                    }
                    resultado = a / b;
                    break;
                default:
                    System.out.println("Operacion no valida.");
                    continuar = preguntarSiContinua(scanner);
                    continue;
            }

            System.out.println("Resultado: " + resultado);
            continuar = preguntarSiContinua(scanner);
        }

        scanner.close();
    }

    private static double leerNumero(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Ingresa un numero valido: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    private static boolean preguntarSiContinua(Scanner scanner) {
        System.out.print("Deseas realizar otra operacion? (s/n): ");
        return scanner.next().equalsIgnoreCase("s");
    }
}
