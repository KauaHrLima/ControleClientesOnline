CREATE TABLE clientes (
    id SERIAL PRIMARY KEY,
    nome_cliente VARCHAR(120) NOT NULL,
    email_cliente VARCHAR(120) UNIQUE NOT NULL,
    telefone_cliente VARCHAR(20) NOT NULL,
    cpf_cliente VARCHAR(20) UNIQUE NOT NULL,
    rg_cliente VARCHAR(20) UNIQUE NOT NULL,
    status VARCHAR(10) NOT NULL DEFAULT 'ATIVO' CHECK (
        status IN (
            'ATIVO',
            'INATIVO',
            'DESATIVADO'
        )
    ),
    cadastrado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    atualizado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE OR REPLACE FUNCTION ciente_atualizado_em()
RETURNS TRIGGER AS $$
BEGIN
    IF NEW IS DISTINCT FROM OLD THEN
    NEW.atualizado_em := CURRENT_TIMESTAMP;
    RETURN NEW; 
END;
$$ LANGUAGE PLPGSQL;

CREATE TRIGGER trg_ciente_atualizado_em
BEFORE UPDATE ON clientes
FOR EACH ROW
EXECUTE FUNCTION ciente_atualizado_em();

CREATE TABLE endereco (
    id SERIAL PRIMARY KEY,
    cliente_id INTEGER REFERENCES clientes (id),
    rua VARCHAR(120) NOT NULL,
    bairro VARCHAR(120) NOT NULL,
    numero_casa VARCHAR(20) NOT NULL,
    cep VARCHAR(60) NOT NULL
);