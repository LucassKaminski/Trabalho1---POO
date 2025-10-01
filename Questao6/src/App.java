public class App {
    public static void main(String[] args) throws Exception {
        Carro c1 = new Carro("BRA2145", 1, false);
        Pessoa p1 = new Pessoa("Lucas Paraiba", c1);

        p1.ligarCarro();
        p1.aceleraCarro();
        p1.trocarMarcha(2);
        p1.freaCarro();
        p1.desligaCarro();
    }
}
