# RanGO (Rango Goiano): Resumo da ERS

Resumo da Especificação de Requisitos de Sistema (ERS), versão 0.0.6 (03/12/2026), do projeto RanGO.

- **Instituição:** Faculdade de Tecnologia SENAI Fatesg
- **Curso:** Análise e Desenvolvimento de Sistemas (ADS2), Projeto Integrador PI2026/2
- **Equipe:** Matheus Henrique, Matheus Pinheiro, Beatriz Souza
- **Referência de estrutura:** IEEE 830

## 1. Visão geral

O RanGO é uma aplicação desktop em Java Swing para consulta a estabelecimentos do ramo alimentício e seus cardápios. Atende pequenos negócios locais, que ganham visibilidade, e consumidores que buscam opções de alimentação na região.

**Escopo desta versão:** cadastro de clientes e de estabelecimentos, acesso de demonstração por e-mail e senha, lista de restaurantes e cardápios demonstrativos (nome, descrição, porção e preço). A visualização do carrinho faz parte da demonstração.

## 2. Perfis de usuário

| Perfil | Objetivo |
|---|---|
| Consumidor | Cadastrar-se, acessar a demonstração, consultar restaurantes e comparar produtos por descrição, porção e preço |
| Responsável pelo estabelecimento | Cadastrar o negócio com CNPJ, razão social, nome fantasia, categoria e telefone |

## 3. Ambiente técnico

| Item | Valor |
|---|---|
| Plataforma | Java (Swing), build Maven, Java 25 |
| SGBD | PostgreSQL via JDBC (driver `org.postgresql:postgresql` 42.7.4) |
| Endereço e porta do banco | `localhost`, `5432` |
| Nome do banco | `rango` |
| URL de conexão | `jdbc:postgresql://localhost:5432/rango` (alterável pela variável de ambiente `RANGO_DB_URL`) |
| Servidor de aplicação | Não aplicável (a aplicação roda no computador do usuário e conecta direto ao banco) |
| Hardware | Computador de mesa ou notebook, com teclado e mouse ou touchpad |
| Limites de memória | Sem mínimo ou máximo de RAM definido; cerca de 2 GB de espaço livre em disco, com Java e PostgreSQL já instalados |
| Classe principal | `Visao.PagInicial` |

## 4. Histórias de usuário

| ID | Resumo |
|---|---|
| HU001 | Consumidor cadastra nome completo, CPF, e-mail, telefone e senha |
| HU002 | Responsável cadastra razão social, nome fantasia, CNPJ, categoria e telefone |
| HU003 | Consumidor acessa a demonstração com e-mail e senha e recebe orientação se o e-mail não estiver cadastrado |
| HU004 | Consumidor consulta lista de restaurantes com nome e categoria |
| HU005 | Consumidor consulta cardápios e compara descrição, porção e preço |
| HU006 | Consumidor recebe mensagem quando o e-mail não é encontrado e pode iniciar o cadastro na mesma tela |
| HU007 | Consumidor consulta situação de funcionamento e previsão de entrega, quando disponíveis |
| HU008 | Consumidor consulta descrição, porção e preço de cada produto |

## 5. Requisitos funcionais

Todos com prioridade Essencial.

| ID | Nome | Origem | Descrição resumida |
|---|---|---|---|
| RF001 | Cadastrar cliente | HU001 | Formulário com nome completo, CPF, e-mail, telefone e senha; registra o cliente ao salvar com dados válidos |
| RF002 | Cadastrar estabelecimento | HU002 | Formulário com razão social, nome fantasia, CNPJ, telefone e categoria; registra o estabelecimento ao salvar com dados válidos |
| RF003 | Acessar a demonstração com e-mail e senha | HU003 | Verifica as credenciais antes de conceder acesso |
| RF004 | Informar e-mail não cadastrado | HU003, HU006 | Mantém o usuário na tela de acesso, informa que o e-mail não está cadastrado e permite abrir o cadastro por "Cadastrar cliente" |
| RF005 | Exibir lista de restaurantes | HU004 | Lista com nome e categoria; dá acesso ao cardápio dos que possuem cardápio demonstrativo |
| RF006 | Exibir informações de funcionamento e entrega | HU007 | Mostra indicação de fechado ou previsão de entrega junto ao restaurante, quando disponível |
| RF007 | Consultar cardápio demonstrativo | HU005, HU008 | Mostra nome do estabelecimento e, por produto, nome, descrição, porção e preço |

## 6. Requisitos de qualidade

Todos com prioridade Essencial.

