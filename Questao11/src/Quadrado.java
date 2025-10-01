public class Quadrado implements Interfaces{
    private final double lado;
    

    public Quadrado(double lado) {
        this.lado = lado;
    }


    @Override
    public double calcularArea() {
        double areaQuadrado = lado * lado;
        System.out.printf("\nA area do Quadrado é: %.2f\n", areaQuadrado);
        return areaQuadrado;
    }
}
