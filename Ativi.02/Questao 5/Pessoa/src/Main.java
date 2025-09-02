/*4. Crie a classe Pessoa com:
• Atributos privados: nome (String),
idade (int)
• Um construtor que receba nome e idade
• Métodos getNome() e getIdade()
Crie a classe Endereco com:
• Atributos privados: rua (String),
numero (int)
• Um construtor que receba rua e número
• Métodos getRua() e getNumero()
Associe as classes:
• Adicione na classe Pessoa um atributo do
tipo Endereco chamado endereco
• Altere o construtor de Pessoa para também
receber um Endereco
• Crie um método mostrarDados() que
exiba o nome, idade e o endereço da pessoa
No main:
• Crie dois objetos Endereco
• Crie duas pessoas, cada uma com seu
endereço
• Mostre os dados de cada pessoa */

public class Main {
    public static void main(String[] args) {

        Endereco endereco1 = new Endereco("Rua A", 123);
        Endereco endereco2 = new Endereco("Rua B", 456);

        Pessoa pessoa1 = new Pessoa("João", 30, endereco1);
        Pessoa pessoa2 = new Pessoa("Maria", 25, endereco2);

        System.out.println("Dados da Pessoa 1:");
        pessoa1.mostrarDados();

        System.out.println("\nDados da Pessoa 2:");
        pessoa2.mostrarDados();
    }
}

