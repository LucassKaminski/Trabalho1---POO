public class Pf extends Contribuinte {

    public Pf(String nome, double renda) {
        super(nome, renda);
    }
    
    public double calcularImpPF() {
        double imposto = 0;
        if (renda <= 1400) {
            imposto = 0;
        }
        else if (1400 < renda && renda <= 2100) {
            imposto = renda * 0.1;
        }
        else if (2100 < renda && renda <= 2800) {
            imposto = renda * 0.15;
        }
        else if (2800 < renda && renda <= 3600) {
            imposto = renda * 0.25;
        }
        else if (3600 < renda) {
            imposto = renda * 0.3;
        }
        return imposto;
    }
    public void exibirInfo() {
        System.out.printf("\nNome: %s",  nome);
        System.out.printf("\nRenda/Receita Bruta: %.2f\n", renda);
        System.out.printf("Imposto (PF): %.2f\n", calcularImpPF());
    }
}