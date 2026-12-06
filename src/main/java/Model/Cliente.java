package Model;

public class Cliente extends Usuario {

    private Endereco endereco;

    public Cliente(long id, String cpf, String nome, String email, String telefone) {
        super(id, cpf, nome, email, telefone);
    }

    public Cliente() {
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
