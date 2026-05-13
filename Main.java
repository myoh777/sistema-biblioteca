import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner     = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        System.out.println("=".repeat(40));
        System.out.println("  Bem-vindo ao Sistema de Biblioteca!");
        System.out.println("  (5 livros de exemplo ja carregados)");
        System.out.println("=".repeat(40));

        while (true) {
            exibirMenu();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> cadastrar(scanner, biblioteca);
                case "2" -> biblioteca.listarTodos();
                case "3" -> buscar(scanner, biblioteca);
                case "4" -> remover(scanner, biblioteca);
                case "5" -> {
                    System.out.println("\nAte logo! Encerrando o sistema...");
                    scanner.close();
                    return;
                }
                default -> System.out.println("\n[AVISO] Opcao invalida. Digite de 1 a 5.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("   SISTEMA DE BIBLIOTECA - MENU");
        System.out.println("=".repeat(40));
        System.out.println("  1. Cadastrar livro");
        System.out.println("  2. Listar livros");
        System.out.println("  3. Buscar livro");
        System.out.println("  4. Remover livro");
        System.out.println("  5. Sair");
        System.out.println("=".repeat(40));
        System.out.print("Escolha uma opcao: ");
    }

    private static void cadastrar(Scanner scanner, Biblioteca biblioteca) {
        System.out.println("\n--- CADASTRAR NOVO LIVRO ---");

        System.out.print("Titulo: ");
        String titulo = scanner.nextLine().trim();

        System.out.print("Autor: ");
        String autor = scanner.nextLine().trim();

        System.out.print("Genero: ");
        String genero = scanner.nextLine().trim();

        int ano = 0;
        System.out.print("Ano de publicacao: ");
        try {
            ano = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[AVISO] Ano invalido, sera salvo como 0.");
        }

        if (titulo.isEmpty() || autor.isEmpty()) {
            System.out.println("\n[ERRO] Titulo e autor sao obrigatorios!");
            return;
        }

        biblioteca.adicionarLivro(titulo, autor, genero, ano);
    }

    private static void buscar(Scanner scanner, Biblioteca biblioteca) {
        System.out.println("\n--- BUSCAR LIVRO ---");
        System.out.print("Digite parte do titulo: ");
        String termo = scanner.nextLine().trim();

        List<Livro> resultados = biblioteca.buscarPorTitulo(termo);

        if (resultados.isEmpty()) {
            System.out.println("\nNenhum livro encontrado com \"" + termo + "\".");
            return;
        }

        System.out.println("\n" + resultados.size() + " resultado(s) encontrado(s):\n");
        for (Livro livro : resultados) {
            System.out.printf("  [%d] %s — %s (%d)%n",
                livro.getId(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getAnoPublicacao()
            );
        }
    }

    private static void remover(Scanner scanner, Biblioteca biblioteca) {
        System.out.println("\n--- REMOVER LIVRO ---");
        biblioteca.listarTodos();

        System.out.print("\nDigite o ID do livro a remover: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("\n[ERRO] ID invalido. Digite apenas numeros.");
            return;
        }

        Livro livro = biblioteca.buscarPorId(id);
        if (livro == null) {
            System.out.println("\n[ERRO] Nenhum livro com ID " + id + " encontrado.");
            return;
        }

        System.out.print("\nRemover \"" + livro.getTitulo() + "\"? (s/n): ");
        String confirmacao = scanner.nextLine().trim().toLowerCase();

        if (confirmacao.equals("s")) {
            biblioteca.removerPorId(id);
            System.out.println("\n[OK] \"" + livro.getTitulo() + "\" removido com sucesso!");
        } else {
            System.out.println("\nOperacao cancelada.");
        }
    }
}
