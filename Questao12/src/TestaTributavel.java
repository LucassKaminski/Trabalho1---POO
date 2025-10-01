public class TestaTributavel {
    public static void main(String[] args) {
        ContaCorrente contaCorrente = new ContaCorrente("Lucas", 5000);
        ContaPoupanca contaPoupanca = new ContaPoupanca("Lucas", 1200, 5);
        SeguroVida seguroVida = new SeguroVida("LucasSeguro", 44250.35);

        separador("TESTE CONTA CORRENTE");
        contaCorrente.depositar(1000);
        contaCorrente.sacar(1000);
        contaCorrente.obterSaldo();
        contaCorrente.aplicaTributo();

        separador("TESTE CONTA POUPANCA");
        contaPoupanca.depositar(1000);
        contaPoupanca.calculaRendimento();
        contaPoupanca.obterSaldo();

        separador("TESTE SEGURO DE VIDA");
        seguroVida.aplicaTributo();
    }

    public static void separador(String titulo) {
        System.out.println("\n=========================");
        System.out.println(titulo);
        System.out.println("=========================\n");
    }
}

