/*3. Classe ContaBancaria (Encapsulamento + Métodos Públicos)
• Crie a classe ContaBancaria com atributos privados:
◦ numeroConta (int)
◦ saldo (double)
• Crie um construtor que inicializa o número da conta e saldo inicial.
• Implemente métodos públicos:
◦ depositar(double valor) → soma ao saldo
◦ sacar(double valor) → subtrai do saldo se houver saldo suficiente
◦ getSaldo() → retorna o saldo atual
• No main, crie uma conta e faça depósitos e saques.
 */

public class Main {
    public static void main(String[] args) {
        ContaBancaria minhaConta = new ContaBancaria(12345, 1000.00);

        System.out.println("Saldo inicial: R$" + minhaConta.getSaldo());

        minhaConta.depositar(500.00);

        minhaConta.sacar(200.00);

        minhaConta.sacar(2000.00);

        System.out.println("Saldo atual: R$" + minhaConta.getSaldo());
    }
}

