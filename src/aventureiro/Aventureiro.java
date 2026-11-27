package aventureiro;

import inventario.Inventario;
import missao.Missao;
import missao.Recompensa;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Classe que representa o personagem jogável aventureiro
 * que terá tarefas a serem realizadas para ganhar experiência e itens.
 */
public class Aventureiro {
    
    // ==  Atributos da classe Aventureiro

    /** Nome do aventureiro */
    private final String nome;
    /** Vida atual do aventureiro */
    private int vida;
    /** Experiência do aventureiro */
    private int experiencia;

    /** Os itens que o aventureiro possui disponíveis */
    private Inventario inventario;
    /** As missões que o aventureiro possui para serem  feitas */
    private  List<Missao> missoes;

    // == Contrutores da classe Aventureiro

    /**
     * Cria um aventureiro com o nome passado como parâmetro.
     * 
     * @param nome nome do aventureiro.
     * @throws NullPointerException se o nome for nulo.
     * @throws IllegalArgumentException se o nome for vazio.
     */
    public Aventureiro(String nome) {
        
        /* Condição: nome do aventureiro não pode ser nulo ou vazio */
        this.nome = Objects.requireNonNull(
            nome, 
            "nome obrigatório"
        ).trim();
        if(this.nome .isEmpty()) {
            throw new IllegalArgumentException(
                "nome precisa ter algum caractere"
            );
        }

        this.vida = 100;
        this.experiencia = 0;
        this.inventario = new Inventario();
        this.missoes = new ArrayList<>();

    }

    // ==  Metódos da classe Aventureiro

    /**
     * Adiciona uma missão à lista de missões do aventureiro.
     * 
     * @param missao missão a ser adicionada.
     * @throws NullPointerException se a missão for nula.
     */
    public void adicionarMissao(Missao missao) {

        /* Condição: missão não pode ser nula ou já existente */
        Objects.requireNonNull(missao, "missão obrigatória não informada.");
        // !! Depois melhorar essa condição de missão existente
        if (missoes.contains(missao)) {
            throw new IllegalArgumentException(
                "missão já adicionada ao aventureiro."
            );
        }
        missoes.add(missao);
    }

    /**
     * Iniciar uma das missões da lista do aventureiro.
     * 
     * @param missao missão a ser iniciada.
     * @throws NullPointerException se a missão for nula.
     */
    public void iniciarMissao(Missao missao) {

        /* Condição: missão não pode ser nula ou não existente */
        Objects.requireNonNull(missao, "missão obrigatória não informada.");
        if (!missoes.contains(missao)) {
            throw new IllegalArgumentException(
                "missão não encontrada."
            );
        }
        missao.iniciar();
    }

    /**
     * Concluir uma das missões da lista do aventureiro e atribuir as recompensas.
     * 
     * @param missao missão a ser iniciada. 
     * 
     */
    public void concluirMissao(Missao missao) {
        
        /* Condição: missão não pode ser nula ou não existente */
        Objects.requireNonNull(missao, "missão obrigatória não informada.");
        if (!missoes.contains(missao)) {
            throw new IllegalArgumentException(
                "Essa missão não pertence ao aventureiro."
            );
        }

        missao.concluir();

        Recompensa recompensa = missao.getRecompensa();
        receberExperiencia(recompensa.getExperiencia());

        if (recompensa.getItem() != null) {
            inventario.adicionarItem(recompensa.getItem());
        }
    }

    /**
     * Receber experiência ao concluir uma missão
     * 
     * @param quantidade quantidade de experiência a ser recebida pela conclusão da missão.
     */
    public void receberExperiencia(int quantidade) {

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                "Quantidade de experiência inválida."
            );
        }

        experiencia += quantidade;
    }

    /**
     *  Receber dano
     */
    public void receberDano(int quantidade) {
        
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Dano inválido.");
        }

        vida = Math.max(0, vida - quantidade);
    }

    /**
     * recuperar vida
     * 
     * @param quantidade
     */
    public void recuperarVida(int quantidade) {

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                "Quantidade de recuperação inválida."
            );
        }

        vida = Math.min(100, vida + quantidade);
    }

    public final String getNome() {
        return nome;
    }
    public final int getVida() {
        return vida;
    }
    public final int getExperiencia() {
        return experiencia;
    }
    public final Inventario getInventario() {
        return inventario;
    }
    public final List<Missao> getMissoes() {
        return new ArrayList<>(missoes);
    }

}