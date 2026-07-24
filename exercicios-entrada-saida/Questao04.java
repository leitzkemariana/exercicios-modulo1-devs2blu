import java.util.Scanner;

public class Questao04 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu ano de nascimento: ");
        int ano = sc.nextInt();

        System.out.println("Sua idade: " + (2026-ano));

        sc.close();
    }
}
