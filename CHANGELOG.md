# Histórico de alterações do RanGO

## 2026-12-06

- Atualizado o diagrama de classes editável do Draw.io com endereços opcionais, assinaturas de cadastro e login de estabelecimento. Conferidas as referências das conexões e as multiplicidades no XML.
- Registrado no MER de RangoBanco.pdf que o endereço é opcional nos cadastros de cliente e estabelecimento. Conferidos o modelo lógico e a correspondência do modelo físico com esquema.sql.
- Adaptada a tela de endereço ao estilo compartilhado dos cadastros do RanGO, com cabeçalho verde, campos em duas colunas e botões padrão. Validados o build e as ações da janela no Nimbus com os cadastros de cliente e estabelecimento.
- Simplificada a persistência do endereço com comandos INSERT e UPDATE separados e transação junto ao cadastro. Repetidos o build e os testes de integração em PostgreSQL.
- Atualizados os modelos conceitual, lógico e físico de RangoBanco.pdf para incluir endereço. Preservada a capa e conferidos o MER reaberto no brModelo, as chaves do lógico e o SQL extraído do físico.
- Adicionado endereço opcional aos cadastros de cliente e estabelecimento. Incluída a tabela endereco no esquema e aplicada a migração ao banco local Rango. Verificados o build e os fluxos de cadastro, consulta, atualização, falha de validação e exclusão em PostgreSQL temporário com base nova e migrada.
- Reorganizado o MER editável no brModelo conforme a referência, com Pedido ao centro, Realiza e Recebe nas laterais e Contém acima de Item de pedido. Reaberto o arquivo no brModelo e conferidas as seis cardinalidades conceituais.
- Atualizada a página conceitual de RangoBanco.pdf com o MER exportado do brModelo. Conferidas as seis cardinalidades e a renderização das outras sete páginas.
- Substituído o modelo físico no PDF pelo script PostgreSQL das quatro tabelas do RanGO. Conferidos o SQL extraído do PDF e as três páginas anteriores.

## 2026-12-05

- Alinhada a cardinalidade entre pedido e item no MER ao SQL atual e diferenciada da regra de finalização do Java. Retiradas as cardinalidades visíveis das relações conceituais sem vínculo persistido.
- Adicionadas ao MER e à sua página no PDF as relações conceituais de cliente e estabelecimento com pedido, com linhas tracejadas para indicar a ausência de chaves estrangeiras no SQL atual.
- Substituída somente a página do MER em RangoBanco.pdf pelo diagrama da aplicação atual, com preservação das páginas dos modelos lógico e físico.
- Restaurados RangoBanco.pdf e RangoBanco.xml à versão anterior à revisão, a pedido do usuário.
- Ajustada no MER e na página conceitual do PDF a cardinalidade de Pedido para um ou mais itens, conforme a finalização no Java. Registrada no PDF a diferença para a restrição do esquema físico.
- Atualizado o MER editável do brModelo com as quatro entidades do esquema atual e o vínculo entre pedido e item. O diagrama reaberto foi exportado para a página conceitual do PDF.
- Alinhados os modelos conceitual, lógico e físico de RangoBanco.pdf e RangoBanco.xml às quatro tabelas usadas pelo Java. Preservada a capa do PDF e conferido o SQL dos dois documentos com esquema.sql.

## 2026-12-04

