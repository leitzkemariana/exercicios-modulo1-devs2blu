import java.util.Scanner;

public class Questao06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o saldo médio: ");
        double saldo = sc.nextDouble();

        if (saldo >=0 && saldo<=200){
            System.out.println("Saldo: R$" + saldo);
            System.out.println("Crédito: R$" + 0.00);
        } else if (saldo>=201 && saldo<=400) {
            System.out.println("Saldo: R$" + saldo);
            System.out.println("Crédito: R$" + (saldo*0.2));
        } else if (saldo>=401 && saldo<=600) {
            System.out.println("Saldo: R$" + saldo);
            System.out.println("Crédito: R$" + (saldo*0.3));
        } else if (saldo>=601) {
            System.out.println("Saldo: R$" + saldo);
            System.out.println("Crédito: R$" + (saldo*0.4));
        } else{
            System.out.println("Saldo abaixo de 0 !");
            System.out.println("Saldo: R$" + saldo);
        }

        sc.close();
    }
}
