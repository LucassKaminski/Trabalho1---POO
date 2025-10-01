public class SeguroVida implements Tributavel {
    private final String nome;
    private double saldo;

    public SeguroVida(String nome, double saldo) {
        this.nome = nome;
        this.saldo = saldo;
    }

    @Override
    public double calculaTributos() {
        return 42.0; // taxa fixa
    }

    @Override
    public void aplicaTributo() {
        double imposto = calculaTributos();
        saldo -= imposto;
        System.out.println("\nCONTA -> SEGURO DE VIDA");
        System.out.printf("Nome Titular: %s\n", nome);
        System.out.printf("Imposto deduzido: %.2f\n", imposto);
        System.out.printf("Saldo atualizado: %.2f\n", saldo);
    }
}
