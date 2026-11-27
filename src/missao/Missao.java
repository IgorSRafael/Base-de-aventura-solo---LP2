package missao;

import java.util.Objects;

/**
 * Classe que representa uma missão que pode ser realizada pelo jogador.
 *
 * <p>Cada missão possui um título, uma recompensa e um estado
 * de concluída ou não.</p>
 *
 * <p>Por padrão, uma missão oferece uma recompensa de
 * 10 pontos de experiência.</p>
 */
public class Missao {

    // == Atributos da classe Missão

    /** Título da missão */
    private final String titulo; 

    /** Recompensa fornecida ao concluir a missão */
    private final Recompensa recompensa;

    /** Andamento da missão */
    private EstadoMissao estado;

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
        this(titulo, new Recompensa(10));
    }

    /**
     * Cria uma missão com um título e uma recompensa dada.
     *
     * @param titulo título da missão.
     * @param recompensa recompensa que será recebida ao concluir a missão.
     *
     * @throws NullPointerException tratamento para título nulo.
     * @throws IllegalArgumentException tratamento para título vazio.
     */
    public Missao(String titulo, Recompensa recompensa) {
        
        /* Condição: título da missão não pode ser nulo ou sem caracteres 
        *  e recompensa não pode ser nula.   
        */
        this.titulo = Objects.requireNonNull(titulo, "título obrigatório").trim();
        
        if (this.titulo.isEmpty()) {
            throw new IllegalArgumentException(
                "título da missão não pode ficar vazio."
            );
        }

        this.recompensa = Objects.requireNonNull(
            recompensa,
            "recompensa obrigatória"
        );

        this.estado = EstadoMissao.PENDENTE;
    }

    // == Métodos da classe Missao

    /**
     * Inicia a missão aceita pelo personagem.
     *
     * <p>Ao iniciar uma missão, seu estado é Em_ANDAMENTO.</p>
     *
     * @throws IllegalStateException se a missão já tiver sido iniciada ou concluída, retornar erro.
     */
    public void iniciar() {
        /* Condição: missão só pode ser iniciada se estiver pendente */
        if (estado != EstadoMissao.PENDENTE) {
            throw new IllegalStateException("a missão não pode ser iniciada.");
        }
        estado = EstadoMissao.EM_ANDAMENTO;
    }

    /**
     * Conclui a missão realizada pelo personagem.
     *
     * <p>Ao concluir uma missão, seu estado torna-se CONCLUIDO.</p>
     *
     * @throws IllegalStateException se a missão não estiver em andamento, retornar erro.
     */
    public void concluir() {
        /* Condição: missão só pode ser concluída se estiver em andamento */
        if (estado != EstadoMissao.EM_ANDAMENTO) {
            throw new IllegalStateException(
                "missão não está em andamento"
            );
        }
        estado = EstadoMissao.CONCLUIDA;
    }

    /**
     * Retorna o título da missão.
     *
     * @return título da missão.
     */
    public final String getTitulo() { return titulo; }

    /**
     * Verifica se a missão já foi concluída.
     *
     * @return Verdadeiro se a missão estiver concluída e falso, caso contrário.
     */
    public EstadoMissao getEstado() { return estado; }

    /**
     * Retorna a recompensa que o personagem receberá ao concluir a missão.
     * 
     * @return recompensa da missão.
     */
    public Recompensa getRecompensa() { return recompensa; }
}
