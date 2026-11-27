package missao;

import item.Item;

/**
 * Representa a recompensa que o personagem pode receber.
 * 
 * <p>Cada recompensa possui uma quantidade de experiência obrigatória e um item opcional fornecidos ao concluir uma missão.</p>
 */
public class Recompensa {
    
    // == Atributos da classe Recompensa

    /** Quantidade de experiência obrigatoriamente fornecida ao concluir a missão */
    private final int experiencia;
    /** Item que pode ser dado como recompensa ao concluir uma missão */
    private final Item item;

    // == Construtores da classe Recompensa

    /**
     * Recompensa somente com experiência
     * 
     * @param experiencia que representa a experiência que será fornecida ao concluir a missão
     */
    public Recompensa(int experiencia) {
        this(experiencia, null);
    }

    /**
     * 
     * Recompensa com experiência e item
     * 
     * @param experiencia experiência fornecida ao concluir a missão
     * @param item item fornecido ao concluir a missão
     */
    public Recompensa(int experiencia, Item item) {

        /* Condição: experiência não pode ser negativa ou zero */
        if (experiencia <= 0) {
            throw new IllegalArgumentException("Experiência deve ser positiva.");
        }

        this.experiencia = experiencia;
        this.item = item;
    }

    // == Métodos da classe Recompensa

    public int getExperiencia() { return experiencia; }
    public Item getItem() { return item; }
}