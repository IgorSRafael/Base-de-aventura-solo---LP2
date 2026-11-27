package inventario;

import item.Item;
import java.util.ArrayList;
import java.util.List;

/** Classe que representa o inventário */
public class Inventario {

    //== Atributos do inventario

    /** Uma lista que armazena objetos do tipo Item */
    private final List<Item> itens;

    //== Construtor

    /** Inicializa a lista de itens */
    public Inventario() {
        this.itens = new ArrayList<>();
    }

    //== Métodos do inventario

    /** Adicionar item ao inventario */
    public void adicionarItem(Item item) {
        
        /** Condição: não pode adicionar item nulo */
        if (item == null) {
            throw new IllegalArgumentException("Item inválido.");
        }

        itens.add(item);
    }

    /** Remover item do inventario */
    public void removerItem(Item item) {
        
        /** Condição: não pode remover item nulo
         *  e o item deve existir no inventario
         */
        if (item == null || !itens.remove(item)) {
            throw new IllegalArgumentException("Item não encontrado.");
        }

        itens.remove(item);
    }

    /** Verificar se possui determinado item */
    public boolean possuiItem(Item item) {
        return itens.contains(item);
    }

    /** Retornar uma cópia da lista de itens para evitar manipulação externa */
    public List<Item> getItens() { return new ArrayList<>(itens); }

    /** Retorna a quantidade de itens da lista */
    public int quantidadeItens() { return itens.size(); }
}