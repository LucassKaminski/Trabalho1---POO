public class ContaCorrente extends Conta implements Tributavel {

    public ContaCorrente(String nome, double saldo) {
        super(nome, saldo);
    }

    @Override
    public double calculaTributos() {
        return saldo * 0.01; // 1% do saldo
    }

    @Override
    public void aplicaTributo() {
        double imposto = calculaTributos();
        saldo -= imposto;
        System.out.printf("\nImposto deduzido (Conta Corrente): %.2f", imposto);
        System.out.printf("\nSaldo atualizado: %.2f\n", saldo);
    }
}
