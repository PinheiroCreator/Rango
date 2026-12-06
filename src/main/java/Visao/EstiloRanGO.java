package Visao;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;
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

    static void usarNimbus(Logger logger) {
        try {
            UIManager.setLookAndFeel(NimbusLookAndFeel.class.getName());
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException erro) {
            logger.log(Level.SEVERE, "Não foi possível iniciar o Nimbus.", erro);
        }
    }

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
        janela.setTitle(titulo + " | RanGO");
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        return formulario(janela.getContentPane(), titulo, orientacao);
    }

    static JPanel formulario(Container conteudo, String titulo, String orientacao) {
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

        conteudo.add(topo, BorderLayout.NORTH);
        conteudo.add(corpo, BorderLayout.CENTER);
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