- A Pizzaria Saturno passou a aparecer como Aberto no cartão da lista de restaurantes, com a indicação verde no Java e no formulário.
- Removidos os filtros sem ação da lista de restaurantes. O cartão Pizzaria Saturno ganhou um botão para abrir o cardápio com retorno à lista. Conferidos a compilação e o cálculo do layout com o novo botão.
- Adicionado login de estabelecimento com CNPJ e senha, senha no cadastro e comando para ativar contas antigas. O painel passou a exibir apenas a loja autenticada e omite pedidos de lojas homônimas. Validados autenticação, ativação e filtro em PostgreSQL temporário. A coluna de senha foi adicionada ao banco local Rango.
- Corrigido no painel de estabelecimento e no formulário do NetBeans o espaçamento inválido do cabeçalho que interrompia a abertura da tela. Verificados o cálculo do layout Swing e a compilação com JDK 25.
- Adaptado o painel de estabelecimento ao padrão de telas Swing do NetBeans, com arquivo `.form`, `initComponents` e eventos nomeados. Conferidos os componentes e eventos do formulário e a compilação com JDK 25.
- Adicionado o painel de estabelecimento ao menu Empresa. A tela mostra se a loja está aberta ou fechada e lista pedidos com data, itens, total e status. As consultas de situação e pedidos foram verificadas em PostgreSQL temporário com duas lojas.
- Aplicada a migração da coluna `senha` no PostgreSQL local do RanGO. Verificadas a inserção de cliente e a consulta de senha em uma transação revertida após o teste.
- Simplificado o login de demonstração para gravar `usuario.senha` em texto simples e comparar com `String.equals`. Atualizados o esquema, a migração e a ativação de contas antigas. Compilação Maven com JDK 25 e verificação em PostgreSQL temporário passaram para cadastro, login, senha incorreta, migração repetida e ativação.
- Os arquivos RangoBanco.pdf e RangoBanco.xml já estavam presentes no início da revisão. A seção Modelo Físico do PDF apresenta em preto as oito tabelas do PostgreSQL informadas pelo usuário. A capa, o MER e a página do modelo lógico foram preservados.
- Apresentado o modelo lógico na notação da atividade de Banco de Dados, em texto e em PDF com chaves primárias em vermelho e estrangeiras em laranja.
- Criado o modelo lógico do RanGO no brModelo e o SQL de referência. Conferidas as nove chaves estrangeiras do arquivo reaberto e, em PostgreSQL temporário, as restrições de perfil, integridade dos pedidos, unicidade de e-mail, total histórico e exclusão em cascata.
- Corrigido o MER do brModelo com o vínculo de Cliente à especialização de Usuário, a senha do cliente, a porção do produto e o endereço opcional do estabelecimento. O arquivo salvo foi reaberto para conferir as alterações.
- Adicionado guia da integração do RanGO com o PostgreSQL, com a configuração JDBC, os fluxos de persistência, as tabelas e a transação de pedidos.

## 2026-12-03

- Adicionado diagrama de classes em Mermaid para documentar o domínio e as dependências dos fluxos de login, cadastro e finalização do carrinho.
- Adicionada versão editável do diagrama de classes em draw.io, com os mesmos elementos e relações.
- O diagrama em draw.io ganhou páginas para login e cadastros, carrinho e pedidos e classes do domínio. A página completa foi mantida.
- As associações receberam multiplicidades em UML nas páginas do Draw.io e na versão em Mermaid.
- Aumentado o espaçamento entre as classes e redesenhadas as conexões para contornar as caixas e usar pontos de entrada distintos.
- Documentados o DER e o modelo lógico do MVP, a execução do aplicativo e o roteiro de demonstração. Adicionado script SQL com dados fictícios e consulta de conferência.
- Validado o build com JDK 25, a abertura da tela inicial pelo comando do README e, em PostgreSQL 18.6 temporário, a carga repetida sem duplicatas, o login, o cadastro de estabelecimento, a gravação de pedido e itens e o rollback para quantidade inválida.

- Os scripts de criação do esquema e de migração de senha passaram da pasta `banco` na raiz para os recursos do Model. O README e o guia de apresentação apontam para os novos caminhos.

## 2026-12-01

- Na versão local que já estava presente no início da verificação, a Pizzaria Saturno passou a aparecer como Fechado, sem botão de acesso ao cardápio, em `PagPedidos.java` e `PagPedidos.form`.
- O Maven compilou 30 arquivos com Java 25 e gerou o JAR. Em sessão gráfica, foram conferidos os cinco cartões fechados, a abertura do cardápio do Hanna Sushi e os três preços, o retorno à lista, os atalhos de cadastro e a validação de e-mail vazio.
- Os controladores gravaram um cliente e um estabelecimento em PostgreSQL temporário. A consulta de e-mail distinguiu o endereço ausente do cadastrado. O banco configurado para o aplicativo não participou do teste.
- A execução confirmou que as seis imagens dos cartões continuam ausentes. A filtragem por categoria segue sem implementação.

