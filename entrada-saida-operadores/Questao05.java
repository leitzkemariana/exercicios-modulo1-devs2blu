import java.util.Scanner;

public class Questao05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor do coeficiente a: ");
        double a = sc.nextDouble();

        System.out.println("Digite o valor do coeficiente b: ");
        double b = sc.nextDouble();

        System.out.println("Digite o valor do coeficiente c: ");
        double c = sc.nextDouble();

        System.out.println("Digite o valor do coeficiente d: ");
        double d = sc.nextDouble();

        System.out.println("Digite o valor do coeficiente e: ");
        double e = sc.nextDouble();

        System.out.println("Digite o valor do coeficiente f: ");
        double f = sc.nextDouble();

        double x = (c*e - b*f)/(a*e - b*d);
        double y = (a*f - c*d)/(a*e - b*d);

        if ((a*x + b*y == c) && (d*x + e*y == f)) {
            System.out.println("Valor de x: " + x);
            System.out.println("Valor de y: " + y);
        }

        sc.close();
    }
}
