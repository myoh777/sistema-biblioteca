livros = []
proximo_id = 1


def cadastrar_livro():
    global proximo_id

    print("\n--- CADASTRAR NOVO LIVRO ---")
    titulo = input("Título: ").strip()
    autor  = input("Autor: ").strip()
    genero = input("Gênero: ").strip()
    ano    = input("Ano de publicação: ").strip()

    if not titulo or not autor:
        print("\n[ERRO] Título e autor são obrigatórios!")
        return

    novo_livro = {
        "id":     proximo_id,
        "titulo": titulo,
        "autor":  autor,
        "genero": genero if genero else "Não informado",
        "ano":    int(ano) if ano.isdigit() else None
    }

    livros.append(novo_livro)
    proximo_id += 1
    print(f"\n[OK] '{titulo}' cadastrado com sucesso! (ID: {novo_livro['id']})")


def listar_livros():
    print("\n--- LISTA DE LIVROS ---")

    if not livros:
        print("Nenhum livro cadastrado ainda.")
        return

    for livro in livros:
        print(f"\n  ID:     {livro['id']}")
        print(f"  Título: {livro['titulo']}")
        print(f"  Autor:  {livro['autor']}")
        print(f"  Gênero: {livro['genero']}")
        print(f"  Ano:    {livro['ano'] or 'Não informado'}")
        print("  " + "-" * 30)

    print(f"\nTotal: {len(livros)} livro(s) cadastrado(s).")


def buscar_livro():
    print("\n--- BUSCAR LIVRO ---")
    termo = input("Digite parte do título: ").strip().lower()

    resultados = [
        livro for livro in livros
        if termo in livro["titulo"].lower()
    ]

    if not resultados:
        print(f"\nNenhum livro encontrado com '{termo}'.")
        return

    print(f"\n{len(resultados)} resultado(s) encontrado(s):\n")
    for livro in resultados:
        print(f"  [{livro['id']}] {livro['titulo']} — {livro['autor']} ({livro['ano'] or '?'})")


def remover_livro():
    print("\n--- REMOVER LIVRO ---")

    if not livros:
        print("Nenhum livro para remover.")
        return

    listar_livros()

    try:
        id_alvo = int(input("\nDigite o ID do livro a remover: "))
    except ValueError:
        print("\n[ERRO] ID inválido. Digite apenas números.")
        return

    livro_encontrado = next(
        (livro for livro in livros if livro["id"] == id_alvo),
        None
    )

    if livro_encontrado is None:
        print(f"\n[ERRO] Nenhum livro com ID {id_alvo} encontrado.")
        return

    confirmacao = input(f"\nRemover '{livro_encontrado['titulo']}'? (s/n): ").lower()

    if confirmacao == "s":
        livros.remove(livro_encontrado)
        print(f"\n[OK] '{livro_encontrado['titulo']}' removido com sucesso!")
    else:
        print("\nOperação cancelada.")


def exibir_menu():
    print("\n" + "=" * 40)
    print("   SISTEMA DE BIBLIOTECA - MENU")
    print("=" * 40)
    print("  1. Cadastrar livro")
    print("  2. Listar livros")
    print("  3. Buscar livro")
    print("  4. Remover livro")
    print("  5. Sair")
    print("=" * 40)


def carregar_dados_de_exemplo():
    global proximo_id
    exemplos = [
        {"titulo": "O Senhor dos Anéis", "autor": "J.R.R. Tolkien",   "genero": "Fantasia", "ano": 1954},
        {"titulo": "1984",               "autor": "George Orwell",     "genero": "Distopia", "ano": 1949},
        {"titulo": "Dom Casmurro",       "autor": "Machado de Assis",  "genero": "Romance",  "ano": 1899},
        {"titulo": "O Alquimista",       "autor": "Paulo Coelho",      "genero": "Ficção",   "ano": 1988},
    ]
    for dados in exemplos:
        dados["id"] = proximo_id
        livros.append(dados)
        proximo_id += 1


if __name__ == "__main__":
    print("Bem-vindo ao Sistema de Biblioteca!")
    carregar_dados_de_exemplo()

    acoes = {
        "1": cadastrar_livro,
        "2": listar_livros,
        "3": buscar_livro,
        "4": remover_livro,
    }

    while True:
        exibir_menu()
        escolha = input("Escolha uma opção: ").strip()

        if escolha == "5":
            print("\nAté logo! Encerrando o sistema...")
            break
        elif escolha in acoes:
            acoes[escolha]()
        else:
            print("\n[AVISO] Opção inválida. Digite um número de 1 a 5.")
