public class ContaPoupanca extends Conta {
    private int diaRendimento;

    public ContaPoupanca(String nomeCliente, String numConta, double saldo, int diaRendimento) {
        super(nomeCliente, numConta, saldo);
        this.diaRendimento = diaRendimento;
    }

    public int getDiaRendimento() {
        return diaRendimento;
    }
    public void setDiaRendimento(int diaRendimento) {
        this.diaRendimento = diaRendimento;
    }

    public void calcularNovoSaldo(double taxa) {
        double rendimento = saldo * taxa * diaRendimento;
        saldo += rendimento;
        System.out.printf("\nNovo saldo: %.2f", saldo);
    }
}
