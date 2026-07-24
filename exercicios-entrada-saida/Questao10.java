import java.util.Scanner;

public class Questao10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Salário base: ");
        double salario = sc.nextDouble();

        double gratificacao = salario*0.05;
        double imposto = salario*0.07;

        double salarioTotal = salario +  gratificacao - imposto;

        System.out.printf("Salário a receber: R$%.2f", salarioTotal);

        sc.close();
    }
}
