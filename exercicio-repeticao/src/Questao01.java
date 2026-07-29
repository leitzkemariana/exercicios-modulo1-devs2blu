public class Questao01 {
    public static void main(String[] args) {
        double alturaChico = 1.50;
        double alturaJuca = 1.10;
        int anos = 0;

        while(alturaChico > alturaJuca) {
            anos ++;
            alturaChico += 0.02;
            alturaJuca += 0.03;
        }

        System.out.println("Serão necessários " + anos + " anos para Juca ser maior que Chico");
    }
}