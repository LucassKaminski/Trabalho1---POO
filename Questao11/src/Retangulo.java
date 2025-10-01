public class Retangulo implements Interfaces{
    private final double base;
    private final double altura;

    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        double areaRetangulo = base * altura;
        System.out.printf("\nA area do Retangulo é: %.2f\n", areaRetangulo);
        return areaRetangulo;
    }
}
