# Histórico de alterações do RanGO

## 2026-11-30

### Alterações locais anteriores à revisão

- `Persistencia/conexaoBD.java` já tinha uma alteração local na URL do PostgreSQL. Essa configuração foi preservada, e os valores de conexão ficam fora deste histórico.
- `Controle/EstabelecimentoControle.java` também já tinha uma alteração local. A revisão partiu dessa versão do arquivo.

### Revisão e correções

- `pom.xml` passou a compilar com Java 25 e aponta para `Visao.PagInicial` como classe de entrada.
- `CadastroProprietario.java` passou a chamar o controlador ao salvar, executar a gravação em segundo plano e bloquear o formulário durante a operação. Fechar a janela de cadastro mantém a aplicação aberta. O arquivo `.form` acompanha essa configuração.
- `EstabelecimentoControle.java` passou a validar razão social e categoria e a aceitar descrição opcional, pois a tela ainda não tem esse campo.
- `UsuarioControle.java` teve a ordem dos parâmetros de validação corrigida, incluindo e-mail e telefone.
- `EstabelecimentoDAO.java` teve a sintaxe do `INSERT` corrigida. Os dois DAOs passaram a fechar a conexão e o comando após cada gravação. `conexaoBD.java` passou a abrir uma conexão por operação e aceita as variáveis opcionais `RANGO_DB_URL`, `RANGO_DB_USER` e `RANGO_DB_PASSWORD`.
- `PagInicial.java` e `PagPedidos.java` passaram a abrir as telas existentes pelos botões de restaurantes e empresa.
- `Endereco.java` teve o construtor corrigido. `Foto.java` passou a aceitar imagem nula e a respeitar o recorte de pintura do Swing.

### Verificações

- O Maven gerou o JAR com Java 25. O projeto ainda não possui uma suíte de testes automatizados no repositório.
- As quatro telas foram abertas em teste, e os atalhos de navegação alterados foram verificados.
- Em um PostgreSQL temporário, foram verificados os dois cadastros, a rejeição de um registro duplicado e uma gravação posterior. O banco original não participou desse teste.
- Ficaram pendentes a tela de cadastro de cliente, a listagem dinâmica e seus filtros e seis imagens ausentes dos cartões.

### Registro do histórico

- Criados este arquivo e o `AGENTS.md` com a regra para registrar alterações futuras do usuário e do assistente.

### Tela de login e padronização visual

- `PagLogin.java` adiciona uma tela Java Swing com e-mail, senha com opção de exibir, validação de preenchimento e botões para voltar, cadastrar cliente e cadastrar empresa. A tela informa que o acesso por senha ainda não está disponível. O projeto ainda não tem autenticação ou armazenamento de senhas.
- `CadastroCliente.java` ganhou formulário de nome, CPF, e-mail e telefone. O botão Salvar usa o controlador e o DAO existentes em segundo plano, com mensagens de resultado. O esqueleto do NetBeans foi preservado.
- `EstiloRanGO.java` reúne a paleta verde e amarela e os estilos de cabeçalhos, campos e botões usados na interface. `PagInicial.java` e `PagPedidos.java` receberam o botão Entrar e ajustes de contraste no cabeçalho. `CadastroProprietario.java` recebeu campos no mesmo padrão, rótulos associados e suporte à tecla Enter para salvar.
- O Maven compilou 29 arquivos Java e gerou o JAR com Java 25. Em sessão gráfica, foram verificados os atalhos das duas telas para o login, a abertura dos dois cadastros, Voltar, a validação de e-mail vazio e a exibição da senha. As seis imagens dos restaurantes continuam ausentes. O clique de gravação do novo formulário de cliente não foi testado com o banco nesta etapa.

### Login integrado ao controlador e à persistência

- `PagLogin.java` passou a montar a interface em `initComponents()` e delega a validação e a autenticação a `UsuarioControle`. A consulta é executada em segundo plano, e a tela apresenta o resultado.
- `UsuarioControle.java` centraliza a validação do login e do cadastro. `SenhaCliente.java` gera e compara verificadores PBKDF2 com salt individual. `IClienteCRUD.java` e `ClienteDAO.java` ganharam operações para gravar e consultar a credencial.
- `CadastroCliente.java` ganhou um campo de senha para novos cadastros. A operação anterior de cadastro foi mantida para os demais chamadores. Registros antigos continuam sem senha e precisam de um fluxo de definição de senha antes de autenticar.
- Na época foi criado o script `banco/01_login_cliente.sql` para acrescentar a coluna do hash e garantir e-mail único entre contas com senha. A pasta foi retirada do projeto em seguida, conforme registrado abaixo. O banco original não foi alterado.
- O Maven gerou o JAR com Java 25. Em um PostgreSQL temporário, a migração foi executada duas vezes e foram validados o cadastro antigo, os novos cadastros, a senha correta e incorreta, a conta ausente, a rejeição de e-mail duplicado e os hashes distintos para senhas iguais.
- O login confirma a identidade de clientes. Sessão persistente, recuperação de senha e contas de empresa ainda não foram implementadas.

