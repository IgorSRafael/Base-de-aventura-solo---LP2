
package main;

import aventureiro.Aventureiro;
import item.Item;
import item.TipoItem;
import item.Raridade;
import missao.Missao;
import missao.Recompensa;

public class Main {

    public static void main(String[] args) {

        // Criando o aventureiro
        Aventureiro aventureiro = new Aventureiro("Inayê");

        // Criando um item
        Item espada = new Item(
            "Espada de Ferro",
            TipoItem.ARMA,
            Raridade.INCOMUM
        );

        // Criando a recompensa
        Recompensa recompensa = new Recompensa(100, espada);

        // Criando uma missão
        Missao missao = new Missao(
            "Encontrar a espada perdida",
            recompensa
        );

        // Associando a missão ao aventureiro
        aventureiro.adicionarMissao(missao);

        // Iniciando e concluindo a missão
        aventureiro.iniciarMissao(missao);
        aventureiro.concluirMissao(missao);

        // Exibindo os resultados
        System.out.println("Aventureiro: " + aventureiro.getNome());
        System.out.println("Experiência: " + aventureiro.getExperiencia());
        System.out.println("Itens: " + aventureiro.getInventario().quantidadeItens());
    }
}
