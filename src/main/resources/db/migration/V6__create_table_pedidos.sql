CREATE TABLE IF NOT EXISTS pedidos(
    "id"               UUID           PRIMARY KEY,
    "status_pedido"    VARCHAR(30)    NOT NULL DEFAULT 'CRIADO',
    "valor_total"      DECIMAL(10, 2) NOT NULL,
    "data_criacao"     TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "data_atualizacao" TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "cliente_id"       UUID           NOT NULL,
    FOREIGN KEY("cliente_id") REFERENCES usuarios(id)
);
