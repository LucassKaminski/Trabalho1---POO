public class ContaPoupanca extends Conta {
    private final int diaRendimento;

    public ContaPoupanca(String nome, double saldo, int diaRendimento) {
        super(nome, saldo);
        this.diaRendimento = diaRendimento;
    }

    // taxa rendimento de 5% ao mês * dia
    public double calculaRendimento() {
        double rend = diaRendimento * 0.05 * saldo;
        saldo += rend;
        System.out.printf("\nSua conta rendeu %.2f", rend);
        return rend;
    }
}
