import java.util.Scanner;

public class Questao05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int notas100 = 0, notas10 = 0, notas1 = 0;
        double troco;

        System.out.print("Informe o valor da compra: ");
        double valorCompra = sc.nextDouble();

        System.out.print("Informe o valor da pagamento: ");
        double valorPagamento = sc.nextDouble();

        if (valorPagamento < valorCompra) {
            System.out.println("Pagamento Negado");
        } else {
            troco = valorPagamento - valorCompra;

            System.out.println();
            System.out.println("Troco: R$" + (troco));

            while (troco != 0){
                if (troco%100 == 0){
                    notas100++;
                    troco -= 100;
                } else if (troco%10 == 0){
                    notas10++;
                    troco -= 10;
                } else {
                    notas1++;
                    troco -= 1;
                }
            }

            System.out.println("Notas de 100: " + notas100);
            System.out.println("Notas de 10: " +notas10);
            System.out.println("Notas de 1: " +notas1);
        }

        sc.close();
    }
}