### Tela de loja do Hanna Sushi

- O modelo da Pizzaria Saturno entrou no projeto em `TelaLoja.java` e `TelaLoja.form` antes desta alteração.
- `PagHannaSushi.java` e `PagHannaSushi.form` passaram a usar o layout do modelo, com três cartões de produtos, os mesmos preços do Hanna Sushi e um cabeçalho navegável. Página Inicial e Restaurantes retornam às respectivas telas. Sobre Nós abre o diálogo, Empresa abre o cadastro e Cliente abre o acesso de demonstração.
- Os botões Comprar agora reproduzem a apresentação do modelo e estão desativados. A lista de restaurantes continua abrindo o Hanna Sushi pelo cartão existente.
- Verificados o build Maven com Java 25, os textos e eventos no formulário do NetBeans e, em sessão gráfica com Nimbus, os cinco atalhos e os três preços.

### Carrinho do Hanna Sushi

- `Model/Carrinho.java` mantém produtos, quantidades e cálculos com `BigDecimal`. `Controle/CarrinhoControle.java` coordena as operações e mantém o carrinho em memória durante a execução.
- `PagHannaSushi.java` e seu formulário ganharam o atalho Carrinho e botões para adicionar os três produtos. `PagCarrinho.java` exibe preços, quantidades, subtotais e total, com ações para aumentar, diminuir, remover, voltar ao cardápio e confirmar o pedido de demonstração.
- A confirmação esvazia o carrinho. O fluxo de demonstração não grava pedidos nem cobra pagamentos.
- O build Maven com Java 25 passou. O teste gráfico verificou carrinho vazio, inclusão dos três produtos, inclusão repetida, alteração de quantidade, remoção, totais, retorno ao cardápio, retenção ao reabrir a loja e cancelamento e confirmação da finalização.

### Correção da tela e dos botões do carrinho

- `PagCarrinho` passou a usar `JFrame`, com formulário do NetBeans, cabeçalho verde e opção de executar a classe diretamente.
- Os seis botões Comprar agora nas telas Hanna Sushi e TelaLoja adicionam o produto e abrem o carrinho da loja correspondente. Os carrinhos mantêm seus itens separadamente. `TelaLoja` passou para o pacote `Visao`.
- O Maven compilou com Java 25. O teste gráfico conferiu a execução direta, os seis botões de compra, o retorno à loja, a separação dos carrinhos, as alterações de quantidade, a remoção e a confirmação e o cancelamento da finalização. Os eventos dos três formulários foram conferidos.

### Padronização da tela do carrinho

- O formulário `PagCarrinho.form` adotou o cabeçalho da loja com Página Inicial, Restaurantes, Sobre Nós, Empresa e Cliente, além do fundo branco e do rodapé verde com a marca RanGO.
- O carrinho continua usando `CarrinhoControle` para quantidades, remoção, total e finalização de demonstração em memória.
- O build com Java 25 passou. Foram conferidos a estrutura e os eventos do formulário, o cabeçalho e o rodapé, os cinco atalhos e os fluxos de compra das duas lojas.

### Simplificação do código do carrinho

- O código do carrinho adotou classes com construtores e getters, laços explícitos e eventos de botão que chamam diretamente `CarrinhoControle`. A visão alimenta a tabela com `DefaultTableModel`, e os cálculos continuam no modelo.
- Confirmados o build com Java 25 e o fluxo gráfico de ambas as lojas, incluindo totais, quantidades, remoção, navegação e finalização de demonstração.

### Padronização dos botões

- As oito telas passaram a usar os estilos de botão compartilhados em `EstiloRanGO`, com a paleta da TelaLoja, diferenciação por tipo de ação e estados de foco e desabilitado no Nimbus.
- Os formulários do NetBeans registram as mesmas chamadas de estilo do Java. O build com Java 25 passou. Na sessão gráfica, foram conferidos os botões das oito telas e exercitados os atalhos Empresa e Entrar, a abertura do Hanna Sushi e a compra com retorno à loja.

