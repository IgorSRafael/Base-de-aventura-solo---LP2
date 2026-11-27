package item;

/** Classe que representa um item no jogo */
public class Item {

    //== Atributos do item

    /** Nome do item */
    private String nome;
    /** Tipo do item */
    private TipoItem tipo;
    /** Raridade do item */
    private Raridade raridade;

    //== Construtor do item

    /** Constrói um novo item com os atributos especificados */
    public Item(String nome, TipoItem tipo, Raridade raridade) {
        
        /** Condição: nome não pode ser nulo ou vazio 
         *  tipo e raridade obrigatórios, não podem ser nulos.
        */
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome inválido.");
        }
        if (tipo == null || raridade == null) {
            throw new IllegalArgumentException("Tipo e raridade são obrigatórios.");
        }

        this.nome = nome;
        this.tipo = tipo;
        this.raridade = raridade;
    }

    //== Métodos do item

    public String getNome() { return nome; }
    public TipoItem getTipo() { return tipo; }
    public Raridade getRaridade() { return raridade; }

    @Override
    public String toString() {
        return nome + " [" + tipo + " - " + raridade + "]";
    }
}