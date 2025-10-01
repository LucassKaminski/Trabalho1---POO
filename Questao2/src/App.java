import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner e = new Scanner(System.in);
        System.out.println("Digite o raio do Circulo para calcular sua Área");
        float r = e.nextFloat();

        Circulo c1 = new Circulo(r);
        c1.exibeInfo();
        
        e.close();
    }
}
