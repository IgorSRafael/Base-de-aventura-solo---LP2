import java.util.Scanner;

import personagem.Personagem;
//import aventureiro.Aventureiro;
//import missao.Missao;


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Iniciar o jogo
        System.out.println("=== INÍCIO DO JOGO ===");
        System.out.print("Informe seu nome, bravo guerreiro(a): ");

        String nome = scanner.nextLine();

        // Criar o personagem
        Personagem p1 = new Personagem(nome, 200);
        // !!!! Melhor que energia seria o personagem ter XP e vida

        System.out.println(p1);

        // Instanciar o NPC aventureiro
        // Ele começará oferecendo uma missão de tutorial.
        // O jogador poderá aceitar ou recusar.

        scanner.close();
    }
}