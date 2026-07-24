public class Questao02 {
    public static void main(String[] args) {
        double media1 = (7+8+9)/3.0;
        double media2 = (4+5+6)/3.0;
        double media3 = (media1 + media2)/2;
        double soma = media1 + media2;

        System.out.println("Média de 7, 8 e 9: " + media1);
        System.out.println("Média de 4, 5 e 6: " + media2);
        System.out.println("Média das médias: " + media3);
        System.out.println("Soma das médias: " + soma);

    }
}