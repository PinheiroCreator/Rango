package Visao;

import Controle.CarrinhoControle;
import Model.Carrinho.Item;
import Model.Pedido;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public final class PagCarrinho extends JFrame {

    private final CarrinhoControle controle;
    private final DefaultTableModel modeloTabela = new DefaultTableModel(
            new String[]{"Produto", "Quantidade", "Preço unitário", "Subtotal"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };
    private List<Item> itensExibidos;

    public PagCarrinho() {
        this(CarrinhoControle.hannaSushi());
    }

    private PagCarrinho(CarrinhoControle controle) {
        this.controle = controle;
        initComponents();
        titulo.setText("Carrinho · " + controle.getLoja());
        configurarTabela();
        aumentar.getAccessibleContext().setAccessibleName("Aumentar quantidade");
        aumentar.setToolTipText("Aumentar quantidade");
        diminuir.getAccessibleContext().setAccessibleName("Diminuir quantidade");
        diminuir.setToolTipText("Diminuir quantidade");
        atualizarCarrinho(0);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    private void configurarTabela() {
        tabela.setModel(modeloTabela);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setFillsViewportHeight(true);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(280);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(80);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(105);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(90);
        tabela.getSelectionModel().addListSelectionListener(evento -> atualizarBotoes());
    }

    static void abrir(JFrame origem, CarrinhoControle controle) {
        PagCarrinho pagina = new PagCarrinho(controle);
        pagina.setLocationRelativeTo(origem);
        if (origem == null) {
            pagina.setVisible(true);
        } else {
            Navegacao.abrirComRetorno(origem, pagina);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> abrir(null, CarrinhoControle.hannaSushi()));
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        conteudo = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        RanGo = new javax.swing.JLabel();
        btnPaginaInicial = new javax.swing.JButton();
        btnRestaurantes = new javax.swing.JButton();
        btnSobreNos = new javax.swing.JButton();
        btnEmpresa = new javax.swing.JButton();
        btnCliente = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        titulo = new javax.swing.JLabel();
        rolagem = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        resumo = new javax.swing.JLabel();
        aumentar = new javax.swing.JButton();
        diminuir = new javax.swing.JButton();
        remover = new javax.swing.JButton();
        continuar = new javax.swing.JButton();
        finalizar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Carrinho | RanGO");

        conteudo.setBackground(new java.awt.Color(255, 255, 255));

        titulo.setForeground(new java.awt.Color(0, 0, 0));
        titulo.setFont(new java.awt.Font("Liberation Sans", 0, 30));
        titulo.setText("Carrinho");
        resumo.setForeground(new java.awt.Color(0, 51, 0));
        resumo.setFont(new java.awt.Font("SansSerif", 1, 16));
        resumo.setText("Total: R$ 0,00");
        aumentar.setText("+");
        aumentar.addActionListener(this::aumentarActionPerformed);
        EstiloRanGO.botao(aumentar, EstiloRanGO.TipoBotao.SECUNDARIO);
        diminuir.setText("−");
        diminuir.addActionListener(this::diminuirActionPerformed);
        EstiloRanGO.botao(diminuir, EstiloRanGO.TipoBotao.SECUNDARIO);
        remover.setText("Remover");
        remover.addActionListener(this::removerActionPerformed);
        EstiloRanGO.botao(remover, EstiloRanGO.TipoBotao.REMOVER);
        continuar.setText("Continuar comprando");
        continuar.addActionListener(this::continuarActionPerformed);
        EstiloRanGO.botao(continuar, EstiloRanGO.TipoBotao.SECUNDARIO);
        finalizar.setText("Finalizar pedido");
        finalizar.addActionListener(this::finalizarActionPerformed);
        EstiloRanGO.botao(finalizar, EstiloRanGO.TipoBotao.PRINCIPAL);
        rolagem.setViewportView(tabela);

        jPanel2.setBackground(new java.awt.Color(0, 51, 0));

        RanGo.setFont(new java.awt.Font("C059", 1, 34)); // NOI18N
        RanGo.setForeground(new java.awt.Color(255, 204, 0));
        RanGo.setText("RanGO");

        btnPaginaInicial.setText("Página Inicial");
        btnPaginaInicial.addActionListener(this::btnPaginaInicialActionPerformed);
        EstiloRanGO.botao(btnPaginaInicial, EstiloRanGO.TipoBotao.NAVEGACAO);

        btnRestaurantes.setText("Restaurantes");
        btnRestaurantes.addActionListener(this::btnRestaurantesActionPerformed);
        EstiloRanGO.botao(btnRestaurantes, EstiloRanGO.TipoBotao.NAVEGACAO);

        btnSobreNos.setText("Sobre Nós");
        btnSobreNos.addActionListener(this::btnSobreNosActionPerformed);
        EstiloRanGO.botao(btnSobreNos, EstiloRanGO.TipoBotao.NAVEGACAO);

        btnEmpresa.setText("Empresa");
        btnEmpresa.addActionListener(this::btnEmpresaActionPerformed);
        EstiloRanGO.botao(btnEmpresa, EstiloRanGO.TipoBotao.EMPRESA);

        btnCliente.setText("Cliente");
        btnCliente.addActionListener(this::btnClienteActionPerformed);
        EstiloRanGO.botao(btnCliente, EstiloRanGO.TipoBotao.PRINCIPAL);



        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(RanGo)
                .addGap(24, 24, 24)
                .addComponent(btnPaginaInicial)
                .addGap(18, 18, 18)
                .addComponent(btnRestaurantes)
                .addGap(18, 18, 18)
                .addComponent(btnSobreNos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                .addComponent(btnEmpresa)
                .addGap(18, 18, 18)
                .addComponent(btnCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(RanGo)
                    .addComponent(btnPaginaInicial)
                    .addComponent(btnRestaurantes)
                    .addComponent(btnSobreNos)
                    .addComponent(btnEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(36, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(0, 51, 0));

        jLabel20.setBackground(new java.awt.Color(255, 255, 255));
        jLabel20.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 204, 0));
        jLabel20.setText("RanGO");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jLabel20)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel20)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(conteudo);
        conteudo.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createSequentialGroup()
                    .addGap(24)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(titulo)
                        .addComponent(rolagem, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE)
                        .addComponent(resumo)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(aumentar)
                            .addGap(8)
                            .addComponent(diminuir)
                            .addGap(8)
                            .addComponent(remover)
                            .addGap(8)
                            .addComponent(continuar)
                            .addGap(8)
                            .addComponent(finalizar)))
                    .addGap(24)));
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(24)
                    .addComponent(titulo)
                    .addGap(18)
                    .addComponent(rolagem, javax.swing.GroupLayout.DEFAULT_SIZE, 205, Short.MAX_VALUE)
                    .addGap(16)
                    .addComponent(resumo)
                    .addGap(12)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(aumentar)
                        .addComponent(diminuir)
                        .addComponent(remover)
                        .addComponent(continuar)
                        .addComponent(finalizar))
                    .addGap(24)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)));

        javax.swing.GroupLayout janelaLayout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(janelaLayout);
        janelaLayout.setHorizontalGroup(janelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(conteudo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        janelaLayout.setVerticalGroup(janelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(conteudo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPaginaInicialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPaginaInicialActionPerformed
        Navegacao.substituir(this, new PagInicial());
    }//GEN-LAST:event_btnPaginaInicialActionPerformed

    private void btnRestaurantesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRestaurantesActionPerformed
        Navegacao.substituir(this, new PagPedidos());
    }//GEN-LAST:event_btnRestaurantesActionPerformed

    private void btnSobreNosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSobreNosActionPerformed
        PagInicial.mostrarSobreNos(this);
    }//GEN-LAST:event_btnSobreNosActionPerformed

    private void btnEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmpresaActionPerformed
        Navegacao.abrirComRetorno(this, new LoginEstabelecimento());
    }//GEN-LAST:event_btnEmpresaActionPerformed

    private void btnClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClienteActionPerformed
        Navegacao.abrirComRetorno(this, new PagLogin());
    }//GEN-LAST:event_btnClienteActionPerformed

    private void aumentarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aumentarActionPerformed
        int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            controle.adicionar(itensExibidos.get(linha).getProduto());
            atualizarCarrinho(linha);
        }
    }//GEN-LAST:event_aumentarActionPerformed

    private void diminuirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_diminuirActionPerformed
        int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            controle.diminuir(itensExibidos.get(linha).getProduto());
            atualizarCarrinho(linha);
        }
    }//GEN-LAST:event_diminuirActionPerformed

    private void removerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removerActionPerformed
        int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            controle.remover(itensExibidos.get(linha).getProduto());
            atualizarCarrinho(linha);
        }
    }//GEN-LAST:event_removerActionPerformed

    private void continuarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_continuarActionPerformed
        Navegacao.voltar(this);
    }//GEN-LAST:event_continuarActionPerformed

    private void finalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_finalizarActionPerformed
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
    }//GEN-LAST:event_finalizarActionPerformed

    private void atualizarCarrinho(int linha) {
        itensExibidos = controle.getItens();
        modeloTabela.setRowCount(0);
        for (Item item : itensExibidos) {
            modeloTabela.addRow(new Object[]{
                item.getProduto().getNome(),
                item.getQuantidade(),
                formatar(item.getProduto().getPreco()),
                formatar(item.getSubtotal())
            });
        }

        String total = "Total: " + formatar(controle.getTotal());
        if (itensExibidos.isEmpty()) {
            resumo.setText("Seu carrinho está vazio.  " + total);
        } else {
            int selecao = Math.min(linha, itensExibidos.size() - 1);
            tabela.setRowSelectionInterval(selecao, selecao);
            resumo.setText(total);
        }
        atualizarBotoes();
    }

    private void atualizarBotoes() {
        boolean selecionado = tabela.getSelectedRow() >= 0;
        aumentar.setEnabled(selecionado);
        diminuir.setEnabled(selecionado);
        remover.setEnabled(selecionado);
        finalizar.setEnabled(modeloTabela.getRowCount() > 0);
    }

    static String formatar(BigDecimal valor) {
        return NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR")).format(valor);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel conteudo;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel RanGo;
    private javax.swing.JButton btnPaginaInicial;
    private javax.swing.JButton btnRestaurantes;
    private javax.swing.JButton btnSobreNos;
    private javax.swing.JButton btnEmpresa;
    private javax.swing.JButton btnCliente;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel titulo;
    private javax.swing.JScrollPane rolagem;
    private javax.swing.JTable tabela;
    private javax.swing.JLabel resumo;
    private javax.swing.JButton aumentar;
    private javax.swing.JButton diminuir;
    private javax.swing.JButton remover;
    private javax.swing.JButton continuar;
    private javax.swing.JButton finalizar;
    // End of variables declaration//GEN-END:variables
}
