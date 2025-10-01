public class ContaBancaria {
    private final String nomeTitular;
    private final String numero;
    private float saldo;

    public ContaBancaria(String nomeTitular, String numero, float saldo) {
        this.nomeTitular = nomeTitular;
        this.numero = numero;
        this.saldo = saldo;    
    }

    public void depositar(double valor){
        if(valor > 0){
            saldo += valor;
            System.out.printf("\nDepósito no valor de %.2f Realizado!", valor);
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Saque inválido: saldo insuficiente.");
        }
    }
    

    public void exibirInfo(){
        System.out.println("INFORMAÇOES DA CONTA");
        System.out.println("Titular: " + nomeTitular);
        System.out.println("Numero da Conta: " + numero);
        System.out.println("Saldo atual: R$" + saldo);
    }
}