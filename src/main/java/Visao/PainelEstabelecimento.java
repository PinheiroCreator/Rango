package Visao;

import Model.Estabelecimento;
import Persistencia.EstabelecimentoDAO;
import Persistencia.PedidoDAO;
import Persistencia.PedidoDAO.Resumo;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ComponentEvent;
import java.text.NumberFormat;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

public final class PainelEstabelecimento extends JFrame {

    private static final Logger LOGGER = Logger.getLogger(PainelEstabelecimento.class.getName());
    private final DefaultTableModel pedidos = new DefaultTableModel(
            new String[]{"Pedido", "Recebido em", "Itens", "Total", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    private final long estabelecimentoId;

    public PainelEstabelecimento(Estabelecimento estabelecimento) {
        estabelecimentoId = estabelecimento.getId();
        initComponents();
        situacao.setFont(situacao.getFont().deriveFont(Font.BOLD, 16f));
        loja.setText(estabelecimento.getNomeFantasia());
        tabela.setModel(pedidos);
        tabela.setRowHeight(32);
        tabela.setFillsViewportHeight(true);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(55);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(140);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(280);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(85);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(100);
        EstiloRanGO.botao(atualizar, EstiloRanGO.TipoBotao.PRINCIPAL);
        EstiloRanGO.botao(cadastrar, EstiloRanGO.TipoBotao.EMPRESA);
        EstiloRanGO.botao(voltar, EstiloRanGO.TipoBotao.SECUNDARIO);
        EstiloRanGO.finalizar(this, atualizar);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cabecalho = new javax.swing.JPanel();
        marca = new javax.swing.JLabel();
        conteudo = new javax.swing.JPanel();
        titulo = new javax.swing.JLabel();
        orientacao = new javax.swing.JLabel();
        rotuloLoja = new javax.swing.JLabel();
        loja = new javax.swing.JLabel();
        situacao = new javax.swing.JLabel();
        rolagem = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        mensagem = new javax.swing.JLabel();
        atualizar = new javax.swing.JButton();
        cadastrar = new javax.swing.JButton();
        voltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Painel do estabelecimento | RanGO");
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent evt) {
                formComponentShown(evt);
            }
        });

        marca.setText("RanGO");
        titulo.setText("Painel do estabelecimento");
        orientacao.setText("Consulte a situação e os pedidos recebidos pela sua loja.");
        rotuloLoja.setText("Estabelecimento");
        loja.setText(" ");
        situacao.setText(" ");
        mensagem.setText(" ");
        atualizar.setText("Atualizar");
        atualizar.addActionListener(this::atualizarActionPerformed);
        cadastrar.setText("Cadastrar estabelecimento");
        cadastrar.addActionListener(this::cadastrarActionPerformed);
        voltar.setText("Voltar");
        voltar.addActionListener(this::voltarActionPerformed);
        marca.setFont(new java.awt.Font("Serif", 1, 32));
        titulo.setFont(new java.awt.Font("SansSerif", 1, 27));
        cabecalho.setBackground(new java.awt.Color(0, 51, 0));
        marca.setForeground(new java.awt.Color(255, 204, 0));
        conteudo.setBackground(new java.awt.Color(244, 247, 242));
        titulo.setForeground(new java.awt.Color(0, 51, 0));
        rolagem.setViewportView(tabela);

