public class Pj extends Contribuinte {

    public Pj(String nome, double renda) {
        super(nome,renda);
    }

    public double CalcularImpPj() {
        double imposto = renda * 0.10;
        return imposto;
    }

    public void exibirInfo() {
        System.out.printf("\nNome: %s\n", nome);
        System.out.printf("\nRenda/Receita Bruta: %.2f\n", renda);
        System.out.printf("Imposto (PJ): %.2f\n", CalcularImpPj());
    }
}
