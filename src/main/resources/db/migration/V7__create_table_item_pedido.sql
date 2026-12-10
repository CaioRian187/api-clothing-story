CREATE TABLE IF NOT EXISTS item_pedido(
    "id"             UUID           PRIMARY KEY,
    "quantidade"     INTEGER        NOT NULL,
    "preco_unitario" DECIMAL(10, 2) NOT NULL,
    "produto_id"     UUID           NOT NULL,
    "pedido_id"      UUID           NOT NULL,
    FOREIGN KEY("produto_id") REFERENCES produtos(id),
    FOREIGN KEY("pedido_id")  REFERENCES pedidos(id)
);