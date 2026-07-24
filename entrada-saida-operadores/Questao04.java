import java.util.Scanner;

public class Questao04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a velocidade do carro em km/h: ");
        double velocidade = sc.nextDouble();

        System.out.println("Distância percorrida em 5 horas: " +(velocidade*5) + " Km");
        System.out.println("Distância percorrida em 8 horas: " +(velocidade*8) + " Km");
        System.out.println("Distância percorrida em 12 horas: " +(velocidade*12) + " Km");

        sc.close();
    }
}