### Login editável no NetBeans

- Adicionado `PagLogin.form` ao lado de `PagLogin.java`, no mesmo formato das telas Swing do NetBeans. Cabeçalho, campos, rótulos e botões fazem parte do formulário e usam `GroupLayout`.
- A classe tem os blocos protegidos `initComponents` e `variables` e cinco eventos `ActionPerformed` associados pelo formulário. A autenticação continua delegada ao controlador.
- O Apache NetBeans 30 abriu a aba Design e exibiu o formulário, a Paleta e as propriedades de um rótulo selecionado. Foram conferidos 16 componentes e cinco eventos, e o Maven gerou o JAR com Java 25. A tentativa de salvar uma alteração visual durante a verificação não foi confirmada.

### Navegação da lista de restaurantes

- `PagPedidos.java` e `PagPedidos.form` exibem dois restaurantes da lista original, Hanna Sushi e Pizzaria Saturno. Os cartões abrem as respectivas páginas, e os atalhos Entrar e Empresa continuam disponíveis.
- Adicionados `PagHannaSushi.java`, `PagPizzariaSaturno.java` e seus formulários do NetBeans. As páginas exibem categoria, tempo estimado, cardápio de exemplo e o botão Voltar aos restaurantes. A navegação usa apenas eventos de botão em Java Swing. Os cardápios são exemplos fixos.
- O Maven gerou o JAR com Java 25. Em sessão gráfica, foram testados a entrada pela página inicial, os dois restaurantes, o retorno à lista e os atalhos Entrar e Empresa. Os arquivos `.form` e seus eventos foram conferidos.

### Restauração do layout e dos seis restaurantes

- Restaurados o layout original em duas colunas, os seis cartões e seus elementos visuais em `PagPedidos.java` e `PagPedidos.form`.
- Os nomes Hanna Sushi e Pizzaria Saturno viraram botões dentro dos cartões originais e continuam abrindo suas páginas. Pit Dog do Zacarias, Nonna Massas, Garagem Burguer e Broca Burguers aparecem como Fechado, sem botão de acesso.
- O Maven gerou o JAR com Java 25. O teste gráfico conferiu quatro indicações de Fechado, a abertura das duas páginas, o retorno à lista e os atalhos Entrar e Empresa. As seis imagens referenciadas pelo formulário original continuam ausentes no projeto.

### Botões de navegação no cabeçalho

- Página Inicial, Restaurantes e Sobre Nós viraram botões Swing com estilo de texto no cabeçalho de `PagInicial`, `PagPedidos` e `CadastroProprietario`. Os arquivos `.form` registram os botões e os eventos para edição no NetBeans.
- Página Inicial e Restaurantes abrem a tela correspondente ou trazem a janela existente para frente. Sobre Nós abre um diálogo de apresentação do RanGO, também acessível por Saiba mais.
- O Maven gerou o JAR com Java 25. O teste gráfico conferiu os três cabeçalhos, o diálogo e a reutilização das janelas abertas. Os eventos foram conferidos nos três arquivos `.form`.

### Retirada da pasta banco

- Retirada a pasta `banco`, criada para guardar um SQL de preparação do login. O arquivo foi movido para um diretório temporário fora do projeto para permitir recuperação. Nenhuma mudança no PostgreSQL foi executada.
- Verificado que o código Java não carrega o arquivo SQL. O login e o cadastro com senha continuam dependendo da coluna `usuario.senha_hash` no PostgreSQL.

### Acesso de demonstração para o MVP

- Removido `SenhaCliente.java` e retirado o campo de senha do acesso e do cadastro de cliente. O DAO voltou a gravar os quatro campos do cadastro original. A coluna `senha_hash` deixou de ser necessária.
- `PagLogin.java` e seu formulário do NetBeans passaram a exibir Acesso de demonstração, com e-mail e botão Continuar. A visão chama `UsuarioControle.emailCadastrado`, que valida o preenchimento e usa `ClienteDAO.existeEmail`. Um e-mail encontrado abre a lista pública de restaurantes. O MVP demonstra consulta e navegação, sem autenticação de identidade.
- O Maven gerou o JAR com Java 25. Em uma sessão gráfica com PostgreSQL temporário e sem coluna de senha, foram testados o cadastro sem senha, o e-mail vazio, o e-mail ausente e a abertura da lista com um e-mail cadastrado. O banco original não foi alterado.

### Organização dos cardápios dos restaurantes

- `PagHannaSushi.java` e `PagPizzariaSaturno.java`, com seus arquivos `.form`, passaram a apresentar três produtos por restaurante, cada um com nome, descrição, porção ou tamanho e preço em reais.
- Os produtos são separados por linhas e têm preços alinhados à direita. As duas telas identificam os dados como ilustrativos e preservam o botão Voltar aos restaurantes.
- Confirmados o build com Java 25, a correspondência dos textos no Java e nos formulários e, em sessão gráfica, a exibição dos produtos, o alinhamento dos preços e a navegação de ida e volta.
