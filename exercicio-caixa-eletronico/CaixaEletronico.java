public class CaixaEletronico {
    private int notas100;
    private int notas50;
    private int notas20;
    private int notas10;

    public CaixaEletronico() {}

    public CaixaEletronico(int notas100, int notas50, int notas20, int getNotas10) {
        this.notas100 = notas100;
        this.notas50 = notas50;
        this.notas20 = notas20;
        this.notas10 = getNotas10;
    }

    public int verificarSaldo(){
        int total100 = this.notas100*100;
        int total50 = this.notas50*50;
        int total20 = this.notas20*20;
        int total10 = this.notas10*10;

        int total = total100+total50+total20+total10;

        return total;
    }

    public String verificarEstoque(){
        return String.format("Notas de 100: " + this.notas100 +
                "\nNotas de 50: " + this.notas50 +
                "\nNotas de 20: " + this.notas20 +
                "\nNotas de 10: " + this.notas10);
    }

    public void realizarSaque(int valor){
        while (valor != 0){
            if (valor > verificarSaldo()){
                System.out.println("Saldo insuficiente");
                System.out.println();
                break;
            } else if(valor>=100 && notas100 >= 1){
                valor -= 100;
                --this.notas100;
            } else if (valor>=50 && notas50 >= 1) {
                valor -= 50;
                --this.notas50;
            } else if (valor >= 20 && notas20 >= 1) {
                valor -= 20;
                --this.notas20;
            } else if  (valor >= 10 && notas10 >= 1) {
                valor -= 10;
                --this.notas10;
            } else {
                System.out.println("Saldo insuficiente");
            }
        }
    }
}
