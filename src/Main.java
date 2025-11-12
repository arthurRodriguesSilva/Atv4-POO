//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ContaBancaria Conta1 = new ContaBancaria("Arthur", 123456, 95000);
        ContaBancaria Conta2 = new ContaBancaria("Thauany", 654321, 83000);

        Conta1.depositar(12600);
        Conta1.sacar(52340);

        Conta2.depositar(23800);
        Conta2.sacar(37450);

        Conta1.exibirInformacoes();
        Conta2.exibirInformacoes();

    }


}