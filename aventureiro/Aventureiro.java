package aventureiro;

import missao.Missao;
import inventario.Inventario;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Classe que representa o personagem NPC, o aventureiro
 * que terá tarefas a serem realizadas pelo personagem principal.
 * 
 * 
 * Aventureiro
 */
public class Aventureiro {
    
    // ==  Atributos da classe Aventureiro

    /** Nome do aventureiro */
    private final String nome;

    /** Os itens que o aventureiro possui disponíveis */
    private final Inventario inventario;

    /** As missões que o aventureiro possui para serem  feitas */
    private final List<Missao> missoes;

    // == Contrutores da classe Aventureiro
    public Aventureiro(String nome) {
        // Atribuir e tratar nome nulo passado ou nome sem caractere
        this.nome = Objects.requireNonNull(
            nome, 
            "nome obrigatório"
        ).trim();
        if(this.nome .isEmpty()) {
            throw new IllegalArgumentException(
                "nome precisa ter algum caractere"
            );
        }
        
        this.inventario = new Inventario();
        this.missoes = new ArrayList<>();

    }

}
