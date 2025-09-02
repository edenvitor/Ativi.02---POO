/*4. Classe Produto (Setters com Validação)
• Crie a classe Produto com atributos privados:
◦ nome (String)
◦ preco (double)
• Crie getters e setters, mas o setPreco() deve validar:
◦ não permitir preços negativos.
• No main, teste criando produtos e tentando atribuir valores
inválidos.
 */

public class Main {
    public static void main(String[] args) {

        Produto meuProduto = new Produto("Camiseta", 29.90);

        System.out.println("Preço inicial: R$" + meuProduto.getPreco());

        meuProduto.setPreco(-10.0);

        meuProduto.setPreco(39.90);

        System.out.println("Preço atual: R$" + meuProduto.getPreco());
    }
}
