import java.util.Scanner;

public class Questao01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número inteiro e positivo: ");
        int num = sc.nextInt();

        System.out.println((num%2==0)?"O número é par":"O número é impar");

        sc.close();
    }
}
