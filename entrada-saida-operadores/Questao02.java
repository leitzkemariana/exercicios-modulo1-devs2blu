import java.util.Scanner;

public class Questao02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o lado do quadrado: ");
        double lado = sc.nextDouble();

        System.out.println("A área do quadrado é: " + lado*lado);

        sc.close();
    }
}