        javax.swing.GroupLayout cabecalhoLayout = new javax.swing.GroupLayout(cabecalho);
        cabecalho.setLayout(cabecalhoLayout);
        cabecalhoLayout.setHorizontalGroup(
            cabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(cabecalhoLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(marca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(24, 24, Short.MAX_VALUE))
        );
        cabecalhoLayout.setVerticalGroup(
            cabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(cabecalhoLayout.createSequentialGroup()
                    .addGap(12, 12, 12)
                    .addComponent(marca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12))
        );

        javax.swing.GroupLayout conteudoLayout = new javax.swing.GroupLayout(conteudo);
        conteudo.setLayout(conteudoLayout);
        conteudoLayout.setHorizontalGroup(
            conteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(conteudoLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addGroup(conteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(titulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(orientacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(rotuloLoja, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(loja, javax.swing.GroupLayout.DEFAULT_SIZE, 660, Short.MAX_VALUE)
                        .addComponent(situacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(rolagem, javax.swing.GroupLayout.DEFAULT_SIZE, 660, Short.MAX_VALUE)
                        .addComponent(mensagem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(conteudoLayout.createSequentialGroup()
                            .addComponent(atualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(8, 8, 8)
                            .addComponent(cadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(8, 8, 8)
                            .addComponent(voltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGap(24, 24, 24))
        );
        conteudoLayout.setVerticalGroup(
            conteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(conteudoLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(titulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(orientacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(rotuloLoja, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(4, 4, 4)
                    .addComponent(loja, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(situacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(rolagem, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                    .addGap(8, 8, 8)
                    .addComponent(mensagem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addGroup(conteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(atualizar, javax.swing.GroupLayout.Alignment.BASELINE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cadastrar, javax.swing.GroupLayout.Alignment.BASELINE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(voltar, javax.swing.GroupLayout.Alignment.BASELINE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(cabecalho, javax.swing.GroupLayout.DEFAULT_SIZE, 710, Short.MAX_VALUE)
                .addComponent(conteudo, javax.swing.GroupLayout.DEFAULT_SIZE, 710, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(cabecalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(conteudo, javax.swing.GroupLayout.DEFAULT_SIZE, 475, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void atualizarActionPerformed(ActionEvent evt) {//GEN-FIRST:event_atualizarActionPerformed
        carregarPedidos();
    }//GEN-LAST:event_atualizarActionPerformed

    private void cadastrarActionPerformed(ActionEvent evt) {//GEN-FIRST:event_cadastrarActionPerformed
        Navegacao.abrirComRetorno(this, new CadastroProprietario());
    }//GEN-LAST:event_cadastrarActionPerformed

    private void voltarActionPerformed(ActionEvent evt) {//GEN-FIRST:event_voltarActionPerformed
        Navegacao.voltar(this);
    }//GEN-LAST:event_voltarActionPerformed

    private void formComponentShown(ComponentEvent evt) {//GEN-FIRST:event_formComponentShown
        if (atualizar.isEnabled()) {
            carregarPedidos();
        }
    }//GEN-LAST:event_formComponentShown

    private record DadosPainel(Estabelecimento estabelecimento, List<Resumo> pedidos) {
    }

    private void carregarPedidos() {
        pedidos.setRowCount(0);
        situacao.setText(" ");
        informar("Carregando pedidos…", false);
        atualizar.setEnabled(false);
        new SwingWorker<DadosPainel, Void>() {
            @Override
            protected DadosPainel doInBackground() throws Exception {
                Estabelecimento estabelecimento = new EstabelecimentoDAO().buscar(estabelecimentoId);
                if (estabelecimento == null) {
                    return new DadosPainel(null, List.of());
                }
                return new DadosPainel(estabelecimento, new PedidoDAO().listarDoEstabelecimento(estabelecimentoId));
            }

            @Override
            protected void done() {
                try {
                    DadosPainel dados = get();
                    Estabelecimento estabelecimento = dados.estabelecimento();
                    if (estabelecimento == null) {
                        informar("Estabelecimento não encontrado.", true);
                        return;
                    }
                    loja.setText(estabelecimento.getNomeFantasia());
                    situacao.setText(estabelecimento.isAberto() ? "Aberto" : "Fechado");
                    situacao.setForeground(estabelecimento.isAberto() ? EstiloRanGO.VERDE : EstiloRanGO.ERRO);
                    DateTimeFormatter data = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                            .withZone(ZoneId.systemDefault());
                    NumberFormat moeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
                    for (Resumo pedido : dados.pedidos()) {
                        pedidos.addRow(new Object[]{pedido.id(), data.format(pedido.criadoEm()),
                            pedido.itens(), moeda.format(pedido.total()), pedido.status()});
                    }
                    informar(dados.pedidos().isEmpty() ? "Nenhum pedido recebido." : " ", false);
                } catch (InterruptedException erro) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException erro) {
                    LOGGER.log(Level.WARNING, "Falha ao carregar pedidos.", erro.getCause());
                    informar("Não foi possível consultar os pedidos.", true);
                } finally {
                    atualizar.setEnabled(true);
                }
            }
        }.execute();
    }

    private void informar(String texto, boolean erro) {
        mensagem.setText(texto);
        mensagem.setForeground(erro ? EstiloRanGO.ERRO : EstiloRanGO.TEXTO);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JButton atualizar;
    private JPanel cabecalho;
    private JButton cadastrar;
    private JPanel conteudo;
    private JLabel loja;
    private JLabel marca;
    private JLabel mensagem;
    private JLabel orientacao;
    private JScrollPane rolagem;
    private JLabel rotuloLoja;
    private JLabel situacao;
    private JTable tabela;
    private JLabel titulo;
    private JButton voltar;
    // End of variables declaration//GEN-END:variables
}
