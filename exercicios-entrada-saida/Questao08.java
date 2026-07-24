import java.util.Scanner;

public class Questao08 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Hora: ");
        int hora = sc.nextInt();

        double min = hora*60;
        double seg = min*60;

        System.out.println("Quantidade de minutos: " + min);
        System.out.println("Quantidade de segundos: " + seg);

        sc.close();
    }
}
