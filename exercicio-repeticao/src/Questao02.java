import java.util.Scanner;

public class Questao02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número inicial do intervalo: ");
        int numInicial = sc.nextInt();

        System.out.print("Digite o número final do intervalo: ");
        int numFinal = sc.nextInt();

        int soma = 0;

        for (int i = numInicial; i<numFinal; i++) {
            if (i%2 == 0){
                System.out.print(i + " ");
                soma += i;
            }
        }

        System.out.println();
        System.out.println("Soma: "+ soma);

        sc.close();
    }
}
