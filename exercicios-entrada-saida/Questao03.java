import java.util.Scanner;

public class Questao03 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Primeiro número: ");
        double num1 = sc.nextDouble();

        System.out.print("Segundo número: ");
        double num2 = sc.nextDouble();

        System.out.println();
        System.out.println("Soma dos valores: " + (num1+num2));
        System.out.println("Dobro da soma: " + (num1+num2)*2);
        System.out.println("Dobro de " + num1 + " : " + (num1*2));
        System.out.println("Dobro de " + num2 + " : " + (num2*2));

        sc.close();
    }
}
