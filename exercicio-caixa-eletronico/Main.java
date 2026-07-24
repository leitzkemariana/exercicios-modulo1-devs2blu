import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CaixaEletronico caixa = new CaixaEletronico(5, 10, 10, 20);

        while (true) {
            System.out.println("------------ Menu ------------");
            System.out.println("1. Verificar Saldo/Estoque");
            System.out.println("2. Realizar Saque");
            System.out.println("3. Sair");
            System.out.println("------------------------------");

            int opcao=0;

            try{
                System.out.print("Opção: ");
                opcao = sc.nextInt();

            } catch (InputMismatchException e) {
                System.out.println("Valor inválido");
                System.out.println();
                sc.nextLine();
                continue;
            }


            if (opcao == 1) {
                System.out.println(caixa.verificarEstoque());
                System.out.println("------------------------------");
                System.out.println("Total = R$ " + caixa.verificarSaldo());
                System.out.println();

            } else if (opcao == 2) {
                while (true) {
                    System.out.print("Valor que deseja sacar: ");
                    int valor = sc.nextInt();

                    if (valor%10 != 0 || valor <10){
                        System.out.println("Valor Inválido");
                        System.out.println("O valor deve ser um múltiplo de 10 e maior que 10");
                        System.out.println();

                    } else{
                        caixa.realizarSaque(valor);
                        break;
                    }
                }

            } else if  (opcao == 3) {
                break;

            } else {
                System.out.println("Informe um número válido!");
                System.out.println();
            }

        }

        sc.close();
    }
}