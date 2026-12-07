# RanGO (Rango Goiano)

**Resumo da Especificação de Requisitos de Sistema (ERS), versão 0.0.7, de 06/12/2026**

Projeto Integrador de Análise e Desenvolvimento de Sistemas, Faculdade de Tecnologia SENAI Fatesg.

[Consultar a ERS completa em PDF](file:///home/tz_coronel/Documentos/ChatGPT/PI/V05_ERS_RanGO.pdf) · [Baixar a versão editável em ODT](file:///home/tz_coronel/Documentos/ChatGPT/PI/V05_ERS_RanGO.odt)

## Escopo da versão desktop

O RanGO é uma aplicação desktop em Java Swing que facilita a consulta a pequenos estabelecimentos de alimentação de Goiânia, a comparação de cardápios e o registro de pedidos. A persistência dos cadastros e dos pedidos utiliza PostgreSQL.

| Perfil | Funcionalidades previstas |
| - | - |
| Consumidor | Criar cadastro, entrar com e-mail e senha, consultar restaurantes e cardápios, gerenciar o carrinho e confirmar o pedido. A lista de restaurantes também pode ser aberta pela página inicial. |
| Responsável pelo estabelecimento | Cadastrar o negócio com CNPJ, razão social, nome fantasia, telefone, categoria e senha. Entrar com CNPJ e senha para consultar a situação de funcionamento da loja e os pedidos recebidos. |


O endereço é opcional nos cadastros. Os cardápios demonstrativos apresentam nome, descrição, porção e preço dos produtos. O carrinho reúne itens de um único estabelecimento e recalcula o total quando o consumidor altera quantidades ou remove produtos. A confirmação do pedido prevê a gravação dos itens no banco e a apresentação do número do pedido.

O modelo comercial prevê uma taxa sobre os produtos vendidos, com valor a definir. O processamento de pagamentos e a cobrança da taxa ficam fora do escopo desta versão.

## Validação dos pedidos

O teste chegou à tela de solicitação de confirmação da compra. A gravação do pedido (UC07) e a consulta desse pedido no painel do estabelecimento (UC09) ficaram pendentes de validação por dependerem da conexão com o PostgreSQL no ambiente de teste.

## Onde consultar os detalhes

As páginas correspondem à numeração impressa no PDF.

| Conteúdo | Página |
| - | -: |
| Histórias de usuário | [12](file:///home/tz_coronel/Documentos/ChatGPT/PI/V05_ERS_RanGO.pdf#page=13) |
| Requisitos funcionais e de qualidade | [14 a 22](file:///home/tz_coronel/Documentos/ChatGPT/PI/V05_ERS_RanGO.pdf#page=15) |
| Regras de domínio, restrições e dados do sistema | [23 a 33](file:///home/tz_coronel/Documentos/ChatGPT/PI/V05_ERS_RanGO.pdf#page=24) |
| Casos de uso e diagramas de sequência | [34 a 39](file:///home/tz_coronel/Documentos/ChatGPT/PI/V05_ERS_RanGO.pdf#page=35) |
| Matriz de rastreabilidade dos requisitos | [40](file:///home/tz_coronel/Documentos/ChatGPT/PI/V05_ERS_RanGO.pdf#page=41) |
| Interfaces, diagramas de domínio e de classes e apêndices | [41 a 48](file:///home/tz_coronel/Documentos/ChatGPT/PI/V05_ERS_RanGO.pdf#page=42) |


A matriz de rastreabilidade relaciona histórias de usuário, requisitos funcionais, requisitos de qualidade, regras de domínio e restrições. O **X** marca um vínculo direto nos dois sentidos, e a diagonal sombreada indica o cruzamento de cada item consigo mesmo.

