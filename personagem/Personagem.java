package personagem;

import java.util.Objects;
import recompensa.Recompensa;

/**
 * Representa um personagem do jogo.
 *
 * <p>Cada personagem possui um nome e uma quantidade de energia.
 * A energia aumenta se descansar ou receber uma recompensa.
 * A energia diminui se o personagem for atacado.
 *
 * <p>A classe também armazena um contador com a quantidade de personagens criados.
 */
public class Personagem {

    // == Atributos da classe Personagem

    /** Nome do personagem que não pode ser nulo nem vazio. */
    private final String nome;

    /** Quantidade de energia do personagem. */
    private int energia;

    /** Quantidade de personagens criados. */
    private static int totalCriados;


    // == Construtores da classe personagem

    /**
     * Cria um personagem com o nome informado e 100 pontos de energia como padrão.
     *
     * @param nome nome do personagem.
     * @throws NullPointerException tratamento para nome não informado, nulo.
     * @throws IllegalArgumentException tratamento para nome sem caracteres, tipo "".
     */
    public Personagem(String nome) {
        this(nome, 100);
    }

    /**
     * Cria um personagem com o nome e a quantidade de energia informados.
     *
     * @param nome nome do personagem.
     * @param energia quantidade inicial de energia do personagem.
     * @throws NullPointerException tratamento para nome não informado, nulo.
     * @throws IllegalArgumentException tratamento para nome sem caracteres, tipo "".
     * @throws IllegalArgumentException tratamento para energia negativa informada.
     */
    public Personagem(String nome, int energia) {
        this.nome = Objects.requireNonNull(nome, "nome obrigatório").trim();

        if (this.nome.isEmpty()) {
            throw new IllegalArgumentException("nome não pode ficar vazio");
        }

        if (energia < 0) {
            throw new IllegalArgumentException("energia não pode ser negativa");
        }

        this.energia = energia;
        totalCriados++;
    }

    // == Métodos

    /**
     * Recupera 10 pontos de energia do personagem.
     */
    public void descansar() {
        energia += 10;
    }

    /**
     * Atribuir recomenpensa à energia do personagem.
     *
     * @param recompensa recompensa ganha pelo personagem.
     * @throws NullPointerException tratamento para recompensa nula.
     */
    public void receber(Recompensa recompensa) {
        Objects.requireNonNull(recompensa, "recompensa obrigatória");
        energia += recompensa.getEnergia();
    }

    /**
     * Retorna o nome e a energia do personagem em texto.
     *
     * @return nome e energia do personagem
     */
    @Override
    public String toString() {
        return "%s (%d de energia)".formatted(nome, energia);
    }

    // == getters

    /**
     * Retorna o nome do personagem.
     *
     * @return nome do personagem
     */
    public final String getNome() { return nome; }

    /**
     * Retorna a quantidade atual de energia.
     *
     * @return energia atual
     */
    public int getEnergia() { return energia; }

    /**
     * Retorna a quantidade total de personagens criados.
     *
     * @return número total de personagens criados
     */
    public static int getTotalCriados() { return totalCriados; }
}
