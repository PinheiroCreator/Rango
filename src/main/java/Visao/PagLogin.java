package Visao;

import Controle.UsuarioControle;
import Persistencia.ClienteDAO;
import java.awt.EventQueue;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

public class PagLogin extends JFrame {

    private static final Logger logger = Logger.getLogger(PagLogin.class.getName());

    private final UsuarioControle controle = new UsuarioControle(new ClienteDAO());

    public PagLogin() {
        initComponents();
        lblEmail.setLabelFor(email);
        lblSenha.setLabelFor(senha);
        getRootPane().setDefaultButton(entrar);
        setMinimumSize(getSize());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        painelCabecalho = new javax.swing.JPanel();
        lblRanGO = new javax.swing.JLabel();
        painelFundo = new javax.swing.JPanel();
        painelLogin = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblOrientacao = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        email = new javax.swing.JTextField();
        lblSenha = new javax.swing.JLabel();
        senha = new javax.swing.JPasswordField();
        mensagem = new javax.swing.JLabel();
        entrar = new javax.swing.JButton();
        voltar = new javax.swing.JButton();
        cadastrarCliente = new javax.swing.JButton();
        cadastrarEmpresa = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Entrar como cliente | RanGO");
        painelCabecalho.setBackground(new java.awt.Color(0, 51, 0));
        lblRanGO.setText("RanGO");
        lblRanGO.setForeground(new java.awt.Color(255, 204, 0));
        lblRanGO.setFont(new java.awt.Font("Serif", 1, 32));
        painelFundo.setBackground(new java.awt.Color(244, 247, 242));
        painelLogin.setBackground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Entrar como cliente");
        lblTitulo.setForeground(new java.awt.Color(0, 51, 0));
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 27));
        lblOrientacao.setText("Informe seu e-mail e sua senha.");
        lblOrientacao.setForeground(new java.awt.Color(35, 52, 39));
        lblEmail.setText("E-mail");
        lblEmail.setForeground(new java.awt.Color(35, 52, 39));
        email.setColumns(29);
        lblSenha.setText("Senha");
        senha.setColumns(29);
        mensagem.setText(" ");
        entrar.setText("Continuar");
        entrar.addActionListener(this::entrarActionPerformed);
        EstiloRanGO.botao(entrar, EstiloRanGO.TipoBotao.PRINCIPAL);
        voltar.setText("Voltar");
        voltar.addActionListener(this::voltarActionPerformed);
        EstiloRanGO.botao(voltar, EstiloRanGO.TipoBotao.SECUNDARIO);
        cadastrarCliente.setText("Cadastrar cliente");
        cadastrarCliente.addActionListener(this::cadastrarClienteActionPerformed);
        EstiloRanGO.botao(cadastrarCliente, EstiloRanGO.TipoBotao.PRINCIPAL);
        cadastrarEmpresa.setText("Cadastrar empresa");
        cadastrarEmpresa.addActionListener(this::cadastrarEmpresaActionPerformed);
        EstiloRanGO.botao(cadastrarEmpresa, EstiloRanGO.TipoBotao.EMPRESA);

        javax.swing.GroupLayout painelLoginLayout = new javax.swing.GroupLayout(painelLogin);
        painelLogin.setLayout(painelLoginLayout);
        painelLoginLayout.setHorizontalGroup(
            painelLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelLoginLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addGroup(painelLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblOrientacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(email, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblSenha)
                        .addComponent(senha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(mensagem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(painelLoginLayout.createSequentialGroup()
                            .addComponent(entrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(8, 8, 8)
                            .addComponent(voltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(painelLoginLayout.createSequentialGroup()
                            .addComponent(cadastrarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(8, 8, 8)
                            .addComponent(cadastrarEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGap(26, 26, 26))
        );
        painelLoginLayout.setVerticalGroup(
            painelLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelLoginLayout.createSequentialGroup()
                    .addGap(22, 22, 22)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(lblOrientacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(lblEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(4, 4, 4)
                    .addComponent(email, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblSenha)
                    .addGap(4, 4, 4)
                    .addComponent(senha, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(mensagem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10, 10, 10)
                    .addGroup(painelLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(entrar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(voltar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(painelLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cadastrarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cadastrarEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout painelFundoLayout = new javax.swing.GroupLayout(painelFundo);
        painelFundo.setLayout(painelFundoLayout);
        painelFundoLayout.setHorizontalGroup(
            painelFundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelFundoLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(painelLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(24, 24, 24))
        );
        painelFundoLayout.setVerticalGroup(
            painelFundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelFundoLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(painelLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout painelCabecalhoLayout = new javax.swing.GroupLayout(painelCabecalho);
        painelCabecalho.setLayout(painelCabecalhoLayout);
        painelCabecalhoLayout.setHorizontalGroup(
            painelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelCabecalhoLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(lblRanGO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(24, 24, 24))
        );
        painelCabecalhoLayout.setVerticalGroup(
            painelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelCabecalhoLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(lblRanGO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(painelCabecalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(painelFundo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(painelCabecalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(painelFundo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void entrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_entrarActionPerformed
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
    }//GEN-LAST:event_entrarActionPerformed

    private void voltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_voltarActionPerformed
        Navegacao.voltar(this);
    }//GEN-LAST:event_voltarActionPerformed

    private void cadastrarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarClienteActionPerformed
        Navegacao.abrirComRetorno(this, new CadastroCliente());
    }//GEN-LAST:event_cadastrarClienteActionPerformed

    private void cadastrarEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarEmpresaActionPerformed
        Navegacao.abrirComRetorno(this, new CadastroProprietario());
    }//GEN-LAST:event_cadastrarEmpresaActionPerformed

    private void exibirMensagem(String texto) {
        mensagem.setForeground(EstiloRanGO.ERRO);
        mensagem.setText(texto);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new PagLogin().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cadastrarCliente;
    private javax.swing.JButton cadastrarEmpresa;
    private javax.swing.JTextField email;
    private javax.swing.JButton entrar;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblOrientacao;
    private javax.swing.JLabel lblRanGO;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblSenha;
    private javax.swing.JPasswordField senha;
    private javax.swing.JLabel mensagem;
    private javax.swing.JPanel painelCabecalho;
    private javax.swing.JPanel painelFundo;
    private javax.swing.JPanel painelLogin;
    private javax.swing.JButton voltar;
    // End of variables declaration//GEN-END:variables
}
