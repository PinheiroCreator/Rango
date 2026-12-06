package Visao;

import Model.Endereco;
import java.awt.Component;
import java.awt.Dialog;
import java.awt.GridLayout;
import java.awt.Window;
import java.awt.event.KeyEvent;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;

final class EnderecoCadastro extends JDialog {
    private final JTextField rua = new JTextField(18);
    private final JTextField numero = new JTextField(18);
    private final JTextField bairro = new JTextField(18);
    private final JTextField cidade = new JTextField(18);
    private final JTextField estado = new JTextField(18);
    private final JTextField cep = new JTextField(18);
    private final JTextField complemento = new JTextField(18);
    private final JLabel aviso = new JLabel();
    private Resultado resultado;

    record Resultado(boolean continuar, Endereco endereco) {
    }

    private EnderecoCadastro(Component tela, Endereco anterior) {
        super(tela instanceof Window janela ? janela : SwingUtilities.getWindowAncestor(tela),
                "Endereço do cadastro | RanGO",
                Dialog.ModalityType.DOCUMENT_MODAL);
        resultado = new Resultado(false, anterior);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel formulario = EstiloRanGO.formulario(getContentPane(), "Endereço do cadastro",
                "Preencha o endereço ou salve o cadastro sem ele.");
        JPanel campos = new JPanel(new GridLayout(1, 2, 16, 0));
        campos.setOpaque(false);
        campos.setAlignmentX(LEFT_ALIGNMENT);
        JPanel esquerda = new JPanel();
        esquerda.setOpaque(false);
        esquerda.setLayout(new BoxLayout(esquerda, BoxLayout.Y_AXIS));
        JPanel direita = new JPanel();
        direita.setOpaque(false);
        direita.setLayout(new BoxLayout(direita, BoxLayout.Y_AXIS));
        campos.add(esquerda);
        campos.add(direita);

        EstiloRanGO.adicionarCampo(esquerda, "Rua", rua);
        EstiloRanGO.adicionarCampo(esquerda, "Bairro", bairro);
        EstiloRanGO.adicionarCampo(esquerda, "Estado", estado);
        EstiloRanGO.adicionarCampo(esquerda, "Complemento (opcional)", complemento);
        EstiloRanGO.adicionarCampo(direita, "Número", numero);
        EstiloRanGO.adicionarCampo(direita, "Cidade", cidade);
        EstiloRanGO.adicionarCampo(direita, "CEP", cep);
        formulario.add(campos);

        if (anterior != null) {
            rua.setText(anterior.getRua());
            numero.setText(anterior.getNumero());
            bairro.setText(anterior.getBairro());
            cidade.setText(anterior.getCidade());
            estado.setText(anterior.getEstado());
            cep.setText(anterior.getCep());
            complemento.setText(anterior.getComplemento());
        }

        aviso.setForeground(EstiloRanGO.ERRO);
        aviso.setAlignmentX(LEFT_ALIGNMENT);
        aviso.setText(" ");
        formulario.add(aviso);

        JButton salvar = new JButton("Salvar com endereço");
        JButton semEndereco = new JButton("Salvar sem endereço");
        JButton voltar = new JButton("Voltar");
        EstiloRanGO.botao(salvar, EstiloRanGO.TipoBotao.PRINCIPAL);
        EstiloRanGO.botao(semEndereco, EstiloRanGO.TipoBotao.SECUNDARIO);
        EstiloRanGO.botao(voltar, EstiloRanGO.TipoBotao.SECUNDARIO);
        salvar.addActionListener(evento -> salvar());
        semEndereco.addActionListener(evento -> concluir(null));
        voltar.addActionListener(evento -> dispose());
        formulario.add(EstiloRanGO.acoes(salvar, semEndereco, voltar));

        getRootPane().setDefaultButton(salvar);
        getRootPane().registerKeyboardAction(evento -> dispose(), KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(tela);
    }

    static Resultado solicitar(Component tela, Endereco anterior) {
        EnderecoCadastro janela = new EnderecoCadastro(tela, anterior);
        janela.setVisible(true);
        return janela.resultado;
    }

    private void salvar() {
        for (JTextField campo : new JTextField[]{rua, numero, bairro, cidade, estado, cep}) {
            if (campo.getText().isBlank()) {
                aviso.setText("Preencha os campos obrigatórios do endereço.");
                campo.requestFocusInWindow();
                return;
            }
        }

        String detalhe = complemento.getText().strip();
        concluir(new Endereco(0, rua.getText().strip(), numero.getText().strip(), bairro.getText().strip(),
                cidade.getText().strip(), estado.getText().strip(), cep.getText().strip(),
                detalhe.isEmpty() ? null : detalhe));
    }

    private void concluir(Endereco endereco) {
        resultado = new Resultado(true, endereco);
        dispose();
    }
}
