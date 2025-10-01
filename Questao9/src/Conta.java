public class Conta {
    protected String nomeCliente;
    protected String numConta;
    protected double saldo;
    
    public Conta(String nomeCliente, String numConta, double saldo) {
        this.nomeCliente = nomeCliente;
        this.numConta = numConta;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void sacar(double saque) {
        if (saldo >= saque){
            saldo -= saque;
            System.out.printf("\n valor %.2f sacado, novo saldo: %.2f", saque, saldo);
        }
        else {
            System.out.println("Saldo Insuficiente");
        }
    }   
    public void depositar(double deposito) {
        if (deposito > 0) {
            saldo += deposito;
            System.out.printf("\nValor %.2f depositado, novo saldo: %.2f", deposito, saldo);
        }
        else {
            System.out.println("Valor Inválido!");
        }
    }
    public void exibirInformacoes() {
        System.out.printf("\nCliente: %s\n", nomeCliente);
        System.out.printf("\nNumero da Conta: %s\n", numConta);
        System.out.printf("\nSaldo disponível: %.2f", saldo);
    }
}


/* 9. Elabore uma classe ContaBancaria com os seguintes atributos:
• nomeCliente
• numConta
• saldo
e os seguintes métodos
• sacar(o saldo não pode ficar negativo)
• depositar
Crie também duas subclasse chamadas ContaPoupanca e ContaEspecial, co as seguintes
características:
ContaPoupança
• atributo diaRendimento
• método calcularNovoSaldo, recebe taxa de rendimento da poupaça e atuliza o saldo.
ContaEspecial
• atributo limite
• sobreescreva o método sacar com a nova lógica necessária.
Crie uma classe Teste que contenha a seguinte lógica:
• Criar contas
• Sacar um valor das contas
• Depositar
• Mostrar um novo salvo a partir de um rendimento
• Mostrar só dados Conta do Cliente
Página 1 de 3Programação Orientada a ObjetosLEIA COM ATENÇÃO AS INSTRUÇÕES1. Este trabalho 1 contém 12(doze) problemas que deverá ser implementado em java.2. Trabalho 1 tem o valor de 10(dez) pontos;3. O trabalho 1 deverá ser entregue na plataforma Classroom;4. O trabalho 1 deverá ser entregue até o dia 01/10/2025 as 23:59;5. O trabalho 1 é individual.1. Crie uma classe chamada “Pessoa” que possua atributos para armazenar nome, idade e profissão.Implemente métodos para calcular a idade em anos bissextos e exibir informações da pessoa.2. Crie uma classe chamada “Círculo” que possua um atributo para armazenar o raio e métodos paracalcular a área e o perímetro do círculo.3. Implemente uma classe chamada “ContaBancária” que possua atributos para armazenar o númeroda conta, nome do titular e saldo. Adicione métodos para realizar depósitos e saques.4. Crie uma classe chamada “Triângulo” com atributos para armazenar os três lados do triângulo.Implemente métodos para verificar se é um triângulo válido e calcular sua área.5. Crie uma classe calculadora que recebe tantos números quanto o usuário desejar. Em cima dalista desses números o usuário poderá realizar as quatro operações básicas: soma, subtração,multiplicação e divisão.6. Desenvolva um programa utilizando o paradigma OO do seguinte modelo em UML, o qualsimula uma Pessoa dirigindo um carro.7. Crie uma classe em Java chamada fatura para uma loja de suprimentos de informática. A classedeve conter quatro variáveis – o número (String), a descrição (String), a quantidade comprada deum item (int) e o preço por item (double). A classe deve ter um construtor e um método get e setpara cada variável de instância. Além disso, forneça um método chamado getTotalFatura quecalcula o valor da fatura e depois retorna o valor como um double. Se o valor não for positivo, eledeve ser configurado como 0. Se o preço por item não for positivo, ele deve ser configurado comoTrabalho 1 – T1FACULDADE DE TECNOLOGIA DE SINOPFaculdade FASTECHPágina 1 de 3
 */