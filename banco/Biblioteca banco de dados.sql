-- Criar o banco de dados se não existir
CREATE DATABASE IF NOT EXISTS biblioteca;
USE biblioteca;

-- Tabela Usuario
CREATE TABLE Usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    matricula VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL
);

-- Tabela Livro
CREATE TABLE Livro (
    id_livro INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    ano_publicacao INT,
    categoria VARCHAR(100)
);

-- Tabela Emprestimo
-- Colunas corrigidas para corresponder ao código Java
CREATE TABLE Emprestimo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    id_livro INT NOT NULL,
    data_retirada DATE NOT NULL,
    data_devolucao_prevista DATE NOT NULL,
    data_devolucao_real DATE,
    multa DECIMAL(10,2) DEFAULT 0,
    FOREIGN KEY (id_usuario) REFERENCES Usuario(id_usuario),
    FOREIGN KEY (id_livro) REFERENCES Livro(id_livro)
);

-- Inserir dados de exemplo na tabela Usuario
INSERT INTO Usuario (nome, matricula, email) VALUES
('João Silva', '2023001', 'joao.silva@unifor.br'),
('Maria Souza', '2023002', 'maria.souza@unifor.br');

-- Inserir dados de exemplo na tabela Livro
INSERT INTO Livro (titulo, autor, ano_publicacao, categoria) VALUES
('Estruturas de Dados', 'N. Wirth', 2015, 'Computação'),
('Banco de Dados', 'Elmasri & Navathe', 2017, 'Tecnologia');

-- Inserir dados de exemplo na tabela Emprestimo
-- Empréstimo com devolução já realizada
INSERT INTO Emprestimo (id_usuario, id_livro, data_retirada, data_devolucao_prevista, data_devolucao_real, multa) VALUES
(6,7, '2025-10-01', '2025-10-15', '2025-10-10', 0.00);

-- Empréstimo em andamento (data de devolução real nula)
INSERT INTO Emprestimo (id_usuario, id_livro, data_retirada, data_devolucao_prevista) VALUES
(2, 2, '2025-10-15', '2025-10-30');

SELECT * FROM Emprestimo;
select * from usuario;

DELETE FROM Usuario
WHERE id_usuario = 1
AND id_usuario NOT IN (
    SELECT id_usuario FROM Emprestimo
);


INSERT INTO Emprestimo (id_usuario, id_livro, data_retirada, data_devolucao_prevista) 
VALUES 
(2, 2, '2025-09-20', '2025-10-10');
