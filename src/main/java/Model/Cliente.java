package Model;

public class Cliente extends Usuario {

    private String endereco;

    public Cliente(long id, String cpf, String nome, String email, String telefone) {
        super(id, cpf, nome, email, telefone);
    }

    public Cliente() {
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
