package personagem;

import java.util.Objects;
import recompensa.Recompensa;

/**
 * Representa a personagem do jogo.
 *
 * <p>Cada personagem possui um nome, quantidade de vida e experiência.
 * A experiência aumenta realizando as missões do jogo.
 * A vida diminui se o personagem for atacado e aumenta caso ele descanse ou consuma algo.
 *
 * <p>A classe também armazena um contador com a quantidade de personagens criados.
 */
public class Personagem {

    // == Atributos da classe Personagem

    /** Nome do personagem que não pode ser nulo nem vazio. */
    private final String nome;

    /** Quantidade de vida. */
    private int vida;

    /** Quantidade de experiência. */
    private int experiencia;

    /** Quantidade de vida máxima. */
    private static int vidaMaxima;

    /** Quantidade de personagens criados. */
    private static int totalCriados;

    // == Construtores da classe personagem

    /**
     * Cria uma personagem com o nome informado, 200 de vida e 0 de experiência.
     *
     * @param nome nome da personagem.
     * @throws NullPointerException tratamento para nome não informado, nulo.
     * @throws IllegalArgumentException tratamento para nome sem caracteres.
     */
    public Personagem(String nome) {
        this(nome, 200, 0);
    }

    /**
     * Cria uma personagem com o nome, quantidade de vida e experiência informados.
     *
     * @param nome nome da personagem.
     * @param vida quantidade inicial de vida da personagem.
     * @param experiencia quantidade inicial de experiencia da personagem.
     * @throws NullPointerException tratamento para nome não informado, nulo.
     * @throws IllegalArgumentException tratamento para nome sem caracteres, tipo "".
     * @throws IllegalArgumentException tratamento para energia negativa informada.
     */
    public Personagem(String nome, int vida, int experiencia) {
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
        energia += recompensa.getenergia();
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
    public int getenergia() { return energia; }

    /**
     * Retorna a quantidade total de personagens criados.
     *
     * @return número total de personagens criados
     */
    public static int getTotalCriados() { return totalCriados; }
}
