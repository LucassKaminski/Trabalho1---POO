public class App {
    public static void main(String[] args) throws Exception {

        // teste para conta poupança 
        ContaPoupanca c1Teste = new ContaPoupanca("Lucas Paraiba", "68254-6", 112.25, 5);
        c1Teste.calcularNovoSaldo(0.05);
        c1Teste.sacar(100);
        c1Teste.depositar(850.30);
        c1Teste.exibirInformacoes();

        ContaEspecial c2Teste = new ContaEspecial("Marcelo Pinheiro", "58548-9", 4500, 500);

        c2Teste.sacar(5100);
        c2Teste.depositar(800);
        c2Teste.sacar(5100);
        c2Teste.exibirInformacoes();
    }
}