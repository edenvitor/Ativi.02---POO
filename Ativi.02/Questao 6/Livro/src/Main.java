/*4. Crie a classe Livro com: • Atributos privados: titulo (String), autor (String), disponivel (boolean). • O atributo disponivel deve iniciar como true. • Construtor que receba titulo e autor. • Métodos públicos: ◦ getTitulo() ◦ isDisponivel() ◦emprestar() → deve alterar o estado para não disponível, caso esteja disponível. ◦devolver() → deve alterar o estado para disponível novamente. Crie a classe Biblioteca com: • Um vetor de Livro com tamanho definido no construtor. • Um contador para controlar quantos livros foram adicionados. • Métodos públicos: ◦adicionarLivro(Livro livro) → adiciona no vetor, se houver espaço. ◦emprestarLivro(String titulo) → procura no vetor e empresta o livro correspondente. ◦devolverLivro(String titulo) → procura no vetor e devolve o livro correspondente. ◦mostrarLivros() → exibe todos os livros e informa se estão disponíveis ou emprestados. No método main: • Crie uma biblioteca com capacidade para 5 livros. • Adicione pelo menos 3 livros. • Mostre os livros cadastrados. • Realize um empréstimo de um dos livros. • Realize a devolução do mesmo livro. • Mostre novamente o estado de todos os livros. */

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca(5);

        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien");
        Livro livro2 = new Livro("Dom Casmurro", "Machado de Assis");
        Livro livro3 = new Livro("1984", "George Orwell");

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);

        biblioteca.mostrarLivros();

        biblioteca.emprestarLivro("Dom Casmurro");

        biblioteca.mostrarLivros();

        biblioteca.devolverLivro("Dom Casmurro");

        biblioteca.mostrarLivros();
    }
}
