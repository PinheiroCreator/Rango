package Controle;

import Persistencia.EstabelecimentoDAO;
import java.io.Console;
import java.util.Arrays;

public class AtivarSenhaEstabelecimento {

    public static void main(String[] args) throws Exception {
        Console console = System.console();
        if (console == null) {
            System.out.println("Execute este comando em um terminal.");
            return;
        }

        String cnpj = console.readLine("CNPJ do estabelecimento: ");
        if (cnpj == null || cnpj.isBlank()) {
            return;
        }
        char[] senha = console.readPassword("Nova senha: ");
        if (senha == null) {
            return;
        }

        try {
            if (senha.length == 0) {
                System.out.println("Informe uma senha.");
                return;
            }
            if (new EstabelecimentoDAO().ativarSenha(cnpj.trim(), new String(senha))) {
                System.out.println("Senha ativada. O estabelecimento já pode entrar.");
            } else {
                System.out.println("Nenhum estabelecimento sem senha foi encontrado para esse CNPJ.");
            }
        } finally {
            Arrays.fill(senha, '\0');
        }
    }
}
