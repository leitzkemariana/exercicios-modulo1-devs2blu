public class Questao03 {
    public static void main(String[] args) {
        int acoes = 1000;
        double valorCompra = 32.87 * acoes;
        double corretagemCompra = (valorCompra)*0.02;
        double valorTotalCompra = valorCompra + corretagemCompra;

        double valorVenda= 33.92 * acoes;
        double corretagemVenda = (valorVenda)*0.02;
        double valorTotalVenda = valorVenda - corretagemVenda;


        System.out.println("Valor da compra das ações: R$" + valorCompra);
        System.out.println("Comissão paga na compra: R$" + corretagemCompra);
        System.out.println("Valor da venda + corretagem: R$" + valorTotalCompra);
        System.out.println();
        System.out.println("Valor da venda: R$" + valorVenda);
        System.out.println("Comissão paga na venda: R$" + corretagemVenda);
        System.out.println("Valor da compra + corretagem: R$" + valorTotalVenda);
        System.out.println();
        System.out.printf("Total ganho: R$%.2f", (valorTotalVenda - valorTotalCompra));

    }
}
