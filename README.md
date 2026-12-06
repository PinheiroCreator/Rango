# RanGO 

 -  Autores: Matheus Pinheiro, Beatriz Nascimento, Matheus henrique
------------------------------------------------------------------------
## 1º Entrega

### 1.1 Objetivo

Reduzir a dependência de pequenos estabelecimentos alimentícios de plataformas de alto custo e canais informais de gestão, provendo um sistema próprio de cardápio, pedidos e pagamento, e aumentando a visibilidade desses estabelecimentos para a comunidade local.

### 1.2 Escopo

#### 1.2.1 Objetivo

O sistema permite que empresas alimentícias gerenciem seus cardápios, formas de pagamento, configurem o modo de aceite de pedidos (manual ou automático). Os pedidos realizados pelos clientes são gerenciados em painel dedicado.

O cliente pessoa física poderá consultar estabelecimentos por nome, região, categoria (ex.: japonês, nordestino, etc) ou palavra-chave. Realizará pedidos diretamente pela plataforma e pagamento via gateway de pagamento seguro, conforme opções habilitadas pelo estabelecimento. Se registrado, poderá selecionar a opção "Pagar na retirada/entrega", deixar avaliação após o recebimento do pedido e registrar sugestões de serviços para sua região, visíveis publicamente para outros usuários, que podem reagir a elas. O comerciante pode visualizar sugestões registradas pela comunidade e tomar ações a partir delas, conforme seu critério.

------------------------------------------------------------------------

## 2º Entrega 

### 2.1 Pesquisa com o Usuario

Pesquisa quantitativa e qualitativa por questionário online (Google Forms), com perguntas fechadas (múltipla escolha e escala) e perguntas abertas. 

Link do formulário para **Clientes:** [https://docs.google.com/forms/d/e/1FAIpQLScqgMTpOecXXGUIdw5kPvdFSoDOinrPNtR9KnQ_0BoeIzBj1g/viewform]

Link do formulário para **Estabelecimentos:** [https://docs.google.com/forms/d/e/1FAIpQLScqgMTpOecXXGUIdw5kPvdFSoDOinrPNtR9KnQ_0BoeIzBj1g/viewform]

### 2.2 Amostra
- Total de respostas: [N]
- Clientes: [N] | Proprietários: [N]
- Período da coleta: [28/09/26] a [07/12/26]
- Divulgação: [WhatsApp, abordagem presencial]

## Banco de dados local

Crie um banco PostgreSQL vazio e carregue o esquema:

```sh
createdb rango
psql -d rango -v ON_ERROR_STOP=1 -f src/main/resources/Model/esquema.sql
```

Configure `RANGO_DB_URL` com o endereço JDBC do banco, `RANGO_DB_USER` com o usuário e `RANGO_DB_PASSWORD` com a senha antes de iniciar o RanGO. O script é para um banco novo. Em uma instalação que já tem dados, preserve as tabelas existentes e adapte o esquema antes de executar a aplicação.

Em um banco novo, o primeiro cliente tem ID 1. O PostgreSQL gera o ID no cadastro. Entrar novamente não cria outro registro. A sequência pode pular números após uma tentativa de gravação que falhe e não reutiliza IDs de registros excluídos.

### Executar o aplicativo

Use JDK 25, Maven, PostgreSQL e uma sessão gráfica. Após criar a base e configurar as variáveis acima, execute na raiz do projeto:

```sh
mvn compile
java -cp "target/classes:$HOME/.m2/repository/org/postgresql/postgresql/42.7.4/postgresql-42.7.4.jar" Visao.PagInicial
```

Para carregar e consultar dados fictícios em uma base de demonstração já criada com o esquema:

```sh
psql -d rango -v ON_ERROR_STOP=1 -f src/main/resources/Model/demonstracao.sql
```

O cliente criado pelo SQL serve para consulta. Cadastre um cliente pela interface para demonstrar login com senha, ou ative a senha do cliente de exemplo pelo procedimento abaixo. O [guia de apresentação](GUIA_APRESENTACAO.md#modelagem-de-dados-do-mvp-entregue) contém o DER, o modelo lógico e o roteiro de demonstração.

### Endereço dos cadastros

Clientes e estabelecimentos podem salvar um endereço no cadastro. Para atualizar uma base existente,
aplique `src/main/resources/Model/003_endereco.sql` no banco do RanGO antes de iniciar a nova versão.
Bases novas recebem a tabela pelo `esquema.sql`.

### Login de cadastros anteriores

Em um banco existente, aplique `src/main/resources/Model/001_senha_cliente.sql` para adicionar a coluna `senha`. O login de demonstração guarda a senha em texto simples. Cadastros antigos, inclusive os que usavam `senha_hash`, precisam definir uma senha na nova coluna. Para ativar a senha de um cadastro antigo, execute no terminal, a partir da raiz do projeto e com o banco correto configurado:

```sh
java -cp "target/classes:$HOME/.m2/repository/org/postgresql/postgresql/42.7.4/postgresql-42.7.4.jar" Controle.AtivarSenhaCliente
```

O comando pede o e-mail e a nova senha sem exibir a senha. Ele só atende cadastros que ainda estão sem senha.

### Acesso do estabelecimento

O botão **Empresa** abre o login com CNPJ e senha. O cadastro de estabelecimento já pede uma senha. Para um banco existente, aplique `src/main/resources/Model/002_senha_estabelecimento.sql` para adicionar a coluna. O acesso de demonstração armazena essa senha em texto simples.

Para ativar o acesso de um estabelecimento que já existia, execute no terminal com o banco do RanGO configurado e informe o CNPJ cadastrado e a nova senha.

```sh
java -cp "target/classes:$HOME/.m2/repository/org/postgresql/postgresql/42.7.4/postgresql-42.7.4.jar" Controle.AtivarSenhaEstabelecimento
```

O painel apresenta os pedidos do estabelecimento autenticado. Como o esquema do MVP grava o nome da loja no pedido, pedidos com nome de loja ambíguo entre dois cadastros não são exibidos.
