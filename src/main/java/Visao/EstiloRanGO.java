package Visao;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import javax.swing.*;
import javax.swing.text.JTextComponent;

final class EstiloRanGO {

    static final Color VERDE = new Color(0x003300);
    static final Color AMARELO = new Color(0xFFCC00);
    static final Color FUNDO = new Color(0xF4F7F2);
    static final Color TEXTO = new Color(0x233427);
    static final Color BORDA = new Color(0xB1BDB2);
    static final Color ERRO = new Color(0xA12822);

    private EstiloRanGO() {
    }

    static void botao(JButton botao, boolean destaque) {
        Color fundo = destaque ? VERDE : Color.WHITE;
        botao.setBackground(fundo);
        botao.setForeground(destaque ? Color.WHITE : VERDE);
        botao.setOpaque(true);
        botao.setFont(botao.getFont().deriveFont(Font.BOLD, 14f));
        botao.setMargin(new java.awt.Insets(8, 14, 8, 14));
    }

    static void campo(JTextComponent campo) {
        campo.setFont(campo.getFont().deriveFont(15f));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDA), BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, campo.getPreferredSize().height));
    }

    static void cabecalho(JPanel painel, JLabel marca, JLabel... rotulos) {
        painel.setBackground(VERDE);
        marca.setForeground(AMARELO);
        for (JLabel rotulo : rotulos) {
            rotulo.setAlignmentX(JComponent.LEFT_ALIGNMENT);
        rotulo.setForeground(Color.WHITE);
        }
    }

    static JPanel formulario(JFrame janela, String titulo, String orientacao) {
        JPanel topo = new JPanel(new BorderLayout());
        topo.setBorder(BorderFactory.createEmptyBorder(14, 24, 14, 24));
        JLabel marca = new JLabel("RanGO");
        marca.setFont(new Font(Font.SERIF, Font.BOLD, 32));
        cabecalho(topo, marca);
        topo.add(marca, BorderLayout.WEST);

        JPanel cartao = new JPanel();
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setBackground(Color.WHITE);
        cartao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDA), BorderFactory.createEmptyBorder(22, 26, 22, 26)));

        JLabel nome = new JLabel(titulo);
        nome.setAlignmentX(JComponent.LEFT_ALIGNMENT);
        nome.setForeground(VERDE);
        nome.setFont(nome.getFont().deriveFont(Font.BOLD, 27f));
        cartao.add(nome);
        cartao.add(Box.createVerticalStrut(6));
        JLabel instrucoes = new JLabel(orientacao);
        instrucoes.setAlignmentX(JComponent.LEFT_ALIGNMENT);
        instrucoes.setForeground(TEXTO);
        cartao.add(instrucoes);
        cartao.add(Box.createVerticalStrut(18));

        JPanel corpo = new JPanel(new GridBagLayout());
        corpo.setBackground(FUNDO);
        corpo.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        corpo.add(cartao);

        janela.setTitle(titulo + " | RanGO");
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janela.add(topo, BorderLayout.NORTH);
        janela.add(corpo, BorderLayout.CENTER);
        return cartao;
    }

    static void adicionarCampo(JPanel painel, String nome, JTextField entrada) {
        JLabel rotulo = new JLabel(nome);
        rotulo.setLabelFor(entrada);
        rotulo.setAlignmentX(JComponent.LEFT_ALIGNMENT);
        rotulo.setForeground(TEXTO);
        painel.add(rotulo);
        painel.add(Box.createVerticalStrut(4));
        campo(entrada);
        entrada.setAlignmentX(JComponent.LEFT_ALIGNMENT);
        painel.add(entrada);
        painel.add(Box.createVerticalStrut(10));
    }

    static JPanel acoes(JButton... botoes) {
        JPanel painel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));
        painel.setOpaque(false);
        painel.setAlignmentX(JComponent.LEFT_ALIGNMENT);
        for (JButton botao : botoes) {
            painel.add(botao);
        }
        return painel;
    }

    static void finalizar(JFrame janela, JButton principal) {
        janela.getRootPane().setDefaultButton(principal);
        janela.pack();
        janela.setMinimumSize(janela.getSize());
        janela.setLocationRelativeTo(null);
    }
}
