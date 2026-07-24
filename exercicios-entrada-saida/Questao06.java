import java.util.Scanner;

public class Questao06 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Número de folhas do livro: ");
        int folhas = sc.nextInt();
        double total = (folhas*2)*0.08;

        System.out.printf("\nTotal: R$%.2f", total);

        sc.close();
    }
}