### Navegação com uma tela visível

- A navegação entre páginas passou a ocultar ou fechar a tela anterior. Voltar, Continuar comprando e o fechamento de uma tela aberta com retorno restauram a tela de origem.
- O Maven compilou com Java 25. O teste gráfico verificou uma única página visível por etapa no início, login, cadastros, lista de restaurantes, lojas e carrinhos.

### Atalhos da TelaLoja

- Página Inicial e Restaurantes passaram a trocar de tela. Empresa abre o cadastro e Cliente abre o login, ambos com retorno à loja. Sobre Nós abre o diálogo.
- O build com Java 25 passou. O teste gráfico verificou os cinco atalhos e a compra com retorno do carrinho à TelaLoja.

### Revisão de legibilidade

- As classes que inicializam o Nimbus passaram a compartilhar uma configuração. O evento de Entrar contém a consulta de login, a navegação usa um laço explícito e o cadastro de cliente trata a mensagem de erro em um único bloco.
- O carrinho soma os valores diretamente das quantidades. O build com Java 25 e as verificações de cálculo, paleta, navegação e atalhos da TelaLoja passaram.

### Persistência e IDs gerados no PostgreSQL

- O esquema em `banco/esquema.sql` cria as tabelas de usuários, estabelecimentos, pedidos e itens em um banco novo.
- Cadastrar um cliente cria um objeto `Cliente`, grava o usuário e exibe o ID gerado pelo PostgreSQL. Entrar novamente mantém o cadastro. Os DAOs de cliente e estabelecimento oferecem cadastro, consulta, atualização e exclusão.
- Finalizar no carrinho grava o pedido com status Recebido e os itens em uma transação. O carrinho só esvazia após a gravação.
- O Maven compilou com Java 25. Em PostgreSQL temporário, foram confirmados os IDs de cliente 1, 2 e 3, consulta pelo mesmo e-mail, edição e exclusão nos dois DAOs e a gravação do pedido com quantidade e preço. O banco existente não participou do teste.
- Seguem pendentes a autenticação por perfil, a gestão de cardápios no banco e o painel do comerciante para acompanhar e mudar o status dos pedidos.

### Diagnóstico do cadastro de clientes

- O cadastro passou a informar quando não consegue conectar ao PostgreSQL ou quando o CPF ou e-mail já está cadastrado.
- Na máquina local, o serviço PostgreSQL da porta 5432 estava parado. Iniciá-lo requer acesso de administrador. O build com Java 25 passou.
- Após o serviço voltar, a conexão com o banco local RanGO funcionou, mas as quatro tabelas do aplicativo estavam ausentes. O esquema foi aplicado em `public`. A tabela de clientes ficou acessível e a sequência confirmou o primeiro ID como 1.

### Login de cliente com senha

- Cadastro e login passaram a pedir senha. A senha é armazenada como hash com sal individual; o cadastro exibe apenas a confirmação e mantém o ID interno.
- A coluna de senha foi adicionada ao esquema e ao banco local. Um cadastro anterior permanece sem senha. O comando local `AtivarSenhaCliente` permite configurá-la sem alterar o ID.
- O build com Java 25 passou. O teste com PostgreSQL temporário confirmou login válido, recusa de senha errada, e-mail desconhecido e conta sem senha, além da preservação do ID.

### Regra de senha simplificada

- O cadastro e a ativação da senha exigem apenas que o campo seja preenchido. O login compara a senha digitada com a senha protegida da conta do e-mail informado, sem regra de tamanho.
- O código deixou de oferecer o cadastro sem senha e a consulta de e-mail usada pelo login de demonstração. A tela chama diretamente o método que confere a senha da conta.

### Guia de estudo e apresentação

- O arquivo `GUIA_APRESENTACAO.md` reúne mapa do código, exemplos de POO e SQL, roteiro de demonstração, checklist e perguntas de revisão.
- O guia foi reorganizado para estudo arquivo por arquivo, com código das classes e SQL, e foco nos eventos e métodos dos botões nas telas.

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
