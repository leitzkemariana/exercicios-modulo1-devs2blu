import java.util.Scanner;

public class Questao03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um númeo inteiro: ");
        int num = sc.nextInt();

        int divisores = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                ++divisores;
            }
        }

        System.out.println("O número " + num + (divisores<=2?" é primo":" não é primo"));

        sc.close();
    }
}
