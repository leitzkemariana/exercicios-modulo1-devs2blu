import java.util.Scanner;

public class Questao09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma letra: ");
        String letra = sc.nextLine();

        if (letra.equalsIgnoreCase("a") || letra.equalsIgnoreCase("e")
                || letra.equalsIgnoreCase("i") || letra.equalsIgnoreCase("o")
                || letra.equalsIgnoreCase("u")) {
            System.out.println("A letra " + letra + " é uma vogal");
        } else {
            System.out.println("A letra " + letra + " é uma consoante");
        }

        sc.close();
    }
}
