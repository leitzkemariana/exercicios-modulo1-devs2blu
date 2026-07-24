import java.util.Scanner;

public class Questao08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valor = sc.nextDouble();

        System.out.print("Informe a forma de pagamento: ");
        String forma = sc.next();

        if (valor>=100 && forma.equalsIgnoreCase("dinheiro")) {
            System.out.println("Valor a ser pago: R$" + (valor - (valor * 0.1)));
        } else {
            System.out.println("Valor a ser pago: R$" + valor);
        }

        sc.close();
    }
}
