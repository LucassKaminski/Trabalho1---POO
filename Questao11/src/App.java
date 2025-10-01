public class App {
    public static void main(String[] args) throws Exception {
        //instanciando objetos para teste
        Quadrado q1 = new Quadrado(12);
        Retangulo r1 = new Retangulo(1.8, 2.5);
        Circulo c1 = new Circulo(6);

        q1.calcularArea();
        r1.calcularArea();
        c1.calcularArea();
    }
}
