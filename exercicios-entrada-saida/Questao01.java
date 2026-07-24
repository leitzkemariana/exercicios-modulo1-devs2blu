import java.util.Scanner;

public class Questao01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o saldo: ");
        double valor = sc.nextDouble();
        System.out.println("Saldo com reajuste: " + (valor + valor*0.01));

        sc.close();
    }
}
