import java.util.Scanner;

public class Questao07 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.println("Nome: " + nome);
        System.out.println("Dias vividos (aproximadamente): " + (idade*365));

        sc.close();
    }
}