| ID | Nome | Descrição resumida |
|---|---|---|
| RQ001 | Clareza dos campos de cadastro | Rótulos sempre visíveis; Razão social e Nome fantasia identificados individualmente |
| RQ002 | Clareza das mensagens de acesso | Distinguir "e-mail não encontrado" de "falha impediu a consulta", em português acessível |
| RQ003 | Legibilidade dos cardápios | Nome, descrição, porção e preço no mesmo bloco visual; valores em reais; preços iniciais com "a partir de" |
| RQ004 | Consistência da navegação | Mesma ação com a mesma denominação em todas as telas |
| RQ005 | Confiabilidade do registro | Confirmar o cadastro somente após concluir a gravação; informar falha quando não concluído |
| RQ006 | Navegação por teclado | Tab percorre campos e botões em ordem coerente, com indicação visual de foco |

## 7. Regras de domínio

| ID | Nome | Regra |
|---|---|---|
| RD001 | Identificação do cliente | CPF identifica a pessoa física; e-mail e senha são usados no acesso |
| RD002 | Identificação comercial | CNPJ e razão social identificam a empresa; nome fantasia é o nome comercial |
| RD003 | Categoria do estabelecimento | Deve pertencer às opções oferecidas pelo sistema |
| RD004 | Condição de acesso | Exige e-mail do cliente e senha correspondente |
| RD005 | Vínculo do cardápio | Cada cardápio reúne os produtos associados ao estabelecimento selecionado |
| RD006 | Preço de referência | Preço em reais corresponde à porção descrita; valor inicial é indicado com "a partir de" |

## 8. Restrições

| ID | Nome | Descrição |
|---|---|---|
| RT001 | Plataforma da entrega | Aplicação para computadores em Java Swing, compatível com a versão de Java definida no projeto Maven |
| RT002 | Persistência dos cadastros | Cadastro e consulta de e-mail dependem de conexão JDBC com uma instância PostgreSQL configurada para o RanGO |
| RT003 | Limite da demonstração | Catálogo com produtos e preços ilustrativos; escopo inclui consulta ao cardápio e visualização do carrinho |

## 9. Dados do sistema

| ID | Entidade | Campos |
|---|---|---|
| DD001 | Cadastro do cliente | Nome, CPF, E-mail, Telefone, Senha |
| DD002 | Cadastro do estabelecimento | CNPJ, Razão social, Nome fantasia, Telefone, Categoria (enumeração) |
| DD003 | Cartão de restaurante | Nome, Categoria, Avaliação, Funcionamento, Entrega, Frete |
| DD004 | Produto de cardápio | Estabelecimento (referência), Produto, Descrição, Porção, Preço (R$) |

Os tamanhos máximos dos campos estão como "indefinidos" na ERS.

## 10. Casos de uso

| ID | Caso de uso | Requisitos |
|---|---|---|
| UC01 | Cadastro do cliente | RF001 |
| UC02 | Cadastro do estabelecimento | RF002 |
| UC03 | Entrar como cliente | RF003, RF004 |
| UC04 | Consulta ao catálogo | RF005, RF006 |
| UC05 | Consulta ao cardápio | RF007 |

Diagramas de sequência: cadastro (RF001 e RF002), acesso demonstrativo (RF003 e RF004) e consulta ao catálogo (RF005 a RF007).

## 11. Telas (protótipo)

| Tela | Requisitos |
|---|---|
| Página inicial | RQ004 |
| Acesso do cliente | RF003, RF004, RQ002, RQ006 |
| Cadastro de cliente | RF001, RQ001, RQ005, RQ006 |
| Lista de restaurantes | RF005, RF006, RQ004 |
| Cardápios (ex.: Hanna Sushi, Pizzaria Saturno) | RF007, RQ003, RQ004 |
| Cadastro de estabelecimento | RF002, RQ001, RQ005, RQ006 |

## 12. Modelagem

- **Diagrama de domínio:** um estabelecimento pode aparecer na lista sem ter cardápio demonstrativo; cada item pertence ao cardápio em que é apresentado.
- **Diagrama de classes:** `Cliente` e `Proprietario` herdam de `Usuario`; a categoria do estabelecimento é uma enumeração.
- **Rastreabilidade:** a matriz cruza HU, RF, RQ, RD e RT, com vínculo direto marcado nos dois sentidos.

## 13. Controle de versões

| Versão | Data | Autor | Notas |
|---|---|---|---|
| 0.0.2 | 20/10/2026 | Matheus Henrique | Formatação e histórico de revisão |
| 0.0.3 | 25/10/2026 | Matheus Henrique | Atualização dos requisitos |
| 0.0.4 | 27/10/2026 | Matheus Henrique | Complementação da ERS da versão |
| 0.0.5 | 01/12/2026 | Matheus Henrique | Inserção do protótipo |
| 0.0.6 | 03/12/2026 | Matheus Henrique | Formatação do texto |

## 14. Referências

- Repositório: https://github.com/PinheiroCreator/Rango
- Documento completo: `V05_ERS_RanGO` (ERS versão 0.0.6)
