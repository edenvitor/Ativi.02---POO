/*1. Classe Pessoa (Construtor e Atributos Públicos)
• Crie uma classe Pessoa com os atributos:
◦ nome (String)
◦ idade (int)
• Crie um construtor que receba os valores dos atributos.
• No main, crie dois objetos Pessoa e imprima os valores.  */

public class Main {
    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa("João", 30);
        Pessoa pessoa2 = new Pessoa("Maria", 25);

        System.out.println("Pessoa 1: Nome = " + pessoa1.nome + ", Idade = " + pessoa1.idade);
        System.out.println("Pessoa 2: Nome = " + pessoa2.nome + ", Idade = " + pessoa2.idade);
    }
}
