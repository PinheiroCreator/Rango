-- Execute em uma base de demonstração após esquema.sql.
BEGIN;

INSERT INTO usuario (cpf, nome, email, telefone)
VALUES ('00000000000', 'Cliente Demonstração', 'cliente.demo@example.invalid', '00000000000')
ON CONFLICT DO NOTHING;

INSERT INTO estabelecimento (cnpj, nomeFantasia, razaoSocial, telefone, categoria, aberto)
VALUES ('00000000000000', 'Cozinha Demonstração', 'Cozinha Demonstração', '00000000000', 'Marmitaria', TRUE)
ON CONFLICT DO NOTHING;

WITH pedido_demo AS (
    INSERT INTO pedido (loja, total)
    SELECT 'Cozinha Demonstração', 37.50
    WHERE NOT EXISTS (SELECT 1 FROM pedido WHERE loja = 'Cozinha Demonstração')
    RETURNING id
)
INSERT INTO item_pedido (pedido_id, produto, quantidade, preco_unitario)
SELECT pedido_demo.id, item.produto, item.quantidade, item.preco
FROM pedido_demo
CROSS JOIN (VALUES ('Marmita', 2, 15.00), ('Suco', 1, 7.50)) AS item(produto, quantidade, preco);

SELECT p.id, p.loja, p.status, p.total, SUM(i.quantidade * i.preco_unitario) AS total_itens
FROM pedido p
JOIN item_pedido i ON i.pedido_id = p.id
WHERE p.loja = 'Cozinha Demonstração'
GROUP BY p.id;

COMMIT;
