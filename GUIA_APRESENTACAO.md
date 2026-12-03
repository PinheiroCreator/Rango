# RanGO — Entenda o código arquivo por arquivo

O caminho principal é **botão da tela → controle → modelo ou DAO → PostgreSQL**. Por exemplo, clicar em Entrar chama `PagLogin`, que usa `UsuarioControle` para conferir a senha consultada por `ClienteDAO`.

Cada arquivo tem uma explicação e código para acompanhar. Os arquivos de modelo, controle, persistência e componentes gráficos aparecem completos, com os valores locais de conexão ocultos. Nas telas, os trechos mostram os cliques e os métodos que ajudam a ler esses cliques.

**Como ler um evento.** Em `entrar.addActionListener(this::entrarActionPerformed)`, o Swing registra o método `entrarActionPerformed` para executar quando o botão é acionado. Abra o método e acompanhe a primeira chamada até sua classe de destino. `this` é a janela atual.

**Atalhos no guia**

- [Telas e botões](#visao--botões-e-troca-de-telas)
- [Controle](#controle--o-que-acontece-depois-do-clique)
- [Modelo](#model--dados-e-regras-do-domínio)
- [Persistência](#persistencia--operações-no-postgresql)
- [Banco e arquivos de apoio](#banco-e-arquivos-de-apoio)

## Visao — Botões e troca de telas

### PagInicial.java

Primeira tela executada. Restaurantes abre a lista. Entrar abre o login e Empresa abre o cadastro de estabelecimento. Sobre Nós e Saiba mais chamam o diálogo informativo.

[Abrir PagInicial.java](src/main/java/Visao/PagInicial.java)

O [PagInicial.form](src/main/java/Visao/PagInicial.form) guarda os componentes, o layout e os vínculos de eventos gerados pelo NetBeans.


```java
        bntCliente.addActionListener(evento -> Navegacao.abrirComRetorno(this, new PagLogin()));

    private void btnPaginaInicialActionPerformed(java.awt.event.ActionEvent evt) {
        toFront();
    }

    private void btnRestaurantesActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.substituir(this, new PagPedidos());
    }

    private void btnSobreNosActionPerformed(java.awt.event.ActionEvent evt) {
        PagInicial.mostrarSobreNos(this);
    }

    private void BTNRestaurantesActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.substituir(this, new PagPedidos());
    }

    private void bntEmpresaActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new CadastroProprietario());
    }

    private void bntSaibaMaisActionPerformed(java.awt.event.ActionEvent evt) {
        mostrarSobreNos(this);
    }

    static void mostrarSobreNos(java.awt.Component origem) {
        javax.swing.JOptionPane.showMessageDialog(origem,
                "O RanGO aproxima clientes de pequenos estabelecimentos de alimentação.\n"
                + "Na página Restaurantes você pode encontrar opções locais e consultar os cardápios disponíveis.",
                "Sobre Nós | RanGO", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }
```

### PagPedidos.java

Mostra a lista de restaurantes. Hanna Sushi abre a loja e os atalhos do topo encaminham para as outras telas. Repare nos eventos dos filtros que têm apenas comentários. Eles ainda não fazem a pesquisa.

[Abrir PagPedidos.java](src/main/java/Visao/PagPedidos.java)

O [PagPedidos.form](src/main/java/Visao/PagPedidos.form) guarda os componentes, o layout e os vínculos de eventos gerados pelo NetBeans.


```java
    private void btnPaginaInicialActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.substituir(this, new PagInicial());
    }

    private void btnRestaurantesActionPerformed(java.awt.event.ActionEvent evt) {
        toFront();
    }

    private void btnSobreNosActionPerformed(java.awt.event.ActionEvent evt) {
        PagInicial.mostrarSobreNos(this);
    }

    private void btnHannaActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new PagHannaSushi());
    }

    private void bntClienteActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new PagLogin());
    }

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void bntEmpresaActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new CadastroProprietario());
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }
```

### PagLogin.java

O botão Continuar lê a senha, chama `autenticar` e abre a lista de restaurantes quando a combinação é válida. Voltar restaura a tela anterior. Os dois botões de cadastro abrem suas respectivas janelas.

[Abrir PagLogin.java](src/main/java/Visao/PagLogin.java)

O [PagLogin.form](src/main/java/Visao/PagLogin.form) guarda os componentes, o layout e os vínculos de eventos gerados pelo NetBeans.


```java
    private void entrarActionPerformed(java.awt.event.ActionEvent evt) {
        char[] senhaDigitada = senha.getPassword();
        senha.setText("");
        try {
            if (controle.autenticar(email.getText(), senhaDigitada)) {
                Navegacao.substituir(this, new PagPedidos());
            } else {
                exibirMensagem("E-mail ou senha inválidos.");
            }
        } catch (Exception erro) {
            logger.log(Level.WARNING, "Falha ao consultar cadastro", erro);
            exibirMensagem("Não foi possível entrar agora.");
        } finally {
            java.util.Arrays.fill(senhaDigitada, '\0');
        }
    }

    private void voltarActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.voltar(this);
    }

    private void cadastrarClienteActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new CadastroCliente());
    }

    private void cadastrarEmpresaActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new CadastroProprietario());
    }

    private void exibirMensagem(String texto) {
        mensagem.setForeground(EstiloRanGO.ERRO);
        mensagem.setText(texto);
    }
```

### CadastroCliente.java

Salvar lê os cinco campos e usa `SwingWorker` para gravar em segundo plano. O método `done` cuida das mensagens na tela. O ID continua interno. Voltar chama a navegação.

[Abrir CadastroCliente.java](src/main/java/Visao/CadastroCliente.java)

O [CadastroCliente.form](src/main/java/Visao/CadastroCliente.form) guarda os componentes, o layout e os vínculos de eventos gerados pelo NetBeans.


```java
        salvar.addActionListener(evento -> salvarCadastro());
        voltar.addActionListener(evento -> Navegacao.voltar(this));

    private void salvarCadastro() {
        String nomeCliente = nome.getText();
        String cpfCliente = cpf.getText();
        String emailCliente = email.getText();
        String telefoneCliente = telefone.getText();
        char[] senhaCliente = senha.getPassword();
        senha.setText("");
        habilitarCampos(false);

        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                try {
                    controle.cadastrarCliente(nomeCliente, cpfCliente, emailCliente, telefoneCliente, senhaCliente);
                    return null;
                } finally {
                    java.util.Arrays.fill(senhaCliente, '\0');
                }
            }

            @Override
            protected void done() {
                try {
                    get();
                    if (isDisplayable()) {
                        JOptionPane.showMessageDialog(CadastroCliente.this, "Cliente cadastrado com sucesso.");
                        Navegacao.voltar(CadastroCliente.this);
                    }
                } catch (InterruptedException erro) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException erro) {
                    Throwable causa = erro.getCause();
                    String mensagem;
                    if (causa instanceof IllegalArgumentException) {
                        mensagem = causa.getMessage();
                    } else {
                        mensagem = "Não foi possível salvar o cadastro.";
                        logger.log(java.util.logging.Level.WARNING, "Falha no cadastro de cliente", causa);
                    }
                    if (isDisplayable()) {
                        JOptionPane.showMessageDialog(CadastroCliente.this, mensagem, "Cadastro",
                                JOptionPane.WARNING_MESSAGE);
                    }
                } finally {
                    habilitarCampos(true);
                }
            }
        }.execute();
    }

    private void habilitarCampos(boolean habilitado) {
        nome.setEnabled(habilitado);
        cpf.setEnabled(habilitado);
        email.setEnabled(habilitado);
        telefone.setEnabled(habilitado);
        senha.setEnabled(habilitado);
        salvar.setEnabled(habilitado);
    }
```

### CadastroProprietario.java

Salvar lê os dados da empresa e usa um `SwingWorker` para chamar `EstabelecimentoControle`. Em caso de sucesso, a tela limpa o formulário e mostra uma mensagem. O cabeçalho tem atalhos de navegação.

[Abrir CadastroProprietario.java](src/main/java/Visao/CadastroProprietario.java)

O [CadastroProprietario.form](src/main/java/Visao/CadastroProprietario.form) guarda os componentes, o layout e os vínculos de eventos gerados pelo NetBeans.


```java
    private void btnPaginaInicialActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.substituir(this, new PagInicial());
    }

    private void btnRestaurantesActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.substituir(this, new PagPedidos());
    }

    private void btnSobreNosActionPerformed(java.awt.event.ActionEvent evt) {
        PagInicial.mostrarSobreNos(this);
    }

    private void PaginaInicialMouseClicked(java.awt.event.MouseEvent evt) {
        // TODO add your handling code here:
    }

    private void bntEmpresaActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void CBXCategoriaActionPerformed(java.awt.event.ActionEvent evt) {
        
        
    }

    private void BTNSalvarProprietarioActionPerformed(java.awt.event.ActionEvent evt) {

        String cnpj = TXTFCnpj.getText();
        String nomeFantasia = TXTFNomeFantasia.getText();
        String razaoSocial = TXTFRazaoSocial.getText();
        String telefone = TXTFTelefone.getText();
        String categoria = (String) CBXCategoria.getSelectedItem();

        habilitarCadastro(false);
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                estabelecimentoControle.incluirEstabelecimento(
                        cnpj, nomeFantasia, razaoSocial, telefone, "", categoria, false);
                return null;
            }

            @Override
            protected void done() {
                try {
                    get();
                    limparTela();
                    JOptionPane.showMessageDialog(rootPane, "Estabelecimento cadastrado com sucesso!");
                } catch (InterruptedException erro) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException erro) {
                    Throwable causa = erro.getCause();
                    if (causa instanceof IllegalArgumentException) {
                        JOptionPane.showMessageDialog(rootPane, causa.getMessage());
                    } else {
                        logger.log(Level.WARNING, "Falha ao cadastrar estabelecimento", causa);
                        JOptionPane.showMessageDialog(rootPane, "Não foi possível cadastrar o estabelecimento.");
                    }
                } finally {
                    habilitarCadastro(true);
                }
            }
        }.execute();
    }

    private void habilitarCadastro(boolean habilitado) {
        TXTFCnpj.setEnabled(habilitado);
        TXTFRazaoSocial.setEnabled(habilitado);
        TXTFNomeFantasia.setEnabled(habilitado);
        TXTFTelefone.setEnabled(habilitado);
        CBXCategoria.setEnabled(habilitado);
        BTNSalvarProprietario.setEnabled(habilitado);
    }
```

### PagHannaSushi.java

Cada Comprar agora encaminha um produto diferente para o mesmo método. O método adiciona o produto e abre o carrinho. O botão Carrinho só abre a janela, sem adicionar produto.

[Abrir PagHannaSushi.java](src/main/java/Visao/PagHannaSushi.java)

O [PagHannaSushi.form](src/main/java/Visao/PagHannaSushi.form) guarda os componentes, o layout e os vínculos de eventos gerados pelo NetBeans.


```java
    private void btnPaginaInicialActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.substituir(this, new PagInicial());
    }

    private void btnRestaurantesActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.substituir(this, new PagPedidos());
    }

    private void btnSobreNosActionPerformed(java.awt.event.ActionEvent evt) {
        PagInicial.mostrarSobreNos(this);
    }

    private void btnEmpresaActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new CadastroProprietario());
    }

    private void btnClienteActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new PagLogin());
    }

    private void btnCarrinhoActionPerformed(java.awt.event.ActionEvent evt) {
        abrirCarrinho();
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        adicionarAoCarrinho(Produto.COMBINADO);
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        adicionarAoCarrinho(Produto.HOT_ROLL);
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        adicionarAoCarrinho(Produto.TEMAKI);
    }

    private void adicionarAoCarrinho(Produto produto) {
        carrinho.adicionar(produto);
        abrirCarrinho();
    }

    private void abrirCarrinho() {
        PagCarrinho.abrir(this, carrinho);
    }
```

### TelaLoja.java

Cardápio da Pizzaria Saturno. Os três botões de compra usam o carrinho da pizzaria. Os atalhos do topo levam para início, restaurantes, cadastro e login ou abrem o diálogo Sobre Nós.

[Abrir TelaLoja.java](src/main/java/Visao/TelaLoja.java)

O [TelaLoja.form](src/main/java/Visao/TelaLoja.form) guarda os componentes, o layout e os vínculos de eventos gerados pelo NetBeans.


```java
    private void btnPaginaInicialActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.substituir(this, new PagInicial());
    }

    private void btnRestaurantesActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.substituir(this, new PagPedidos());
    }

    private void btnSobreNosActionPerformed(java.awt.event.ActionEvent evt) {
        PagInicial.mostrarSobreNos(this);
    }

    private void bntClienteActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new PagLogin());
    }

    private void bntEmpresa1ActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new CadastroProprietario());
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        comprar(Produto.CALABRESA);
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        comprar(Produto.PORTUGUESA);
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        comprar(Produto.STROGONOFF);
    }

    private void comprar(Produto produto) {
        carrinho.adicionar(produto);
        PagCarrinho.abrir(this, carrinho);
    }
```

### PagCarrinho.java

Os botões de quantidade atuam sobre a linha selecionada. Finalizar pede confirmação, grava o pedido e atualiza a lista. Continuar comprando volta à loja. `atualizarBotoes` desativa ações quando não há item selecionado ou quando a tabela está vazia.

[Abrir PagCarrinho.java](src/main/java/Visao/PagCarrinho.java)

O [PagCarrinho.form](src/main/java/Visao/PagCarrinho.form) guarda os componentes, o layout e os vínculos de eventos gerados pelo NetBeans.


```java
    private void btnPaginaInicialActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.substituir(this, new PagInicial());
    }

    private void btnRestaurantesActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.substituir(this, new PagPedidos());
    }

    private void btnSobreNosActionPerformed(java.awt.event.ActionEvent evt) {
        PagInicial.mostrarSobreNos(this);
    }

    private void btnEmpresaActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new CadastroProprietario());
    }

    private void btnClienteActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.abrirComRetorno(this, new PagLogin());
    }

    private void aumentarActionPerformed(java.awt.event.ActionEvent evt) {
        int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            controle.adicionar(itensExibidos.get(linha).getProduto());
            atualizarCarrinho(linha);
        }
    }

    private void diminuirActionPerformed(java.awt.event.ActionEvent evt) {
        int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            controle.diminuir(itensExibidos.get(linha).getProduto());
            atualizarCarrinho(linha);
        }
    }

    private void removerActionPerformed(java.awt.event.ActionEvent evt) {
        int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            controle.remover(itensExibidos.get(linha).getProduto());
            atualizarCarrinho(linha);
        }
    }

    private void continuarActionPerformed(java.awt.event.ActionEvent evt) {
        Navegacao.voltar(this);
    }

    private void finalizarActionPerformed(java.awt.event.ActionEvent evt) {
        int resposta = JOptionPane.showConfirmDialog(this,
                "Confirmar o pedido de " + formatar(controle.getTotal()) + "?",
                "Finalizar pedido", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION) {
            try {
                Pedido pedido = controle.finalizar();
                atualizarCarrinho(0);
                JOptionPane.showMessageDialog(this, "Pedido nº " + pedido.getId()
                        + " recebido. Total: " + formatar(pedido.getTotal()));
            } catch (SQLException erro) {
                Logger.getLogger(PagCarrinho.class.getName()).log(Level.WARNING, "Falha ao gravar pedido", erro);
                JOptionPane.showMessageDialog(this, "Não foi possível salvar o pedido. Os itens continuam no carrinho.");
            }
        }
    }

    private void atualizarBotoes() {
        boolean selecionado = tabela.getSelectedRow() >= 0;
        aumentar.setEnabled(selecionado);
        diminuir.setEnabled(selecionado);
        remover.setEnabled(selecionado);
        finalizar.setEnabled(modeloTabela.getRowCount() > 0);
    }
```

### Navegacao.java

Centraliza a troca de janelas. `substituir` fecha a tela atual e as anteriores guardadas. `abrirComRetorno` esconde a tela atual e salva a referência para reaparecer. `voltar` encerra a tela atual e mostra a anterior.

[Abrir Navegacao.java](src/main/java/Visao/Navegacao.java)


```java
package Visao;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;

final class Navegacao {

    private static final String ORIGEM = "navegacao.origem";

    private Navegacao() {
    }

    static void substituir(JFrame origem, JFrame destino) {
        while (origem != null) {
            JFrame anterior = origemDe(origem);
            origem.dispose();
            origem = anterior;
        }
        destino.setVisible(true);
    }

    static void abrirComRetorno(JFrame origem, JFrame destino) {
        destino.getRootPane().putClientProperty(ORIGEM, origem);
        destino.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        destino.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent evento) {
                voltar(destino);
            }
        });
        origem.setVisible(false);
        destino.setVisible(true);
    }

    static void voltar(JFrame atual) {
        JFrame origem = origemDe(atual);
        atual.dispose();
        if (origem != null) {
            origem.setVisible(true);
        }
    }

    private static JFrame origemDe(JFrame janela) {
        return (JFrame) janela.getRootPane().getClientProperty(ORIGEM);
    }
}
```

### EstiloRanGO.java

Aplica o estilo visual compartilhado. `TipoBotao` relaciona o papel do botão à sua cor. `botao` configura o componente e usa uma pintura própria quando o tema Nimbus está ativo. O arquivo também reúne métodos para campos e formulários.

[Abrir EstiloRanGO.java](src/main/java/Visao/EstiloRanGO.java)


```java
    enum TipoBotao {
        EMPRESA(new Color(0x0066CC), Color.WHITE),
        PRINCIPAL(new Color(0x009900), Color.BLACK),
        CARRINHO(AMARELO, VERDE),
        SECUNDARIO(Color.WHITE, VERDE),
        REMOVER(ERRO, Color.WHITE),
        NAVEGACAO(VERDE, Color.WHITE);

        private final Color fundo;
        private final Color texto;

        TipoBotao(Color fundo, Color texto) {
            this.fundo = fundo;
            this.texto = texto;
        }
    }

    static void usarNimbus(Logger logger) {
        try {
            UIManager.setLookAndFeel(NimbusLookAndFeel.class.getName());
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException erro) {
            logger.log(Level.SEVERE, "Não foi possível iniciar o Nimbus.", erro);
        }
    }

    static void botao(JButton botao, TipoBotao tipo) {
        boolean navegacao = tipo == TipoBotao.NAVEGACAO;
        botao.setBackground(tipo.fundo);
        botao.setForeground(tipo.texto);
        botao.setMargin(new Insets(4, 8, 4, 8));
        if (UIManager.getLookAndFeel() instanceof NimbusLookAndFeel) {
            aplicarPinturaNimbus(botao, tipo);
            return;
        }
        botao.setContentAreaFilled(!navegacao);
        botao.setOpaque(false);
        if (tipo == TipoBotao.SECUNDARIO) {
            botao.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(VERDE),
                    BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        }
    }

    private static void aplicarPinturaNimbus(JButton botao, TipoBotao tipo) {
        boolean navegacao = tipo == TipoBotao.NAVEGACAO;
        Color fundoInativo = new Color(0xE4E9E3);
        Color textoInativo = new Color(0x4D5B4F);
        Painter<JComponent> pintura = (g, componente, largura, altura) -> {
            boolean habilitado = componente.isEnabled();
            if (!navegacao) {
                g.setColor(habilitado ? tipo.fundo : fundoInativo);
                g.fillRoundRect(0, 0, largura, altura, 8, 8);
            }
            if (tipo == TipoBotao.SECUNDARIO || botao.getModel().isRollover() || botao.hasFocus()) {
                g.setColor(habilitado ? tipo.texto : textoInativo);
                g.drawRoundRect(1, 1, largura - 3, altura - 3, 7, 7);
            }
            if (botao.hasFocus() || botao.getModel().isPressed()) {
                g.setColor(tipo.texto);
                g.drawRoundRect(3, 3, largura - 7, altura - 7, 5, 5);
            }
        };

        UIDefaults ajustes = new UIDefaults();
        // Troca a pintura dos estados do Nimbus, incluindo foco e botão pressionado.
        for (Object chave : UIManager.getLookAndFeelDefaults().keySet()) {
            String nome = chave.toString();
            if (nome.startsWith("Button[") && nome.endsWith(".backgroundPainter")) {
                ajustes.put(nome, pintura);
            }
        }
        ajustes.put("Button[Disabled].textForeground", textoInativo);
        botao.putClientProperty("Nimbus.Overrides", ajustes);
        botao.setContentAreaFilled(true);
        botao.setOpaque(false);
    }
```

## Controle — O que acontece depois do clique

### AtivarSenhaCliente.java

Comando auxiliar para quem já tinha conta antes do login com senha. Lê a senha no terminal e executa a atualização apenas se `senha_hash IS NULL`. A operação reutiliza a conta e o ID existentes.

[Abrir AtivarSenhaCliente.java](src/main/java/Controle/AtivarSenhaCliente.java)


```java
package Controle;

import Persistencia.conexaoBD;
import java.io.Console;
import java.util.Arrays;

/** Comando local para ativar a senha de um cadastro anterior ao login com senha. */
public class AtivarSenhaCliente {

    public static void main(String[] args) throws Exception {
        Console console = System.console();
        if (console == null) {
            System.out.println("Execute este comando em um terminal.");
            return;
        }

        String email = console.readLine("E-mail do cadastro existente: ");
        if (email == null) {
            return;
        }
        char[] senha = console.readPassword("Nova senha do cliente: ");
        if (senha == null) {
            return;
        }

        try {
            if (senha.length == 0) {
                System.out.println("Informe uma senha.");
                return;
            }

            String sql = "UPDATE usuario SET senha_hash = ? WHERE LOWER(TRIM(email)) = LOWER(?) AND senha_hash IS NULL";
            try (var conexao = conexaoBD.getConexao(); var comando = conexao.prepareStatement(sql)) {
                comando.setString(1, Senha.proteger(senha));
                comando.setString(2, email.trim());
                if (comando.executeUpdate() == 1) {
                    System.out.println("Senha ativada. O cliente já pode entrar.");
                } else {
                    System.out.println("Nenhum cadastro sem senha foi encontrado para esse e-mail.");
                }
            }
        } finally {
            Arrays.fill(senha, '\0');
        }
    }
}
```

### CarrinhoControle.java

Mantém um carrinho em memória por loja demonstrada. Os métodos de quantidade chamam o modelo. `finalizar` monta o pedido, chama o DAO e esvazia o carrinho depois que a gravação retorna com sucesso.

[Abrir CarrinhoControle.java](src/main/java/Controle/CarrinhoControle.java)


```java
package Controle;

import Model.Carrinho;
import Model.Carrinho.Item;
import Model.Carrinho.Produto;
import Model.Pedido;
import Persistencia.PedidoDAO;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.List;

public final class CarrinhoControle {

    private static final CarrinhoControle HANNA_SUSHI = new CarrinhoControle("Hanna Sushi");
    private static final CarrinhoControle PIZZARIA_SATURNO = new CarrinhoControle("Pizzaria Saturno");
    private final String loja;
    private final Carrinho carrinho = new Carrinho();

    private CarrinhoControle(String loja) {
        this.loja = loja;
    }

    public static CarrinhoControle hannaSushi() {
        return HANNA_SUSHI;
    }

    public static CarrinhoControle pizzariaSaturno() {
        return PIZZARIA_SATURNO;
    }

    public String getLoja() {
        return loja;
    }

    public void adicionar(Produto produto) {
        carrinho.adicionar(produto);
    }

    public void diminuir(Produto produto) {
        carrinho.diminuir(produto);
    }

    public void remover(Produto produto) {
        carrinho.remover(produto);
    }

    public List<Item> getItens() {
        return carrinho.getItens();
    }

    public BigDecimal getTotal() {
        return carrinho.getTotal();
    }

    public Pedido finalizar() throws SQLException {
        List<Item> itens = carrinho.getItens();
        if (itens.isEmpty()) {
            throw new IllegalStateException("O carrinho está vazio.");
        }
        BigDecimal total = carrinho.getTotal();
        long id = new PedidoDAO().incluir(new Pedido(0, loja, total, itens));
        carrinho.finalizar();
        return new Pedido(id, loja, total, itens);
    }
}
```

### EstabelecimentoControle.java

Confere os campos do cadastro, converte a categoria e cria o objeto `Estabelecimento` para o DAO gravar. O valor zero passado ao construtor é provisório. O banco gera o ID persistido.

[Abrir EstabelecimentoControle.java](src/main/java/Controle/EstabelecimentoControle.java)


```java
package Controle;

import Model.CategoriaEstabelecimento;
import Persistencia.IEstabelecimentoCRUD;
import Model.Estabelecimento;

public class EstabelecimentoControle {

    private final IEstabelecimentoCRUD estabelecimentoCRUD;

    public EstabelecimentoControle(IEstabelecimentoCRUD estabelecimentoCRUD) {this.estabelecimentoCRUD = estabelecimentoCRUD;}

    public void incluirEstabelecimento (String cnpj, String nomeFantasia, String razaoSocial, String telefone, String descricao, String categoria, boolean aberto) throws Exception {

        validarEstabelecimento (cnpj, nomeFantasia, razaoSocial, telefone, descricao, categoria, aberto);

        estabelecimentoCRUD.incluir(new Estabelecimento(0, nomeFantasia.trim(), razaoSocial.trim(), telefone.trim(), descricao == null ? "" : descricao.trim(), aberto, CategoriaEstabelecimento.valueOf(categoria.trim()), cnpj.trim()));
    }

    public void validarEstabelecimento (String cnpj, String nomeFantasia, String razaoSocial, String telefone, String descricao, String categoria, boolean aberto) {

        if (cnpj == null || cnpj.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o cnpj.");
        }
        if (nomeFantasia == null || nomeFantasia.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nomeFantasia.");
        }

        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o Telefone.");
        }

        if (razaoSocial == null || razaoSocial.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe a razão social.");
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe a categoria do estabelecimento!");
        }
        try {
            CategoriaEstabelecimento.valueOf(categoria.trim());
        } catch (IllegalArgumentException erro) {
            throw new IllegalArgumentException("Categoria de estabelecimento inválida.", erro);
        }
    }
}
```

### Senha.java

Gera um sal aleatório por senha, calcula o hash com PBKDF2 e guarda os dois em Base64. Para conferir, separa o sal e o hash guardados, calcula outro hash e compara os bytes. Base64 serve para representar bytes em texto.

[Abrir Senha.java](src/main/java/Controle/Senha.java)


```java
package Controle;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

final class Senha {

    private static final int ITERACOES = 600_000;
    private static final SecureRandom ALEATORIO = new SecureRandom();

    private Senha() {
    }

    static String proteger(char[] senha) throws GeneralSecurityException {
        byte[] sal = new byte[16];
        ALEATORIO.nextBytes(sal);
        return Base64.getEncoder().encodeToString(sal) + ":"
                + Base64.getEncoder().encodeToString(calcular(senha, sal));
    }

    static boolean confere(char[] senha, String registro) throws GeneralSecurityException {
        if (registro == null) {
            return false;
        }
        String[] partes = registro.split(":", 2);
        byte[] sal = Base64.getDecoder().decode(partes[0]);
        byte[] esperado = Base64.getDecoder().decode(partes[1]);
        return MessageDigest.isEqual(esperado, calcular(senha, sal));
    }

    private static byte[] calcular(char[] senha, byte[] sal) throws GeneralSecurityException {
        PBEKeySpec dados = new PBEKeySpec(senha, sal, ITERACOES, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(dados).getEncoded();
        } finally {
            dados.clearPassword();
        }
    }
}
```

### UsuarioControle.java

Recebe a interface do DAO no construtor. `cadastrarCliente` valida os dados, cria um objeto `Cliente` e manda salvar a senha protegida. `autenticar` busca o hash pelo e-mail e retorna o resultado da comparação.

[Abrir UsuarioControle.java](src/main/java/Controle/UsuarioControle.java)


```java
package Controle;

import Persistencia.IClienteCRUD;
import Model.Cliente;

public class UsuarioControle {

    private final IClienteCRUD crud;

    public UsuarioControle(IClienteCRUD crud) {
        this.crud = crud;
    }

    public void cadastrarCliente(String nome, String cpf, String email, String telefone, char[] senha) throws Exception {
        validarCliente(nome, cpf, email, telefone);
        if (senha.length == 0) {
            throw new IllegalArgumentException("Informe uma senha.");
        }
        Cliente cliente = new Cliente(0, cpf.trim(), nome.trim(), email.trim(), telefone.trim());
        crud.incluir(cliente, Senha.proteger(senha));
    }

    public boolean autenticar(String email, char[] senha) throws Exception {
        return Senha.confere(senha, crud.buscarSenhaHash(email.trim()));
    }

    private void validarCliente(String nome, String cpf, String email, String telefone) {

        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o cpf.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome.");
        }

        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o Telefone.");
        }

        validarEmail(email);
    }

    private void validarEmail(String email) {
        String endereco = email == null ? "" : email.trim();
        int arroba = endereco.indexOf('@');
        if (arroba <= 0 || arroba != endereco.lastIndexOf('@') || arroba == endereco.length() - 1
                || endereco.contains(" ")) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }
    }
}
```

## Model — Dados e regras do domínio

### Carrinho.java

Define os produtos de demonstração, representa cada item com produto e quantidade e guarda as quantidades em um `LinkedHashMap`. Adicionar aumenta a quantidade, diminuir pode remover o item e `getTotal` soma preço × quantidade com `BigDecimal`. `finalizar` limpa o carrinho em memória.

[Abrir Carrinho.java](src/main/java/Model/Carrinho.java)


```java
package Model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Carrinho {

    public enum Produto {
        COMBINADO("Combinado de sushi · 24 peças", "59.90"),
        HOT_ROLL("Hot roll · 8 peças", "26.90"),
        TEMAKI("Temaki de salmão · 1 unidade", "31.90"),
        CALABRESA("Pizza Calabresa Grande · 8 pedaços", "48.90"),
        PORTUGUESA("Pizza Portuguesa Média · 6 pedaços", "44.90"),
        STROGONOFF("Pizza Strogonoff de Frango · 4 pedaços", "40.90");

        private final String nome;
        private final BigDecimal preco;

        Produto(String nome, String preco) {
            this.nome = nome;
            this.preco = new BigDecimal(preco);
        }

        public String getNome() {
            return nome;
        }

        public BigDecimal getPreco() {
            return preco;
        }
    }

    public static class Item {

        private final Produto produto;
        private final int quantidade;

        public Item(Produto produto, int quantidade) {
            this.produto = produto;
            this.quantidade = quantidade;
        }

        public Produto getProduto() {
            return produto;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public BigDecimal getSubtotal() {
            return produto.getPreco().multiply(BigDecimal.valueOf(quantidade));
        }
    }

    private final Map<Produto, Integer> quantidades = new LinkedHashMap<>();

    public void adicionar(Produto produto) {
        int quantidade = quantidades.getOrDefault(produto, 0);
        quantidades.put(produto, quantidade + 1);
    }

    public void diminuir(Produto produto) {
        int quantidade = quantidades.getOrDefault(produto, 0);
        if (quantidade > 1) {
            quantidades.put(produto, quantidade - 1);
        } else {
            remover(produto);
        }
    }

    public void remover(Produto produto) {
        quantidades.remove(produto);
    }

    public List<Item> getItens() {
        List<Item> itens = new ArrayList<>();
        for (Map.Entry<Produto, Integer> entrada : quantidades.entrySet()) {
            itens.add(new Item(entrada.getKey(), entrada.getValue()));
        }
        return itens;
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<Produto, Integer> entrada : quantidades.entrySet()) {
            BigDecimal preco = entrada.getKey().getPreco();
            int quantidade = entrada.getValue();
            total = total.add(preco.multiply(BigDecimal.valueOf(quantidade)));
        }
        return total;
    }

    public BigDecimal finalizar() {
        if (quantidades.isEmpty()) {
            throw new IllegalStateException("O carrinho está vazio.");
        }
        BigDecimal valor = getTotal();
        quantidades.clear();
        return valor;
    }
}
```

### CategoriaEstabelecimento.java

Enum com as categorias aceitas. O controle transforma o texto selecionado em um valor do enum com `valueOf`, e o DAO guarda o nome desse valor.

[Abrir CategoriaEstabelecimento.java](src/main/java/Model/CategoriaEstabelecimento.java)


```java
package Model;

public enum CategoriaEstabelecimento {

            Lanchonete,
            Marmitaria,
            Pizzaria,
            Hamburgueria,
            Doceria,
            Padaria,
            Cafeteria,
            Acaiteria,
            Churrascaria,
            Japonesa,
            FOOD_TRUCK,
            Outro,
}
```

### Cliente.java

Herda de `Usuario`. A chamada `super(...)` preenche os atributos herdados. O campo de endereço existe no objeto e ainda fica fora do cadastro persistido.

[Abrir Cliente.java](src/main/java/Model/Cliente.java)


```java
package Model;

public class Cliente extends Usuario {

    private String endereco;

    public Cliente(long id, String cpf, String nome, String email, String telefone) {
        super(id, cpf, nome, email, telefone);
    }

    public Cliente() {
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
```

### Endereco.java

Agrupa rua, número, bairro, cidade, estado, CEP e complemento. O construtor prepara o objeto com todos os campos. No fluxo atual, o cadastro e o pedido não gravam esse modelo.

[Abrir Endereco.java](src/main/java/Model/Endereco.java)


```java
package Model;

public class Endereco {

    private long id;
    private String rua;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
    private String complemento;
    
    

    public long getId() {
        return id;
    }


    public String getRua() {
        return rua;
    }

    public String getNumero() {
        return numero;
    }

    public String getBairro() {
        return bairro;
    }


    public String getCidade() {
        return cidade;
    }


    public String getEstado() {
        return estado;
    }


    public String getCep() {
        return cep;
    }

    
    public String getComplemento() {
        return complemento;
    }


    public void setId(long id) {
        this.id = id;
    }

 
    public void setRua(String rua) {
        this.rua = rua;
    }


    public void setNumero(String numero) {
        this.numero = numero;
    }


    public void setBairro(String bairro) {
        this.bairro = bairro;
    }


    public void setCidade(String cidade) {
        this.cidade = cidade;
    }


    public void setEstado(String estado) {
        this.estado = estado;
    }


    public void setCep(String cep) {
        this.cep = cep;
    }


    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public Endereco() {
    }

    public Endereco(long id, String rua, String numero, String bairro, String cidade, String estado, String cep, String complemento) {

        this.id = id;
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
        this.complemento = complemento;
    }
    
}
```

### Estabelecimento.java

Representa a empresa cadastrada. Veja como o construtor guarda o CNPJ, o nome, a categoria e o estado de abertura, e como `isAberto` lê o campo booleano.

[Abrir Estabelecimento.java](src/main/java/Model/Estabelecimento.java)


```java
package Model;

public class Estabelecimento {

    private long id;
    private String cnpj;
    private String nomeFantasia;
    private String razaoSocial;
    private String telefone;
    private String descricao;
    private boolean aberto;
    private CategoriaEstabelecimento categoria;

    public long getId() {
        return id;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isAberto() {
        return aberto;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setAberto(boolean aberto) {
        this.aberto = aberto;
    }

    public String getCnpj () {return cnpj;}

    public void setCnpj (String cnpj) {this.cnpj = cnpj;}

    public CategoriaEstabelecimento getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaEstabelecimento categoria) {
        this.categoria = categoria;
    }


    public Estabelecimento (long id, String nomeFantasia, String razaoSocial, String telefone, String descricao, boolean aberto, CategoriaEstabelecimento categoria, String cnpj) {

        this.id = id;
        this.nomeFantasia = nomeFantasia;
        this.razaoSocial = razaoSocial;
        this.telefone = telefone;
        this.descricao = descricao;
        this.aberto = aberto;
        this.categoria = categoria;
        this.cnpj = cnpj;
    }
    
    
    
    
}
```

### Pedido.java

Reúne o ID, a loja, o total e os itens. `List.copyOf` guarda uma cópia imutável da lista recebida. O status inicial é definido no SQL.

[Abrir Pedido.java](src/main/java/Model/Pedido.java)


```java
package Model;

import Model.Carrinho.Item;
import java.math.BigDecimal;
import java.util.List;

public class Pedido {

    private final long id;
    private final String loja;
    private final BigDecimal total;
    private final List<Item> itens;

    public Pedido(long id, String loja, BigDecimal total, List<Item> itens) {
        this.id = id;
        this.loja = loja;
        this.total = total;
        this.itens = List.copyOf(itens);
    }

    public long getId() {
        return id;
    }

    public String getLoja() {
        return loja;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public List<Item> getItens() {
        return itens;
    }
}
```

### Proprietario.java

Estende `Usuario` e, por enquanto, não acrescenta campos nem métodos próprios. A tela de empresa cadastra um `Estabelecimento`. Este arquivo, sozinho, não cria uma conta de comerciante.

[Abrir Proprietario.java](src/main/java/Model/Proprietario.java)


```java
package Model;


public class Proprietario extends Usuario {
    
    
}
```

### Usuario.java

Guarda os dados comuns de uma pessoa cadastrada. Os atributos privados são acessados por getters e setters. O construtor preenche os dados iniciais, e o DAO usa `setId` depois de receber o ID do banco.

[Abrir Usuario.java](src/main/java/Model/Usuario.java)


```java

package Model;


public class Usuario {
    
    private long id; 
    private String cpf, nome, email;
    private String telefone;


    public long getId() { 
        return id;
    }
    
    public void setId (long id) {
        this.id = id;
    }

    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    @Override

        public String toString() {

            return  "Usuario{" + "id_Usuario=" + id + ", nome="
                    + nome + ", telefone = " + telefone + ", email=" + email + "}";
    }
    public Usuario() {
    }
    public Usuario (long id,String cpf, String nome, String email, String telefone) {

        this.id = id;
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;

    }
}
```

## Persistencia — Operações no PostgreSQL

### ClienteDAO.java

Implementa a interface de cliente com comandos SQL parametrizados. `incluir` salva o cadastro e lê `RETURNING id`. `buscarSenhaHash` lê só o campo usado no login. Os outros métodos consultam, atualizam e excluem clientes. Os blocos `try (...)` fecham conexão, comando e resultados.

[Abrir ClienteDAO.java](src/main/java/Persistencia/ClienteDAO.java)


```java
package Persistencia;

import Model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDAO implements IClienteCRUD {

    @Override
    public void incluir(Cliente cliente, String senhaHash) throws Exception {
        String sql = "INSERT INTO Usuario(cpf,nome,email,telefone,senha_hash) VALUES(?,?,?,?,?) RETURNING id";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            preencher(comando, cliente);
            comando.setString(5, senhaHash);
            try (ResultSet resultado = comando.executeQuery()) {
                resultado.next();
                cliente.setId(resultado.getLong("id"));
            }
        } catch (SQLException erro) {
            String estado = erro.getSQLState();
            if (estado != null && estado.startsWith("08")) {
                throw new IllegalArgumentException("Não foi possível conectar ao PostgreSQL. Confira se o serviço está ativo.", erro);
            }
            if ("23505".equals(estado)) {
                throw new IllegalArgumentException("Já existe um cadastro com esse CPF ou e-mail.", erro);
            }
            throw new SQLException("Falha ao salvar o cadastro no banco de dados.", erro);
        }
    }

    @Override
    public String buscarSenhaHash(String email) throws SQLException {
        String sql = "SELECT senha_hash FROM usuario WHERE LOWER(TRIM(email)) = LOWER(?)";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, email);
            try (ResultSet resultado = comando.executeQuery()) {
                return resultado.next() ? resultado.getString(1) : null;
            }
        }
    }

    @Override
    public Cliente buscarPorEmail(String email) throws SQLException {
        String sql = "SELECT id, cpf, nome, email, telefone FROM usuario WHERE LOWER(TRIM(email)) = LOWER(?)";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, email);
            return lerCliente(comando);
        }
    }

    @Override
    public Cliente buscar(long id) throws SQLException {
        String sql = "SELECT id, cpf, nome, email, telefone FROM usuario WHERE id = ?";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setLong(1, id);
            return lerCliente(comando);
        }
    }

    @Override
    public boolean atualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE usuario SET cpf = ?, nome = ?, email = ?, telefone = ? WHERE id = ?";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            preencher(comando, cliente);
            comando.setLong(5, cliente.getId());
            return comando.executeUpdate() == 1;
        }
    }

    @Override
    public boolean excluir(long id) throws SQLException {
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement("DELETE FROM usuario WHERE id = ?")) {
            comando.setLong(1, id);
            return comando.executeUpdate() == 1;
        }
    }

    private void preencher(PreparedStatement comando, Cliente cliente) throws SQLException {
        comando.setString(1, cliente.getCpf());
        comando.setString(2, cliente.getNome());
        comando.setString(3, cliente.getEmail());
        comando.setString(4, cliente.getTelefone());
    }

    private Cliente lerCliente(PreparedStatement comando) throws SQLException {
        try (ResultSet resultado = comando.executeQuery()) {
            if (!resultado.next()) {
                return null;
            }
            return new Cliente(resultado.getLong("id"), resultado.getString("cpf"), resultado.getString("nome"),
                    resultado.getString("email"), resultado.getString("telefone"));
        }
    }
}
```

### EstabelecimentoDAO.java

Implementa as operações do estabelecimento. `preencher` coloca os valores nos pontos de interrogação do SQL. `buscar` lê uma linha e monta um objeto Java, inclusive convertendo a categoria de texto para enum.

[Abrir EstabelecimentoDAO.java](src/main/java/Persistencia/EstabelecimentoDAO.java)


```java
package Persistencia;

import Model.Estabelecimento;
import Model.CategoriaEstabelecimento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class EstabelecimentoDAO implements IEstabelecimentoCRUD {

    @Override
    public void incluir(Estabelecimento estabelecimento) throws Exception {
        String sql = "INSERT INTO Estabelecimento(cnpj,nomeFantasia,razaoSocial,telefone,descricao,categoria,aberto) VALUES(?,?,?,?,?,?,?) RETURNING id";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            preencher(comando, estabelecimento);
            try (ResultSet resultado = comando.executeQuery()) {
                resultado.next();
                estabelecimento.setId(resultado.getLong("id"));
            }
        } catch (SQLException erro) {
            throw new Exception("Falha ao salvar o cadastro no banco de dados.", erro);
        }
    }

    @Override
    public Estabelecimento buscar(long id) throws SQLException {
        String sql = """
                SELECT id, cnpj, nomeFantasia, razaoSocial, telefone, descricao, categoria, aberto
                FROM estabelecimento WHERE id = ?
                """;
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setLong(1, id);
            try (ResultSet resultado = comando.executeQuery()) {
                if (!resultado.next()) {
                    return null;
                }
                return new Estabelecimento(resultado.getLong("id"), resultado.getString("nomeFantasia"),
                        resultado.getString("razaoSocial"), resultado.getString("telefone"),
                        resultado.getString("descricao"), resultado.getBoolean("aberto"),
                        CategoriaEstabelecimento.valueOf(resultado.getString("categoria")), resultado.getString("cnpj"));
            }
        }
    }

    @Override
    public boolean atualizar(Estabelecimento estabelecimento) throws SQLException {
        String sql = """
                UPDATE estabelecimento SET cnpj = ?, nomeFantasia = ?, razaoSocial = ?, telefone = ?,
                    descricao = ?, categoria = ?, aberto = ? WHERE id = ?
                """;
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            preencher(comando, estabelecimento);
            comando.setLong(8, estabelecimento.getId());
            return comando.executeUpdate() == 1;
        }
    }

    @Override
    public boolean excluir(long id) throws SQLException {
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement("DELETE FROM estabelecimento WHERE id = ?")) {
            comando.setLong(1, id);
            return comando.executeUpdate() == 1;
        }
    }

    private void preencher(PreparedStatement comando, Estabelecimento estabelecimento) throws SQLException {
        comando.setString(1, estabelecimento.getCnpj());
        comando.setString(2, estabelecimento.getNomeFantasia());
        comando.setString(3, estabelecimento.getRazaoSocial());
        comando.setString(4, estabelecimento.getTelefone());
        comando.setString(5, estabelecimento.getDescricao());
        comando.setString(6, estabelecimento.getCategoria().name());
        comando.setBoolean(7, estabelecimento.isAberto());
    }
}
```

### IClienteCRUD.java

Interface com as operações do DAO de cliente. Ela diz quais métodos existem e quais dados eles recebem e retornam. `UsuarioControle` usa esse contrato.

[Abrir IClienteCRUD.java](src/main/java/Persistencia/IClienteCRUD.java)


```java
package Persistencia;

import Model.Cliente;

public interface IClienteCRUD {

    void incluir(Cliente cliente, String senhaHash) throws Exception;

    String buscarSenhaHash(String email) throws Exception;

    Cliente buscar(long id) throws Exception;

    Cliente buscarPorEmail(String email) throws Exception;

    boolean atualizar(Cliente cliente) throws Exception;

    boolean excluir(long id) throws Exception;

}
```

### IEstabelecimentoCRUD.java

Contrato de persistência de estabelecimento. CRUD significa cadastrar, consultar, atualizar e excluir.

[Abrir IEstabelecimentoCRUD.java](src/main/java/Persistencia/IEstabelecimentoCRUD.java)


```java
package Persistencia;

import Model.Estabelecimento;

public interface IEstabelecimentoCRUD {

    void incluir(Estabelecimento estabelecimento) throws Exception;

    Estabelecimento buscar(long id) throws Exception;

    boolean atualizar(Estabelecimento estabelecimento) throws Exception;

    boolean excluir(long id) throws Exception;
}
```

### PedidoDAO.java

Grava o pedido e percorre os itens na mesma conexão e transação. Usa o ID gerado para preencher a chave estrangeira de cada item. `commit` confirma o conjunto e `rollback` desfaz a transação em caso de erro SQL.

[Abrir PedidoDAO.java](src/main/java/Persistencia/PedidoDAO.java)


```java
package Persistencia;

import Model.Carrinho.Item;
import Model.Pedido;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PedidoDAO {

    public long incluir(Pedido pedido) throws SQLException {
        String sqlPedido = "INSERT INTO pedido(loja, total) VALUES (?, ?) RETURNING id";
        String sqlItem = "INSERT INTO item_pedido(pedido_id, produto, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";

        try (Connection conexao = conexaoBD.getConexao()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement comandoPedido = conexao.prepareStatement(sqlPedido);
                 PreparedStatement comandoItem = conexao.prepareStatement(sqlItem)) {
                comandoPedido.setString(1, pedido.getLoja());
                comandoPedido.setBigDecimal(2, pedido.getTotal());

                long id;
                try (ResultSet resultado = comandoPedido.executeQuery()) {
                    resultado.next();
                    id = resultado.getLong("id");
                }

                for (Item item : pedido.getItens()) {
                    comandoItem.setLong(1, id);
                    comandoItem.setString(2, item.getProduto().getNome());
                    comandoItem.setInt(3, item.getQuantidade());
                    comandoItem.setBigDecimal(4, item.getProduto().getPreco());
                    comandoItem.executeUpdate();
                }

                conexao.commit();
                return id;
            } catch (SQLException erro) {
                conexao.rollback();
                throw erro;
            }
        }
    }
}
```

### conexaoBD.java

Abre a conexão JDBC. Lê endereço, usuário e senha da configuração do ambiente, com valores locais no arquivo original. No trecho abaixo, os valores locais estão ocultos. `DriverManager.getConnection` devolve a conexão usada pelos DAOs.

[Abrir conexaoBD.java](src/main/java/Persistencia/conexaoBD.java)


```java
package Persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexaoBD {

    private conexaoBD() {}

    public static Connection getConexao() throws SQLException {
        String url = System.getenv().getOrDefault("RANGO_DB_URL", "<valor local oculto>");
        String user = System.getenv().getOrDefault("RANGO_DB_USER", "<valor local oculto>");
        String password = System.getenv().getOrDefault("RANGO_DB_PASSWORD", "<valor local oculto>");
        return DriverManager.getConnection(url, user, password);
    }
}
```

## components — Componentes gráficos

### BotaoArredondado.java

Componente Swing que estende `JButton` e desenha fundo e borda arredondados. `setCor` e `setRaio` permitem configurar a aparência. O clique continua sendo um evento de botão Swing.

[Abrir BotaoArredondado.java](src/main/java/components/BotaoArredondado.java)


```java
package components;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JButton;

/** Botão de cantos arredondados com borda escura (chips de serviço e botão principal). */
public class BotaoArredondado extends JButton {

    private Color cor = Tema.ROXO_BOTAO;
    private int raio = 12;

    public BotaoArredondado() {
        setFont(Tema.fonte(true, 11));
        setForeground(Tema.TEXTO);
        setMargin(new java.awt.Insets(0, 0, 0, 0));
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public Color getCor() {
        return cor;
    }

    public void setCor(Color cor) {
        this.cor = cor;
        repaint();
    }

    public int getRaio() {
        return raio;
    }

    public void setRaio(int raio) {
        this.raio = raio;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar(g);
        int w = getWidth() - 1, h = getHeight() - 1;
        g2.setColor(getModel().isPressed() ? cor.darker() : cor);
        g2.fill(new RoundRectangle2D.Double(0, 0, w, h, raio, raio));
        g2.setColor(Tema.BORDA);
        g2.draw(new RoundRectangle2D.Double(0.5, 0.5, w - 1, h - 1, raio, raio));
        if (isFocusOwner()) { // foco visível (acessibilidade)
            g2.setColor(Tema.ROXO_ICONE);
            g2.draw(new RoundRectangle2D.Double(2.5, 2.5, w - 5, h - 5, raio - 3, raio - 3));
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
```

### Cartao.java

Painel visual com fundo arredondado e sombra. `paintComponent` desenha o cartão, e as propriedades de cor e raio controlam sua aparência.

[Abrir Cartao.java](src/main/java/components/Cartao.java)


```java
package components;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JPanel;

/** Painel de cantos arredondados com sombra suave, usado nos cards. */
public class Cartao extends JPanel {

    private Color cor = Tema.CARTAO;
    private int raio = 12;

    public Cartao() {
        setOpaque(false);
        setLayout(null);
    }

    public Color getCor() {
        return cor;
    }

    public void setCor(Color cor) {
        this.cor = cor;
        repaint();
    }

    public int getRaio() {
        return raio;
    }

    public void setRaio(int raio) {
        this.raio = raio;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar(g);
        int w = getWidth() - 3, h = getHeight() - 3;
        for (int i = 3; i >= 1; i--) { // sombra
            g2.setColor(new Color(40, 20, 70, 14));
            g2.fill(new RoundRectangle2D.Double(i - 1, i, w, h, raio, raio));
        }
        g2.setColor(cor);
        g2.fill(new RoundRectangle2D.Double(0, 0, w, h, raio, raio));
        g2.dispose();
    }
}
```

### Estrelas.java

Desenha uma representação gráfica da nota. `setNota` altera a nota exibida, e `setTamanho` ajusta o desenho. O componente recebe a nota pronta.

[Abrir Estrelas.java](src/main/java/components/Estrelas.java)


```java
package components;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

/** Nota em estrelas amarelas (suporta meia estrela). */
public class Estrelas extends JPanel {

    private double nota = 4.5;
    private int tamanho = 11;

    public Estrelas() {
        setOpaque(false);
        atualizar();
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
        atualizar();
    }

    public int getTamanho() {
        return tamanho;
    }

    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
        atualizar();
    }

    private void atualizar() {
        setPreferredSize(new Dimension(5 * tamanho + 4 * 2, tamanho));
        getAccessibleContext().setAccessibleName("Nota " + nota + " de 5");
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar(g);
        for (int i = 0; i < 5; i++) {
            double preenchido = Math.max(0, Math.min(1, nota - i));
            Graphics2D s = (Graphics2D) g2.create();
            s.translate(i * (tamanho + 2), 0);
            s.setColor(new java.awt.Color(0xE9E5EF));
            s.fill(estrela(tamanho));
            s.clipRect(0, 0, (int) Math.round(tamanho * preenchido), tamanho);
            s.setColor(Tema.ESTRELA);
            s.fill(estrela(tamanho));
            s.dispose();
        }
        g2.dispose();
    }

    private static Path2D estrela(double t) {
        Path2D.Double p = new Path2D.Double();
        double cx = t / 2, cy = t / 2 + t * 0.04, re = t / 2, ri = re * 0.5;
        for (int i = 0; i < 10; i++) {
            double ang = -Math.PI / 2 + i * Math.PI / 5, r = i % 2 == 0 ? re : ri;
            double x = cx + r * Math.cos(ang), y = cy + r * Math.sin(ang);
            if (i == 0) p.moveTo(x, y); else p.lineTo(x, y);
        }
        p.closePath();
        return p;
    }
}
```

### Foto.java

Carrega ou recebe uma imagem para desenhar em um painel e pode usar cantos arredondados. O caso de imagem ausente é tratado no desenho.

[Abrir Foto.java](src/main/java/components/Foto.java)


```java
package components;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

/**
 * Fotografia de /imagens com cantos arredondados (raio negativo = círculo).
 */
public class Foto extends JPanel {

    private String imagem = "";
    private Image figura;
    private int raio = 10;

    public Foto() {
        setOpaque(false);
        getAccessibleContext().setAccessibleName("Foto do estabelecimento");
    }

    public String getImagem() {
        return imagem;
    }

    /**
     * Nome do arquivo dentro de src/main/resources/imagens.
     */
    public void setImagem(String imagem) {
        this.imagem = imagem == null ? "" : imagem;
        figura = null;
        if (!this.imagem.isEmpty()) {
            try (var in = Foto.class.getResourceAsStream("/imagens/" + imagem)) {
                figura = ImageIO.read(in);
            } catch (IOException | IllegalArgumentException e) {
                System.err.println("Imagem não encontrada: " + imagem);
            }
        }
        repaint();
    }
    // Receber uma fotografia selecionada pelo usuário

    public void setFigura(Image figura) {
        this.imagem = "";
        this.figura = figura;
        repaint();
    }

    public int getRaio() {
        return raio;
    }

    public void setRaio(int raio) {
        this.raio = raio;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar(g);
        int w = getWidth(), h = getHeight();
        if (raio >= 0) { // sombra leve
            g2.setColor(new Color(40, 20, 70, 25));
            g2.fill(new RoundRectangle2D.Double(1, 2, w - 2, h - 2, raio, raio));
        }
        g2.clip(raio < 0 ? new Ellipse2D.Double(0, 0, w, h) : new RoundRectangle2D.Double(0, 0, w - 2, h - 2, raio, raio));
        if (figura != null) {
            g2.drawImage(figura, 0, 0, raio < 0 ? w : w - 2, raio < 0 ? h : h - 2, null);
        }
        g2.dispose();
    }
}
```

### Icone.java

Desenha ícones no Swing a partir do texto informado em `setTipo`. O `switch` escolhe a forma de localização, telefone ou relógio.

[Abrir Icone.java](src/main/java/components/Icone.java)


```java
package components;

import java.awt.BasicStroke;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

/** Ícones roxos desenhados em código. Valores de {@code tipo}: "local", "telefone" ou "relogio". */
public class Icone extends JPanel {

    private String tipo = "local";

    public Icone() {
        setOpaque(false);
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
        getAccessibleContext().setAccessibleName(tipo);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar(g);
        double s = Math.min(getWidth(), getHeight());
        g2.setColor(Tema.ROXO_ICONE);
        switch (tipo) {
            case "local" -> {
                Path2D.Double gota = new Path2D.Double();
                gota.moveTo(s / 2, s);
                gota.curveTo(s * 0.05, s * 0.55, s * 0.1, 0, s / 2, 0);
                gota.curveTo(s * 0.9, 0, s * 0.95, s * 0.55, s / 2, s);
                g2.fill(gota);
                g2.setColor(Tema.CARTAO);
                g2.fill(new Ellipse2D.Double(s * 0.34, s * 0.25, s * 0.32, s * 0.32));
            }
            case "telefone" -> {
                g2.setStroke(new BasicStroke((float) (s * 0.34), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                Path2D.Double fone = new Path2D.Double();
                fone.moveTo(s * 0.22, s * 0.25);
                fone.curveTo(s * 0.2, s * 0.65, s * 0.4, s * 0.85, s * 0.78, s * 0.8);
                g2.draw(fone);
            }
            case "relogio" -> {
                g2.fill(new Ellipse2D.Double(0, 0, s, s));
                g2.setColor(java.awt.Color.WHITE);
                g2.setStroke(new BasicStroke((float) (s * 0.1), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawLine((int) (s / 2), (int) (s * 0.22), (int) (s / 2), (int) (s / 2));
                g2.drawLine((int) (s / 2), (int) (s / 2), (int) (s * 0.72), (int) (s * 0.62));
            }
            default -> { }
        }
        g2.dispose();
    }
}
```

### Linha.java

Painel separador que pinta uma linha horizontal de um pixel.

[Abrir Linha.java](src/main/java/components/Linha.java)


```java
package components;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

/** Divisor horizontal fino. */
public class Linha extends JPanel {

    public Linha() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(new Color(0xB9B6C4));
        g.fillRect(0, 0, getWidth(), 1);
    }
}
```

### PainelFundo.java

Pinta o fundo e suas formas decorativas. Os métodos trabalham com coordenadas e caminhos gráficos do Java.

[Abrir PainelFundo.java](src/main/java/components/PainelFundo.java)


```java
package components;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

/** Fundo da tela: cor clara com manchas roxas orgânicas nos cantos. */
public class PainelFundo extends JPanel {

    // Coordenadas no espaço da tela de referência (501 x 721).
    private static final double[][][] MANCHAS = {
        // topo-esquerda (o primeiro ponto é o início; os demais são suavizados)
        {{0, 0}, {33, 0}, {38, 14}, {58, 41}, {83, 29}, {133, 39}, {183, 51}, {193, 64}, {148, 94}, {108, 129}, {53, 149}, {13, 179}, {0, 204}, {0, 0}},
        // direita-meio
        {{501, 255}, {440, 245}, {395, 275}, {375, 330}, {372, 390}, {400, 450}, {445, 480}, {501, 440}, {501, 255}},
        // baixo-esquerda
        {{0, 560}, {40, 555}, {95, 560}, {120, 600}, {115, 650}, {95, 690}, {60, 721}, {0, 721}, {0, 560}},
        // baixo-direita
        {{501, 565}, {440, 560}, {380, 580}, {355, 640}, {365, 700}, {390, 721}, {501, 721}, {501, 565}},
    };

    public PainelFundo() {
        setLayout(null);
        setOpaque(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar(g);
        g2.setColor(Tema.FUNDO);
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.setColor(new Color(Tema.ROXO_MANCHA.getRed(), Tema.ROXO_MANCHA.getGreen(), Tema.ROXO_MANCHA.getBlue(), 200));
        for (double[][] p : MANCHAS) {
            g2.fill(caminho(p));
        }
        g2.dispose();
    }

    private static Path2D caminho(double[][] p) {
        Path2D.Double path = new Path2D.Double();
        path.moveTo(p[0][0], p[0][1]);
        // pontos suavizados: curva quadrática passando por cada ponto médio
        for (int i = 1; i < p.length - 1; i++) {
            double mx = (p[i][0] + p[i + 1][0]) / 2, my = (p[i][1] + p[i + 1][1]) / 2;
            path.quadTo(p[i][0], p[i][1], mx, my);
        }
        path.closePath();
        return path;
    }
}
```

### Ponto.java

Pinta um pequeno círculo com a cor configurada. Alterar a cor pede uma nova pintura com `repaint`.

[Abrir Ponto.java](src/main/java/components/Ponto.java)


```java
package components;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import javax.swing.JPanel;

/** Bolinha colorida (indicador "Aberto Agora"). */
public class Ponto extends JPanel {

    private Color cor = Tema.VERDE;

    public Ponto() {
        setOpaque(false);
    }

    public Color getCor() {
        return cor;
    }

    public void setCor(Color cor) {
        this.cor = cor;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar(g);
        g2.setColor(cor);
        g2.fill(new Ellipse2D.Double(0, 0, getWidth() - 1, getHeight() - 1));
        g2.dispose();
    }
}
```

### Tema.java

Reúne cores e configurações gráficas usadas pelos componentes personalizados. `fonte` seleciona o estilo de texto e `suavizar` ajusta o desenho.

[Abrir Tema.java](src/main/java/components/Tema.java)


```java
package components;

import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.RenderingHints;
import java.awt.Graphics2D;
import java.util.Arrays;

/** Guia visual da aplicação: cores e fontes usadas pelos componentes da tela. */
public final class Tema {

    public static final Color FUNDO = new Color(0xF2F1F7);
    public static final Color ROXO_MANCHA = new Color(0xB79BDB);
    public static final Color ROXO_BOTAO = new Color(0xC3A8DC);
    public static final Color ROXO_ICONE = new Color(0x9B6FCB);
    public static final Color CARTAO = new Color(0xDEDDE8);
    public static final Color CHIP = new Color(0xFCFAF7);
    public static final Color TEXTO = new Color(0x1F1530);
    public static final Color BORDA = new Color(0x3A2F4D);
    public static final Color ESTRELA = new Color(0xF8BE1C);
    public static final Color VERDE = new Color(0x3DB38F);

    private static final String FAMILIA = escolherFamilia();

    private Tema() {
    }

    /** Poppins (fonte do protótipo) se instalada; senão a sem serifa mais próxima disponível. */
    private static String escolherFamilia() {
        String[] instaladas = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
        var lista = Arrays.asList(instaladas);
        for (String f : new String[] {"Poppins", "Noto Sans", "Segoe UI"}) {
            if (lista.contains(f)) {
                return f;
            }
        }
        return Font.SANS_SERIF;
    }

    public static Font fonte(boolean negrito, float tamanho) {
        return new Font(FAMILIA, negrito ? Font.BOLD : Font.PLAIN, 1).deriveFont(tamanho);
    }

    public static Graphics2D suavizar(java.awt.Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        return g2;
    }
}
```

## Banco e arquivos de apoio

### esquema.sql

Cria o banco lógico do aplicativo dentro da conexão selecionada. `IDENTITY` gera IDs, `PRIMARY KEY` identifica cada linha, `UNIQUE` impede duplicatas e `REFERENCES` liga os itens ao pedido. O pedido recebe o status inicial `Recebido`.

[Abrir esquema.sql](src/main/resources/Model/esquema.sql)


```sql
-- Execute em um banco PostgreSQL novo para o RanGO.
BEGIN;

CREATE TABLE usuario (
    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    cpf VARCHAR(20) NOT NULL UNIQUE,
    nome TEXT NOT NULL,
    email TEXT NOT NULL,
    telefone VARCHAR(30) NOT NULL,
    senha_hash TEXT
);

CREATE UNIQUE INDEX usuario_email_unico ON usuario (LOWER(TRIM(email)));

CREATE TABLE estabelecimento (
    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    cnpj VARCHAR(25) NOT NULL UNIQUE,
    nomeFantasia TEXT NOT NULL,
    razaoSocial TEXT NOT NULL,
    telefone VARCHAR(30) NOT NULL,
    descricao TEXT NOT NULL DEFAULT '',
    categoria TEXT NOT NULL,
    aberto BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE pedido (
    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    loja TEXT NOT NULL,
    total NUMERIC(12, 2) NOT NULL CHECK (total >= 0),
    status TEXT NOT NULL DEFAULT 'Recebido'
        CHECK (status IN ('Recebido', 'Em preparo', 'Entregue')),
    criado_em TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE item_pedido (
    pedido_id BIGINT NOT NULL REFERENCES pedido(id) ON DELETE CASCADE,
    produto TEXT NOT NULL,
    quantidade INTEGER NOT NULL CHECK (quantidade > 0),
    preco_unitario NUMERIC(12, 2) NOT NULL CHECK (preco_unitario >= 0),
    PRIMARY KEY (pedido_id, produto)
);

COMMIT;
```

### 001_senha_cliente.sql

Adiciona a coluna de hash ao banco que já existia. `IF NOT EXISTS` permite executar a mesma migração mesmo se a coluna já tiver sido criada.

[Abrir 001_senha_cliente.sql](src/main/resources/Model/001_senha_cliente.sql)


```sql
ALTER TABLE usuario ADD COLUMN IF NOT EXISTS senha_hash TEXT;
```

### pom.xml

Configura o Maven, indica Java 25, inclui o driver do PostgreSQL e aponta `Visao.PagInicial` como classe de entrada.

[Abrir pom.xml](pom.xml)


```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <groupId>fatesg</groupId>
    <artifactId>ProjetoIntegrador</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>jar</packaging>
    <properties>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <maven.compiler.release>25</maven.compiler.release>
        <exec.mainClass>Visao.PagInicial</exec.mainClass>
    </properties>
    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.15.0</version>
            </plugin>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-surefire-plugin</artifactId>
                <version>3.5.4</version>
            </plugin>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-jar-plugin</artifactId>
                <version>3.5.0</version>
            </plugin>
        </plugins>
    </build>
    <dependencies>
        <dependency>
            <groupId>org.postgresql</groupId>
            <artifactId>postgresql</artifactId>
            <version>42.7.4</version>
        </dependency>
    </dependencies>
</project>
```

### Rango_MER.brM3

Arquivo de modelagem feito no brModelo. Abra nele o desenho conceitual das entidades e confira em `esquema.sql` as tabelas que o aplicativo usa.

[Abrir Rango_MER.brM3](Rango_MER.brM3)

### README.md

Descreve o escopo do RanGO e como configurar o banco, inclusive a ativação de senha para contas antigas.

[Abrir README.md](README.md)

### CHANGELOG.md

Registra as mudanças e as verificações feitas no projeto por data.

[Abrir CHANGELOG.md](CHANGELOG.md)

### AGENTS.md

Explica como registrar alterações sem perder o histórico do projeto.

[Abrir AGENTS.md](AGENTS.md)

## Modelagem de dados do MVP entregue

O MER original do brModelo inclui endereços e relacionamentos do escopo proposto. O DER abaixo descreve as tabelas do PostgreSQL usadas no MVP. Nele, o pedido guarda o nome da loja em texto, e o item guarda nome e preço do produto no momento da compra. Usuário e estabelecimento têm cadastros próprios. A chave estrangeira implementada liga os itens ao pedido.

```mermaid
erDiagram
    USUARIO {
        bigint id PK
        varchar cpf UK
        text nome
        text email
        varchar telefone
        text senha_hash
    }
    ESTABELECIMENTO {
        bigint id PK
        varchar cnpj UK
        text nomeFantasia
        text razaoSocial
        varchar telefone
        text descricao
        text categoria
        boolean aberto
    }
    PEDIDO {
        bigint id PK
        text loja
        numeric total
        text status
        timestamptz criado_em
    }
    ITEM_PEDIDO {
        bigint pedido_id PK, FK
        text produto PK
        integer quantidade
        numeric preco_unitario
    }
    PEDIDO ||--o{ ITEM_PEDIDO : contém
```

### Modelo lógico relacional

| Relação | Chaves | Regras |
|---|---|---|
| `usuario(id, cpf, nome, email, telefone, senha_hash)` | PK `id`, CPF único | E-mail único após remover espaços externos e converter para minúsculas. O hash pode ficar vazio antes da ativação de uma conta. |
| `estabelecimento(id, cnpj, nomeFantasia, razaoSocial, telefone, descricao, categoria, aberto)` | PK `id`, CNPJ único | Categoria obrigatória no banco. Descrição vazia e estabelecimento fechado são os valores padrão. |
| `pedido(id, loja, total, status, criado_em)` | PK `id` | Total não negativo. Status limitado a Recebido, Em preparo e Entregue. Novos pedidos recebem o status Recebido. |
| `item_pedido(pedido_id, produto, quantidade, preco_unitario)` | PK composta `(pedido_id, produto)`, FK `pedido_id → pedido.id` | Quantidade positiva, preço não negativo e exclusão em cascata com o pedido. |

Cada linha de item pertence a um pedido. O banco admite zero ou mais itens por pedido. No aplicativo, o controlador exige um carrinho com pelo menos um item e o DAO grava pedido e itens na mesma transação. O nome e o preço guardados no item preservam o que foi comprado.

### Roteiro para demonstrar

1. Siga as instruções do [README](README.md) para criar a base de demonstração e abrir a aplicação.
2. Cadastre um cliente de teste na interface, faça login e confira que o cadastro continua com o mesmo ID.
3. Cadastre um estabelecimento e consulte o registro no PostgreSQL.
4. Abra o Hanna Sushi, adicione dois produtos ao carrinho e finalize. Confira o status Recebido, o total e os itens gravados usando a consulta de exemplo em [demonstracao.sql](src/main/resources/Model/demonstracao.sql), filtrando pelo nome da loja usada.

### Evidências de verificação em 03/12/2026

| Verificação | Resultado observado |
|---|---|
| Build com JDK 25 | `mvn test` terminou com `BUILD SUCCESS`. |
| Execução do README | A sessão gráfica abriu a janela Tela Inicial da classe `Visao.PagInicial`. |
| Criação da base PostgreSQL 18.6 e carga de demonstração | Esquema aplicado em base temporária. O pedido fictício ficou como Recebido e o total do pedido e dos itens foi R$ 37,50. A segunda execução não duplicou os registros. |
| Cadastro e autenticação pelo controlador | Senha correta aceita, incorreta rejeitada e ID do cadastro preservado após o login. |
| Cadastro de estabelecimento pelo controlador | A consulta encontrou o estabelecimento cadastrado. |
| Finalização do carrinho pelo controlador | Pedido gravado com status Recebido, dois produtos e três unidades. Soma dos itens igual ao total gravado. O carrinho ficou vazio após a confirmação. |
| Integridade e transação | O PostgreSQL rejeitou quantidade zero, e a consulta confirmou que o pedido correspondente foi desfeito. |

Os testes de integração chamaram os controladores Java com dados fictícios e uma instância temporária do PostgreSQL. O roteiro acima descreve os mesmos fluxos pela interface gráfica para a apresentação.
