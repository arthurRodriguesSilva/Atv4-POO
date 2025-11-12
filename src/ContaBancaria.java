public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    public ContaBancaria(String titular,int numeroConta, double saldo){
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public void getTitular(){
        this.titular = titular;
    }

    public String setTitular(String titular){
        return titular;
    }

    public void getNumeroConta(){
        this.numeroConta = numeroConta;
    }

    public int setNumeroConta(int numeroConta){
        return numeroConta;
    }

    public void depositar(double valorDeposito){
        if(valorDeposito > 0.0) {
            this.saldo += valorDeposito;
        }else{
            System.out.println("Não é possivel depositar valores menores ou iguais a 0.");
        }
    }

    public void sacar(double valorSaque){
        if(valorSaque > saldo){
            System.out.println("Saldo insuficiente.");
        }else if(valorSaque < 0.0){
            System.out.println("Não é possivel sacar valores menores ou iguais a 0.");
        }else{
            this.saldo -= valorSaque;
        }

    }
    public void exibirInformacoes(){
        System.out.println("=== DADOS DA CONTA ===");
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.printf("Saldo: R$ %.2f%n" , this.saldo);
        System.out.println("---------------------");
    }
}
