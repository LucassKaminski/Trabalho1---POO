public class ContaEspecial extends Conta {
    private double limite;

    public ContaEspecial(String nomeCliente, String numConta, double saldo, double limite) {
        super(nomeCliente, numConta, saldo);
        this.limite = limite;
    }
    public double getLimite() {
        return limite;
    }
    public void getSaldo(double limite) {
        this.limite = limite;
    }
    
    @Override
    public void sacar(double saque) {
        if (saque <= limite + saldo) {
            saldo -= saque;
        }
        else {
            System.out.println("\nNão é possível sacar este valor!\n");
        }
    }
}