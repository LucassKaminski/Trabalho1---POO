public class App {
    public static void main(String[] args) throws Exception {

        //inicializando com o construtor
        Empregado e1 = new Empregado("Lucas", "Paraiba", 4125.56);

        e1.ExibeInfo();

        System.out.println("\n\n\n\n\n");
        //setando outros valores para teste
        e1.setNome("Eduardo");
        e1.setSobrenome("Baptista");
        e1.setSalario(5600.25);
        e1.salAnual();

        e1.ExibeInfo();
    }
}


