import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner e = new Scanner(System.in);

        System.out.println("Digite um número");
        float n1 = e.nextFloat();
        System.out.println("Digite outro número");
        float n2 = e.nextFloat();


        System.out.println("LISTA DE OPERAÇÕES");
        System.out.println("1 - ADICAO");
        System.out.println("2 - SUBTRACAO");
        System.out.println("3 - MULTIPLICACAO");
        System.out.println("4 - DIVISAO");
        System.out.println("Digite a operacao desejada");
        byte operacao = e.nextByte();

        e.close();

        Calculadora c1 = new Calculadora();
        c1.setNum1(n1);
        c1.setNum2(n2);

        switch (operacao) {
            case 1 -> c1.adicao(n1, n2);
            case 2 -> c1.subtracao(n1, n2);
            case 3 -> c1.multiplica(n1, n2);
            case 4 -> c1.divisao(n1, n2);
            default -> System.out.println("OPCAO INVÁLIDA");
        }
    }
}