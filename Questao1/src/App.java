public class App {
    public static void main(String[] args) throws Exception {
        
        Pessoa p1 = new Pessoa();

        p1.setNome("Lucas Kaminski Paraiba");
        p1.setIdade((byte)21);
        p1.setProfissao("Gerente Administrativo");
        

        p1.mostrarInfo();
    }
}
