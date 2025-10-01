
public class App {
    public static void main(String[] args) throws Exception {

        ContaBancaria contaLucas = new ContaBancaria("Lucas", "313131", 0);

        contaLucas.depositar(5000);
        contaLucas.sacar(4250.75);

        contaLucas.exibirInfo();
    }
}
