public class App {
    public static void main(String[] args) throws Exception {

        Fatura f1 = new Fatura("664616", "Mouse Gamer LOGITECH", 4, 245.6);
        f1.getTotalFatura();

        f1.setNumero("012256");
        f1.setDescricao("Monitor Full HD 24'");
        f1.setQuantidade(5);
        f1.setV_unitario(1259.9);

        System.out.println("\n\n\n\n\n\n\n");

        
        System.out.println(f1.getTotalFatura());
    }

}