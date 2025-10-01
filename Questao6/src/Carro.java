
public class Carro {
    private String placa;
    private int marcha;
    private boolean partida;

    public Carro(String placa, int marcha, boolean partida) {
        this.placa = placa;
        this.marcha = marcha;
        this.partida = partida;
    }

    public void ligar(){
        if (partida == false) {
            partida = true;
            System.out.println("O carro foi LIGADO!");
        }
        else {
            System.out.println("O carro já está LIGADO");
        }
    }
    public void trocarMarcha(int marcha){
        if (partida) {
            if (marcha >= 1 && marcha <= 6){
                System.out.println("O carro foi para a marcha: " + marcha);
            }
            else {
                System.out.println("Essa marcha não existe");
            }
        }
        else {
            System.out.println("O carro deve estar LIGADO para trocar marcha");
        }            
    }
    public void acelerar(){
        if (partida == true){
            System.out.println("O carro está ACELERANDO");
        }
    }
    public void frear(){
        if (partida == true){
            System.out.println("O carro FREOU");
        }
    }
    public void desligar(){
        if (partida == true){
            partida = false;
            System.out.println("O carro foi DESLIGADO!");
        }
        else {
            System.out.println("O carro ja está DESLIGADO!");
        }
    }
}
