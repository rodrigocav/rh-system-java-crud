CREATE DATABASE empresa;
USE empresa;

-- Cria a tabela com o nome de coluna EXATO usado no código Java
CREATE TABLE funcionarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100),
    cpf VARCHAR(14) UNIQUE, 
    estado VARCHAR(50),
    capital VARCHAR(50),
    cep VARCHAR(10),
    endereco VARCHAR(200),
    telefone VARCHAR(14),
    setor VARCHAR(50),
    tipo VARCHAR(20),
    salario_ou_valorhora DOUBLE
);

select * from funcionarios;


