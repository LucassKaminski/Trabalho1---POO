public class Fatura {
    private String numero;
    private String descricao;
    private int quantidade;
    private double v_unitario;

    public Fatura(String numero, String descricao, int quantidade, double v_unitario) {
        this.numero = numero;
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.v_unitario = v_unitario;
    }


    public String getNumero() {
        return numero;
    }
    public String getDescricao() {
        return descricao;
    }
    public int getQuantidade() {
        return quantidade;
    }
    public double getV_unitario() {
        return v_unitario;
    }


    public void setNumero(String numero) {
        this.numero = numero;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    public void setV_unitario(double v_unitario) {
        this.v_unitario = v_unitario;
    }


    public double getTotalFatura() {
        int qtdValida = (quantidade > 0) ? quantidade : 0;
        double precoValido = (v_unitario > 0) ? v_unitario : 0.0;
        System.out.println("FATURA N: " + numero);
        System.out.println("DESCRICAO: " + descricao);
        System.out.println("QUANTIDADE: " + qtdValida);
        System.out.printf("\nVALOR UNITÁRIO: %.2f", precoValido);
        System.out.printf("\nTOTAL DA FATURA --> %.2f", qtdValida * precoValido); 
        return qtdValida * precoValido;   
    }
}

