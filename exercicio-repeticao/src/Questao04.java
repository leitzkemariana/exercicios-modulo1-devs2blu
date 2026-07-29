import java.util.Scanner;

public class Questao04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String senha = "1234";

        for (int i = 1; i <= 3; i++) {
            System.out.print("Digite a senha: ");
            String tentativa = sc.nextLine();

            if (tentativa.equals(senha)) {
                System.out.println("Senha correta!");
                break;
            } else {
                System.out.println("Senha incorreta!");
            }

        }

        sc.close();
    }
}
