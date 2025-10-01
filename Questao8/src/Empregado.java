public class Empregado {
    private String nome;
    private String sobrenome;
    private double salario;

    public Empregado(String nome, String sobrenome, double salario){
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.salario = salario;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }
    public String getSobrenome() {
        return sobrenome;
    }
    public double getSalario() {
        return salario;
    }    

    public double salAnual(){
        double anual = 12 * salario;
        return anual;
    }
    public double salAnual10(){
        salario = salario * 1.1;
        double anual = 12 * salario;
        return anual;
    }

    public void ExibeInfo() {
        System.out.printf("\nNome e Sobrenome: %s %s\n", nome, sobrenome);
        System.out.printf("\nSalário anual: R$%.2f\n", salAnual());
        System.out.printf("\nSalário anual com aumento: R$%.2f\n", salAnual10());
    }
}