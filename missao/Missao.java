package missao;

import java.util.Objects;

import estadosMissao.EstadosMissao;
import recompensa.Recompensa;

/**
 * Classe que representa uma missão que pode ser realizada pelo personagem.
 *
 * <p>Cada missão possui um título, uma recompensa e um estado
 * de concluída ou não.</p>
 *
 * <p>Por padrão, uma missão oferece uma recompensa de
 * 10 pontos de experiência.</p>
 */
public class Missao {

    // == Atributos da classe Missão

    /** Título da missão. */
    private final String titulo; 

    /** Recompensa fornecida ao concluir a missão. */
    private final Recompensa recompensa;

    /** Estado de concluída da missão. */
    private EstadosMissao estado;

    // == Construtores da classe Missao

    /**
     * Cria uma missão com uma recompensa padrão de
     * 10 pontos de experiência.
     *
     * @param titulo título da missão
     *
     * @throws NullPointerException tratar título null
     * @throws IllegalArgumentException tratar título vazio
     */
    public Missao(String titulo) {
        this(titulo, new Recompensa("Experiência", 10));
    }

    /**
     * Cria uma missão com um título e uma recompensa dada.
     *
     * @param titulo título da missão
     * @param recompensa recompensa que será recebida ao concluir a missão
     *
     * @throws NullPointerException tratar título nulo
     * @throws IllegalArgumentException tratar título vazio
     */
    public Missao(String titulo, Recompensa recompensa) {
        this.titulo = Objects.requireNonNull(titulo, "título obrigatório").trim();

        if (this.titulo.isEmpty()) {
            throw new IllegalArgumentException(
                "título não pode ficar vazio"
            );
        }

        this.recompensa = Objects.requireNonNull(
            recompensa,
            "recompensa obrigatória"
        );

        this.estado = EstadosMissao.DISPONIVEL;
    }

    // == Métodos da classe Missao

    /**
     * Inicia a missão aceita pelo personagem.
     *
     * <p>Ao iniciar uma missão, seu estado torna-se Realizando.</p>
     *
     * @throws IllegalStateException se a missão já tiver sido concluída
     */
    public void iniciar() {
        if (estado != EstadosMissao.DISPONIVEL) {
            throw new IllegalStateException("a missão já foi concluída");
        }
        estado = EstadosMissao.REALIZANDO;
    }

    /**
     * Conclui a missão aceita e realizada pelo personagem.
     *
     * <p>Ao concluir uma missão, seu estado torna-se CONCLUIDO.</p>
     *
     * @throws IllegalStateException se a missão já tiver sido concluída
     */
    public void concluir() {
        if (estado != EstadosMissao.REALIZANDO) {
            throw new IllegalStateException(
                "missão não está em andamento"
            );
        }
        estado = EstadosMissao.CONCLUIDA;
    }

    // == getters

    /**
     * Retorna o título da missão.
     *
     * @return título da missão
     */
    public final String getTitulo() { return titulo; }

    /**
     * Verifica se a missão já foi concluída.
     *
     * @return Verdadeiro se a missão estiver concluída e
     *         falso, caso contrário.
     */
    public EstadosMissao getEstado() {
        return estado;
    }
}
