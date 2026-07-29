import java.util.ArrayList;
import java.util.Scanner;

public class Questao05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numMultas = new ArrayList<>();
        ArrayList<Double> somaMultas = new ArrayList<>();
        ArrayList<Integer> numCarteiras = new ArrayList<>();

        while(true){
            System.out.print("Digite o número da carteira do motorista: ");
            numCarteiras.add(sc.nextInt());

            System.out.print("Digite o número de multas:");
            int multas = sc.nextInt();
            numMultas.add(multas);

            double totalMultas = 0;

            for(int i = 1; i <= multas; i++){
                System.out.print("Digite o valor da " + i + "° multa: ");
                totalMultas +=  sc.nextDouble();
            }

            somaMultas.add(totalMultas);

            System.out.println("Deseja continuar? (S/N)");
            String continuar = sc.next();

            if(continuar.equalsIgnoreCase("N")){
                break;
            }
        }

        double totalMultas = 0.0;
        int maisMultas = 0;
        int indexMaisMultas = 0;

        for (int i = 0; i < numCarteiras.size(); i++) {
            System.out.println();
            System.out.println("Número da carteira do motorista: " + numCarteiras.get(i));
            System.out.println("Total em multas: R$ " + somaMultas.get(i));
            totalMultas += somaMultas.get(i);

            if (numMultas.get(i) > maisMultas) {
                maisMultas = numMultas.get(i);
                indexMaisMultas = i;
            }
        }

        System.out.println();
        System.out.println("Carteira com mais multas: " + numCarteiras.get(indexMaisMultas));
        System.out.println("Número de multas: " + maisMultas);

        System.out.println();
        System.out.println("Total em multas: " + totalMultas);
    }
}
