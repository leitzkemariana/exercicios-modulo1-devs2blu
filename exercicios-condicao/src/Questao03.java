import java.util.Scanner;

public class Questao03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a fruta: ");
        String fruta = sc.nextLine();

        System.out.print("Digite o valor unitário: ");
        double valor = sc.nextDouble();

        double valorCaixa = 0;

        if (fruta.equalsIgnoreCase("laranja")) {
            valorCaixa = 60*valor;
            System.out.println("Valor da caixa de " + fruta + " : R$" + valorCaixa);
        } else if (fruta.equalsIgnoreCase("limão")) {
            valorCaixa = 80*valor;
            System.out.println("Valor da caixa de " + fruta + " :  R$" + valorCaixa);
        } else if (fruta.equalsIgnoreCase("morango")) {
            valorCaixa = 20*valor;
            System.out.println("Valor da caixa de " + fruta + " : R$" + valorCaixa);
        } else {
            System.out.println("Fruta indisponível");
        }

        sc.close();
    }
}
