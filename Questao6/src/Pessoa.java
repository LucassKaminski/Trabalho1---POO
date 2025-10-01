public class Pessoa{
    private final String nome;
    private final Carro meuCarro;

    public Pessoa(String nome, Carro meuCarro) {
        this.nome = nome;
        this.meuCarro = meuCarro;
    }

    public void ligarCarro(){
            meuCarro.ligar();
    }
    public void trocarMarcha(int marcha){
        meuCarro.trocarMarcha(marcha);
    }
    public void aceleraCarro(){
        meuCarro.acelerar();
    }
    public void freaCarro(){
        meuCarro.frear();
    }
    public void desligaCarro(){
        meuCarro.desligar();
    }
}