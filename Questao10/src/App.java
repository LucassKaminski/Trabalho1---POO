public class App {
    public static void main(String[] args) throws Exception {

        // 3 empresas para teste
        Pj empresa1 = new Pj("Tropical Vidros", 180000);
        Pj empresa2 = new Pj("GW Informatica", 60000);
        Pj empresa3 = new Pj("Antonio Materiais para Construcao", 80000);

        empresa1.exibirInfo();
        empresa2.exibirInfo();
        empresa3.exibirInfo();

        System.out.println("\n\n\n\n\n");
        // 3 Contas Pessoa Física para Teste:
        Pf pessoa1 = new Pf("Marcelo Pinheiro", 6000);
        Pf pessoa2 = new Pf("Arnold Schwarznegger", 1320.67);
        Pf pessoa3 = new Pf("Lucas Paraiba", 2730.13);

        pessoa1.exibirInfo();
        pessoa2.exibirInfo();
        pessoa3.exibirInfo();
    }
}
