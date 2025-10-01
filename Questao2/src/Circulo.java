public class Circulo {
    private final float raio;


    public Circulo(float raio){
        this.raio = raio;
    }

    public double calculaArea(){
        return Math.pow(raio, 2) * Math.PI; 
    }

    public double calculaPerimetro() {
        return Math.PI * 2 * raio;
    }

    public void exibeInfo() {
        System.out.printf("\nO circulo possui %.2f raio e %.3f area", raio, calculaArea());
        System.out.printf("\nO circulo possui %.2f raio e %.3f de perimetro", raio, calculaPerimetro());
    }
}