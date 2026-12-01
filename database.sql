
CREATE TABLE usuario (
    id_usuario INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    telefone VARCHAR(20),
    cpf VARCHAR(14) NOT NULL UNIQUE,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE,
    senha VARCHAR(255) NOT NULL
);

CREATE TABLE profissional (
    id_usuario INT PRIMARY KEY,
    especializacao VARCHAR(100),

    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
);

CREATE TABLE contratante (
    id_usuario INT PRIMARY KEY,
    endereco VARCHAR(200) NOT NULL,

    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
);

CREATE TABLE servico (
    id_servico INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_contratante INT NOT NULL,
    tipo_servico VARCHAR(100) NOT NULL,
    local_servico VARCHAR(150) NOT NULL,
    valor_servico DECIMAL(10,2),
    titulo VARCHAR(150) NOT NULL,
    descricao TEXT NOT NULL,

    FOREIGN KEY (id_contratante) REFERENCES contratante(id_usuario)
);

CREATE TABLE proposta (
    id_proposta INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_servico INT NOT NULL,
    id_profissional INT NOT NULL,
    valor_proposta DECIMAL(10,2) NOT NULL,
    status VARCHAR(30),

    FOREIGN KEY (id_servico) REFERENCES servico(id_servico),
    FOREIGN KEY (id_profissional) REFERENCES profissional(id_usuario)
);

CREATE TABLE avaliacao (
    id_avaliacao INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_contratante INT NOT NULL,
    id_profissional INT NOT NULL,
    comentario TEXT,
    nota DECIMAL(2,1) NOT NULL CHECK (nota BETWEEN 1 AND 5),

    FOREIGN KEY (id_contratante) REFERENCES contratante(id_usuario),
    FOREIGN KEY (id_profissional) REFERENCES profissional(id_usuario)
);

CREATE TABLE conversa (
    id_conversa INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY
);

CREATE TABLE mensagem (
    id_mensagem INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_conversa INT NOT NULL,
    id_usuario INT NOT NULL,
    data_envio TIMESTAMP NOT NULL,
    conteudo TEXT NOT NULL,

    FOREIGN KEY (id_conversa) REFERENCES conversa(id_conversa),
    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
);

CREATE TABLE participa (
    id_conversa INT,
    id_usuario INT,

    PRIMARY KEY (id_conversa, id_usuario),

    FOREIGN KEY (id_conversa) REFERENCES conversa(id_conversa),
    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
);
