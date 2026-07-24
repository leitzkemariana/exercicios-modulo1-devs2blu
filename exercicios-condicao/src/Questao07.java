import java.util.Scanner;

public class Questao07 {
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

        switch (operador) {
            case 1:
                System.out.println("Resultado: " + (valor1 + valor2));
                break;
            case 2:
                System.out.println("Resultado: " + (valor1 - valor2));
                break;
            case 3:
                System.out.println("Resultado: " + (valor1 * valor2));
                break;
            case 4:
                System.out.println("Resultado: " + (valor1 / valor2));
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }
        sc.close();
    }
}
