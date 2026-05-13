# Sistema de Biblioteca

Sistema de gerenciamento de biblioteca desenvolvido em três linguagens diferentes, cada uma com sua abordagem e conceitos próprios.

## Sobre o projeto

O projeto modela um sistema de cadastro de livros implementado em Java, Python e SQL. Cada linguagem demonstra os fundamentos da sua área: orientação a objetos em Java, programação procedural em Python e modelagem relacional em SQL.

## Funcionalidades

- Cadastrar livro com título, autor, gênero e ano
- Listar todos os livros do acervo
- Buscar livros por título
- Remover livro por ID

## Estrutura do repositório

```
sistema-biblioteca/
├── Livro.java          — classe modelo (atributos + getters/setters)
├── Biblioteca.java     — lógica de negócio (CRUD com ArrayList)
├── Main.java           — menu interativo e ponto de entrada
├── biblioteca.py       — sistema completo em Python
└── biblioteca.sql      — modelagem e consultas em SQL
```

## Como executar

**Java** — requer JDK 14 ou superior

```bash
javac Livro.java Biblioteca.java Main.java
java Main
```

**Python** — requer Python 3.6 ou superior

```bash
python biblioteca.py
```

**SQL** — requer MySQL. Execute o arquivo `biblioteca.sql` no terminal ou em uma ferramenta como MySQL Workbench ou DBeaver.

## Tecnologias

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Python](https://img.shields.io/badge/Python-3776AB?style=flat&logo=python&logoColor=white)
![SQL](https://img.shields.io/badge/SQL-4479A1?style=flat&logo=mysql&logoColor=white)
