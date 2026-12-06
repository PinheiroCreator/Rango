package Model;

public class Estabelecimento {

    private long id;
    private Endereco endereco;
    private String cnpj;
    private String nomeFantasia;
    private String razaoSocial;
    private String telefone;
    private String descricao;
    private boolean aberto;
    private CategoriaEstabelecimento categoria;

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public long getId() {
        return id;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isAberto() {
        return aberto;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setAberto(boolean aberto) {
        this.aberto = aberto;
    }

    public String getCnpj () {return cnpj;}

    public void setCnpj (String cnpj) {this.cnpj = cnpj;}

    public CategoriaEstabelecimento getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaEstabelecimento categoria) {
        this.categoria = categoria;
    }


    public Estabelecimento (long id, String nomeFantasia, String razaoSocial, String telefone, String descricao, boolean aberto, CategoriaEstabelecimento categoria, String cnpj) {

        this.id = id;
        this.nomeFantasia = nomeFantasia;
        this.razaoSocial = razaoSocial;
        this.telefone = telefone;
        this.descricao = descricao;
        this.aberto = aberto;
        this.categoria = categoria;
        this.cnpj = cnpj;
    }
    
    
    
    
}
