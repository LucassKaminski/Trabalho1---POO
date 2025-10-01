public class Circulo implements Interfaces {
    private final double raio;


    public Circulo(double raio) {
        this.raio = raio;
    }


    @Override
    public double calcularArea() {
        double areaCirculo = Math.PI * Math.pow(raio, 2);
        System.out.printf("\nA area do Circulo é: %.2f\n", areaCirculo);
        return areaCirculo;
    }

}
