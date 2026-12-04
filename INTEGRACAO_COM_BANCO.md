# Integração do RanGO com o PostgreSQL

O RanGO é uma aplicação desktop em Java Swing. Ao cadastrar um cliente, entrar na conta, cadastrar um estabelecimento ou confirmar um pedido, a aplicação acessa o PostgreSQL diretamente pelo driver JDBC declarado no [pom.xml](pom.xml). A tela inicial é `Visao.PagInicial`.

## Da interface ao banco

```text
Tela Swing → Controlador → DAO → JDBC → PostgreSQL
```

- **Visao** reúne as telas e os eventos dos botões. A tela coleta os dados e apresenta o resultado da operação.
- **Controle** coordena o cadastro, a autenticação e a finalização do carrinho.
- **Model** representa os dados em objetos Java, como `Cliente`, `Estabelecimento`, `Pedido` e `Carrinho`.
- **Persistencia** contém os DAOs, classes responsáveis por executar SQL e converter resultados do banco em objetos Java.

Os DAOs chamam `conexaoBD.getConexao()`, que lê a configuração do ambiente e abre a conexão com `DriverManager.getConnection()`. Cada operação abre sua conexão quando precisa acessar o banco. Os comandos usam `PreparedStatement` para passar valores como parâmetros, e o `try-with-resources` fecha os recursos JDBC ao sair do bloco. [Código da conexão](src/main/java/Persistencia/conexaoBD.java)

## Operações que acessam o banco

| Ação na interface | Caminho no código | Operação no PostgreSQL |
| --- | --- | --- |
| Cadastrar cliente | `CadastroCliente` → `UsuarioControle` → `ClienteDAO` | Insere na tabela `usuario`. O PostgreSQL gera o ID e o devolve com `RETURNING id`. |
| Entrar como cliente | `PagLogin` → `UsuarioControle` → `ClienteDAO` | Consulta `senha` pelo e-mail sem distinguir maiúsculas de minúsculas. A comparação com a senha digitada ocorre no Java. |
| Cadastrar estabelecimento | `CadastroProprietario` → `EstabelecimentoControle` → `EstabelecimentoDAO` | Insere o estabelecimento com CNPJ, dados comerciais, categoria e situação de abertura. |
| Confirmar pedido | `PagCarrinho` → `CarrinhoControle` → `PedidoDAO` | Insere o pedido e seus itens em uma transação. |

O cadastro guarda a senha em texto simples na coluna `senha`. No login, o Java compara o texto digitado com o valor retornado pelo banco usando `equals`. Contas antigas com a nova coluna vazia precisam ativar uma senha para entrar. [Ativação de contas antigas](README.md#login-de-cadastros-anteriores)

Enquanto o cliente edita o carrinho, os itens ficam em memória. Na confirmação, o DAO insere o pedido, recupera seu ID e usa esse ID para gravar os itens. O banco confirma tudo com `commit` após a gravação dos itens. Se ocorrer um erro de SQL durante a gravação, o DAO faz `rollback`. O carrinho é esvaziado após a gravação bem-sucedida. [Controlador do carrinho](src/main/java/Controle/CarrinhoControle.java) · [Gravação do pedido](src/main/java/Persistencia/PedidoDAO.java)

## Tabelas e relacionamentos

| Tabela | O que armazena |
| --- | --- |
| `usuario` | ID, CPF, nome, e-mail, telefone e senha. CPF e e-mail são únicos. |
| `estabelecimento` | ID, CNPJ único, nome fantasia, razão social, telefone, descrição, categoria e indicador de abertura. |
| `pedido` | ID, nome da loja, valor total, status inicial `Recebido` e data de criação. |
| `item_pedido` | ID do pedido, nome do produto, quantidade e preço unitário. A chave primária combina o ID do pedido e o nome do produto. |

Um pedido pode ter vários itens. A chave estrangeira `item_pedido.pedido_id` referencia `pedido.id`, e excluir um pedido também exclui os itens dele. No esquema atual, a loja e o produto são gravados como texto. O pedido não possui uma referência ao cliente nem ao cadastro do estabelecimento. Os cardápios das telas são definidos no Java. [Esquema SQL](src/main/resources/Model/esquema.sql) · [Guia de apresentação](GUIA_APRESENTACAO.md#modelagem-de-dados-do-mvp-entregue)

## Configuração local

Em uma instalação nova, com o PostgreSQL em execução, rode os comandos na raiz do projeto usando uma conta com permissão para criar o banco e suas tabelas.

```sh
createdb rango
psql -d rango -v ON_ERROR_STOP=1 -f src/main/resources/Model/esquema.sql
```

Configure as variáveis no mesmo terminal em que for iniciar o aplicativo, ou no ambiente de execução da IDE. Neste exemplo, o banco criado pelos comandos acima se chama `rango`.

```bash
export RANGO_DB_URL='jdbc:postgresql://localhost:5432/rango'
export RANGO_DB_USER='seu_usuario'
read -r -s -p 'Senha do PostgreSQL: ' RANGO_DB_PASSWORD
printf '\n'
export RANGO_DB_PASSWORD
```

Use o nome exato do banco na URL. A configuração padrão do código aponta para `Rango`, com inicial maiúscula. O esquema é aplicado via `psql`. As instruções de execução com JDK 25 e Maven e de atualização de bases antigas estão no [README](README.md#banco-de-dados-local).
