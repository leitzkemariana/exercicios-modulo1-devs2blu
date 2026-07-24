import java.util.Scanner;

public class Questao09 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Valor: ");
        double valor = sc.nextDouble();

        double desconto = valor*0.09;
        valor-=desconto;

        System.out.printf("\nNovo valor: R$%.2f", valor);

        sc.close();
    }
}
