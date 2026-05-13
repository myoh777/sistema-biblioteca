import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Livro> acervo;
    private int         proximoId;

    public Biblioteca() {
        this.acervo    = new ArrayList<>();
        this.proximoId = 1;
        carregarExemplos();
    }

    public void adicionarLivro(String titulo, String autor, String genero, int ano) {
        Livro novoLivro = new Livro(proximoId, titulo, autor, genero, ano);
        acervo.add(novoLivro);
        proximoId++;
        System.out.println("\n[OK] \"" + titulo + "\" cadastrado com sucesso! (ID: " + novoLivro.getId() + ")");
    }

    public void listarTodos() {
        if (acervo.isEmpty()) {
            System.out.println("\nNenhum livro cadastrado ainda.");
            return;
        }

        System.out.println("\n--- ACERVO COMPLETO (" + acervo.size() + " livro(s)) ---");

        for (Livro livro : acervo) {
            System.out.println("\n" + livro);
            System.out.println("  " + "-".repeat(30));
        }
    }

    public List<Livro> buscarPorTitulo(String termo) {
        List<Livro> resultados = new ArrayList<>();
        String termoBusca = termo.toLowerCase();

        for (Livro livro : acervo) {
            if (livro.getTitulo().toLowerCase().contains(termoBusca)) {
                resultados.add(livro);
            }
        }

        return resultados;
    }

    public boolean removerPorId(int id) {
        for (Livro livro : acervo) {
            if (livro.getId() == id) {
                acervo.remove(livro);
                return true;
            }
        }
        return false;
    }

    public Livro buscarPorId(int id) {
        for (Livro livro : acervo) {
            if (livro.getId() == id) {
                return livro;
            }
        }
        return null;
    }

    private void carregarExemplos() {
        acervo.add(new Livro(proximoId++, "O Senhor dos Aneis", "J.R.R. Tolkien",   "Fantasia", 1954));
        acervo.add(new Livro(proximoId++, "1984",               "George Orwell",    "Distopia", 1949));
        acervo.add(new Livro(proximoId++, "Dom Casmurro",       "Machado de Assis", "Romance",  1899));
        acervo.add(new Livro(proximoId++, "O Alquimista",       "Paulo Coelho",     "Ficcao",   1988));
        acervo.add(new Livro(proximoId++, "Sapiens",            "Yuval N. Harari",  "Historia", 2011));
    }
}
