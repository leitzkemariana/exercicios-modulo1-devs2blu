import java.util.Scanner;

public class Questao05 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Minutos usados: ");
        double min = sc.nextDouble();
        double valor = (min/60)*2.30;

        System.out.printf("\nTotal a ser pago: R$%.2f", valor);

        sc.close();
    }
}
