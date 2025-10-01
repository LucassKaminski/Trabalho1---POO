import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner e = new Scanner(System.in);

        System.out.println("Digite o primeiro lado");
        int lado1 = e.nextInt();
        System.out.println("Digite o segundo lado");
        int lado2 = e.nextInt();
        System.out.println("Digite o terceiro lado");
        int lado3 = e.nextInt();
        e.close();

        Triangulo t1 = new Triangulo(lado1, lado2, lado3);
        System.out.println("Calculando Área. . . ");
        t1.exibeInfo();
    }
}
