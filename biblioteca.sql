CREATE TABLE livros (
    id               INT PRIMARY KEY AUTO_INCREMENT,
    titulo           VARCHAR(200) NOT NULL,
    autor            VARCHAR(150) NOT NULL,
    genero           VARCHAR(80),
    ano_publicacao   INT
);

CREATE TABLE membros (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    nome            VARCHAR(150) NOT NULL,
    email           VARCHAR(150) UNIQUE NOT NULL,
    data_cadastro   DATE NOT NULL
);

CREATE TABLE emprestimos (
    id               INT PRIMARY KEY AUTO_INCREMENT,
    livro_id         INT NOT NULL,
    membro_id        INT NOT NULL,
    data_emprestimo  DATE NOT NULL,
    data_devolucao   DATE,
    FOREIGN KEY (livro_id)  REFERENCES livros(id),
    FOREIGN KEY (membro_id) REFERENCES membros(id)
);


INSERT INTO livros (titulo, autor, genero, ano_publicacao) VALUES
    ('O Senhor dos Anéis',     'J.R.R. Tolkien',         'Fantasia',        1954),
    ('1984',                   'George Orwell',           'Distopia',        1949),
    ('Dom Casmurro',           'Machado de Assis',        'Romance',         1899),
    ('O Hobbit',               'J.R.R. Tolkien',          'Fantasia',        1937),
    ('Sapiens',                'Yuval Noah Harari',       'História',        2011),
    ('O Alquimista',           'Paulo Coelho',            'Ficção',          1988),
    ('Cem Anos de Solidão',    'Gabriel García Márquez',  'Realismo Mágico', 1967);

INSERT INTO membros (nome, email, data_cadastro) VALUES
    ('Ana Silva',    'ana.silva@email.com',   '2024-01-15'),
    ('Bruno Costa',  'bruno.costa@email.com', '2024-02-20'),
    ('Carla Mendes', 'carla.m@email.com',     '2024-03-05'),
    ('Daniel Rocha', 'daniel.r@email.com',    '2024-04-10');

INSERT INTO emprestimos (livro_id, membro_id, data_emprestimo, data_devolucao) VALUES
    (1, 1, '2024-11-01', '2024-11-15'),
    (2, 2, '2024-11-05', '2024-11-20'),
    (3, 1, '2024-11-20', NULL),
    (5, 3, '2024-11-22', NULL),
    (4, 4, '2024-11-25', '2024-12-01'),
    (6, 2, '2024-12-01', NULL);


-- Todos os livros
SELECT * FROM livros;

-- Livros de um autor específico
SELECT titulo, ano_publicacao
FROM livros
WHERE autor = 'J.R.R. Tolkien';

-- Livros emprestados agora
SELECT
    l.titulo          AS "Livro",
    m.nome            AS "Membro",
    e.data_emprestimo AS "Data do Empréstimo"
FROM emprestimos e
JOIN livros  l ON e.livro_id  = l.id
JOIN membros m ON e.membro_id = m.id
WHERE e.data_devolucao IS NULL;

-- Histórico de um membro
SELECT
    l.titulo          AS "Livro",
    e.data_emprestimo AS "Pegou em",
    e.data_devolucao  AS "Devolveu em"
FROM emprestimos e
JOIN livros  l ON e.livro_id  = l.id
JOIN membros m ON e.membro_id = m.id
WHERE m.nome = 'Ana Silva';

-- Livros nunca emprestados
SELECT l.titulo AS "Livros nunca emprestados"
FROM livros l
LEFT JOIN emprestimos e ON l.id = e.livro_id
WHERE e.id IS NULL;

-- Total de empréstimos por membro
SELECT
    m.nome       AS "Membro",
    COUNT(e.id)  AS "Total de Empréstimos"
FROM membros m
LEFT JOIN emprestimos e ON m.id = e.membro_id
GROUP BY m.id, m.nome
ORDER BY COUNT(e.id) DESC;


-- Registrar devolução
UPDATE emprestimos
SET data_devolucao = '2024-12-10'
WHERE id = 6;
