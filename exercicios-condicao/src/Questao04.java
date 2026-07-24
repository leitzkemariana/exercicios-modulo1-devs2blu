import java.util.Scanner;

public class Questao04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        double valor1 = sc.nextDouble();

        System.out.print("Digite o segundo valor: ");
        double valor2 = sc.nextDouble();

        System.out.println("1. + ");
        System.out.println("2. - ");
        System.out.println("3. * ");
        System.out.println("4. / ");
        System.out.print("Opção: ");
        int operador = sc.nextInt();

        if (operador == 1) {
            System.out.println("Resultado: " + (valor1 + valor2));
        } else if (operador == 2) {
            System.out.println("Resultado: " + (valor1 - valor2));
        } else if (operador == 3) {
            System.out.println("Resultado: " + (valor1 * valor2));
        } else if (operador == 4) {
            System.out.println("Resultado: " + (valor1 / valor2));
        } else {
            System.out.println("Opção inválida");
        }

        sc.close();
    }
}
