import java.util.Scanner;

public class Questao01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor do primeiro cateto: ");
        double cat1 = sc.nextDouble();

        System.out.println("Digite o valor do segundo cateto: ");
        double cat2 = sc.nextDouble();

        double hipotenusa = Math.sqrt(Math.pow(cat1, 2) + Math.pow(cat2, 2));
        System.out.println("Hipotenusa: " + hipotenusa);

        sc.close();
    }
}