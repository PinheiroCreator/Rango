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
