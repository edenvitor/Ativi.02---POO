class Biblioteca {
    private Livro[] livros;
    private int contador;

    public Biblioteca(int capacidade) {
        livros = new Livro[capacidade];
        contador = 0;
    }

    public void adicionarLivro(Livro livro) {
        if (contador < livros.length) {
            livros[contador] = livro;
            contador++;
            System.out.println("Livro '" + livro.getTitulo() + "' adicionado à biblioteca.");
        } else {
            System.out.println("A biblioteca está cheia. Não é possível adicionar o livro '" + livro.getTitulo() + "'.");
        }
    }

    public void emprestarLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equals(titulo)) {
                livros[i].emprestar();
                return; 
            }
        }
        System.out.println("Livro '" + titulo + "' não encontrado na biblioteca.");
    }

    public void devolverLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equals(titulo)) {
                livros[i].devolver();
                return;
            }
        }
        System.out.println("Livro '" + titulo + "' não encontrado na biblioteca.");
    }

    public void mostrarLivros() {
        System.out.println("Livros na biblioteca:");
        for (int i = 0; i < contador; i++) {
            System.out.println(livros[i]);
        }
    }
}
