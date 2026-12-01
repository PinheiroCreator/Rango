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
