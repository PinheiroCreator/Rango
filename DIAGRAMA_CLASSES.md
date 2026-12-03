# Diagrama de classes do RanGO

O diagrama mostra as classes do domínio e as relações usadas no login, nos cadastros e na finalização do carrinho. Os pacotes seguem a estrutura do código Java. As telas aparecem pelo papel que desempenham nesses fluxos, com os componentes Swing e os métodos de acesso a campos omitidos para facilitar a leitura.

```mermaid
classDiagram
    direction LR

    namespace Visao {
        class PagInicial
        class PagPedidos
        class PagLogin
        class CadastroCliente
        class CadastroProprietario
        class PagHannaSushi
        class TelaLoja
        class PagCarrinho
    }

    namespace Controle {
        class UsuarioControle {
            +cadastrarCliente(nome, cpf, email, telefone, senha)
            +autenticar(email, senha) boolean
        }
        class EstabelecimentoControle {
            +incluirEstabelecimento(cnpj, nomeFantasia, razaoSocial, telefone, descricao, categoria, aberto)
        }
        class CarrinhoControle {
            +adicionar(Produto produto)
            +diminuir(Produto produto)
            +remover(Produto produto)
            +getTotal() BigDecimal
            +finalizar() Pedido
        }
        class Senha
    }

    namespace Model {
        class Usuario {
            -long id
            -String cpf
            -String nome
            -String email
            -String telefone
        }
        class Cliente {
            -String endereco
        }
        class Proprietario
        class Endereco {
            -long id
            -String rua
            -String numero
            -String bairro
            -String cidade
            -String estado
            -String cep
            -String complemento
        }
        class Estabelecimento {
            -long id
            -String cnpj
            -String nomeFantasia
            -String razaoSocial
            -String telefone
            -String descricao
            -boolean aberto
            -CategoriaEstabelecimento categoria
        }
        class CategoriaEstabelecimento {
            <<enumeration>>
        }
        class Carrinho {
            +adicionar(Produto produto)
            +diminuir(Produto produto)
            +remover(Produto produto)
            +getItens() List~Item~
            +getTotal() BigDecimal
            +finalizar() BigDecimal
        }
        class Produto["Carrinho.Produto"] {
            <<enumeration>>
        }
        class Item["Carrinho.Item"]
        class Pedido {
            -long id
            -String loja
            -BigDecimal total
            -List~Item~ itens
        }
    }

    namespace Persistencia {
        class IClienteCRUD {
            <<interface>>
        }
        class IEstabelecimentoCRUD {
            <<interface>>
        }
        class ClienteDAO
        class EstabelecimentoDAO
        class PedidoDAO {
            +incluir(Pedido pedido) long
        }
        class conexaoBD {
            +getConexao() Connection$
        }
    }

    Usuario <|-- Cliente
    Usuario <|-- Proprietario
    Estabelecimento --> "0..1" CategoriaEstabelecimento : categoria
    Carrinho --> "0..*" Produto : mantém quantidades
    Carrinho ..> Item : cria ao listar
    Item --> "1" Produto : produto
    Pedido --> "0..*" Item : itens

    UsuarioControle --> "1" IClienteCRUD
    UsuarioControle ..> Cliente : cria
    UsuarioControle ..> Senha
    EstabelecimentoControle --> "1" IEstabelecimentoCRUD
    EstabelecimentoControle ..> Estabelecimento : cria
    CarrinhoControle *-- "1" Carrinho
    CarrinhoControle ..> Pedido : cria
    CarrinhoControle ..> PedidoDAO : salva

    IClienteCRUD <|.. ClienteDAO
    IEstabelecimentoCRUD <|.. EstabelecimentoDAO
    ClienteDAO ..> Cliente
    EstabelecimentoDAO ..> Estabelecimento
    PedidoDAO ..> Pedido
    ClienteDAO ..> conexaoBD
    EstabelecimentoDAO ..> conexaoBD
    PedidoDAO ..> conexaoBD

    PagInicial ..> PagPedidos : abre
    PagInicial ..> PagLogin : abre
    PagPedidos ..> PagHannaSushi : abre
    PagLogin ..> CadastroCliente : abre
    PagHannaSushi ..> PagCarrinho : abre
    TelaLoja ..> PagCarrinho : abre
    PagLogin --> "1" UsuarioControle
    CadastroCliente --> "1" UsuarioControle
    CadastroProprietario --> "1" EstabelecimentoControle
    PagHannaSushi --> "1" CarrinhoControle
    TelaLoja --> "1" CarrinhoControle
    PagCarrinho --> "1" CarrinhoControle
    PagLogin ..> ClienteDAO : instancia
    CadastroCliente ..> ClienteDAO : instancia
    CadastroProprietario ..> EstabelecimentoDAO : instancia
```
