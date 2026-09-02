package recompensa;

/**
 * Representa a recompensa que o personagem pode receber.
 * 
 * <p>Cada recompensa possui um nome e a quantiddade de energia ganha ao concluí-la.
 */
public class Recompensa {
    
    // == Atributos da classe Recompensa
    
    /** Nome da recompensa */
    private String nome;

    /** Quantidade de energia fornecida ao concluir a missão */
    private int energia;

    // == Construtores da classe Recompensa

    /**
     * 
     * @param nome
     */
    public Recompensa(String nome) {
        this(nome, 10);
    }
    /**
     * 
     * @param nome
     * @param energia
     */
    public Recompensa(String nome, int energia) {
        this.nome = nome;
        this.energia = energia;
    }

    // == Métodos da classe Recompensa

    public int atribuir() { return energia; }

    public void entregar() {
        System.out.println(
            "Recompensa recebida: " + energia + "x " + nome
        );
    }

    // == getters
    public final int getEnergia() { return energia; }
}