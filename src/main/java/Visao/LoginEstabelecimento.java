package Visao;

import Controle.EstabelecimentoControle;
import Model.Estabelecimento;
import Persistencia.EstabelecimentoDAO;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingWorker;

public final class LoginEstabelecimento extends JFrame {

    private static final Logger LOGGER = Logger.getLogger(LoginEstabelecimento.class.getName());
    private final EstabelecimentoControle controle = new EstabelecimentoControle(new EstabelecimentoDAO());
    private final JTextField cnpj = new JTextField(24);
    private final JPasswordField senha = new JPasswordField(24);
    private final JLabel mensagem = new JLabel(" ");
    private final JButton entrar = new JButton("Entrar");

    public LoginEstabelecimento() {
        JPanel painel = EstiloRanGO.formulario(this, "Acesso do estabelecimento",
                "Entre para consultar os pedidos da sua loja.");
        EstiloRanGO.adicionarCampo(painel, "CNPJ", cnpj);
        EstiloRanGO.adicionarCampo(painel, "Senha", senha);
        mensagem.setForeground(EstiloRanGO.ERRO);
        painel.add(mensagem);
        JButton cadastrar = new JButton("Cadastrar estabelecimento");
        JButton voltar = new JButton("Voltar");
        EstiloRanGO.botao(entrar, EstiloRanGO.TipoBotao.PRINCIPAL);
        EstiloRanGO.botao(cadastrar, EstiloRanGO.TipoBotao.EMPRESA);
        EstiloRanGO.botao(voltar, EstiloRanGO.TipoBotao.SECUNDARIO);
        painel.add(EstiloRanGO.acoes(entrar, cadastrar, voltar));
        entrar.addActionListener(evento -> entrar());
        cadastrar.addActionListener(evento -> Navegacao.abrirComRetorno(this, new CadastroProprietario()));
        voltar.addActionListener(evento -> Navegacao.voltar(this));
        EstiloRanGO.finalizar(this, entrar);
    }

    private void entrar() {
        String cnpjDigitado = cnpj.getText();
        char[] senhaDigitada = senha.getPassword();
        mensagem.setText(" ");
        entrar.setEnabled(false);

        new SwingWorker<Estabelecimento, Void>() {
            @Override
            protected Estabelecimento doInBackground() throws Exception {
                try {
                    return controle.autenticar(cnpjDigitado, senhaDigitada);
                } finally {
                    Arrays.fill(senhaDigitada, '\0');
                }
            }

            @Override
            protected void done() {
                try {
                    Estabelecimento estabelecimento = get();
                    if (!isShowing()) {
                        return;
                    }
                    if (estabelecimento == null) {
                        mensagem.setText("CNPJ ou senha inválidos.");
                        return;
                    }
                    senha.setText("");
                    Navegacao.abrirComRetorno(LoginEstabelecimento.this, new PainelEstabelecimento(estabelecimento));
                } catch (InterruptedException erro) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException erro) {
                    LOGGER.log(Level.WARNING, "Falha no login de estabelecimento.", erro.getCause());
                    mensagem.setText("Não foi possível entrar. Confira a conexão com o banco.");
                } finally {
                    entrar.setEnabled(true);
                }
            }
        }.execute();
    }
}
