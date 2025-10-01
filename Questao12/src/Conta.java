public class Conta {
    protected String nome;
    protected double saldo;

    public Conta(String nome, double saldo) {
        this.nome = nome;
        this.saldo = saldo;
    }

    public double sacar(double saque) {
        if (saque <= saldo) {
            saldo -= saque;
        } else {
            System.out.println("Saldo insuficiente!");
        }
        return saldo;
    }

    public double depositar(double deposito) {
        if (deposito > 0) {
            saldo += deposito;
        } else {
            System.out.println("Valor Inválido!");
        }
        return saldo;
    }

    public double obterSaldo() {
        System.out.printf("\nNome: %s", nome);
        System.out.printf("\nSaldo disponível: %.2f\n", saldo);
        return saldo;
    }
}
