import java.util.Scanner;

public class Questao10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um ano: ");
        int ano = sc.nextInt();
        boolean bissexto = false;

        if (ano%400 == 0){
            bissexto = true;
        } else if ((ano%4 == 0) && (ano%100 != 0)) {
            bissexto = true;
        } else {
            bissexto = false;
        }

        System.out.println(bissexto?"É bissexto":"Não é bissexto");

        sc.close();
    }
}
