/*2. Classe Carro (Atributos Privados e Getters)
• Crie a classe Carro com atributos privados:
◦ marca (String)
◦ ano (int)
• Crie métodos get para acessar cada atributo.
• No main, crie um carro e exiba suas informações.  */

public class Main {
    public static void main(String[] args) {

        Carro meuCarro = new Carro("Toyota", 2020);


        System.out.println("Marca: " + meuCarro.getMarca());
        System.out.println("Ano: " + meuCarro.getAno());
    }
}
