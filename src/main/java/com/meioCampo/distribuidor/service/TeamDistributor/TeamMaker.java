package com.meioCampo.distribuidor.service.TeamDistributor;

import com.meioCampo.distribuidor.domain.Player.Player;
import com.meioCampo.distribuidor.domain.Position.PlayerPosition;
import com.meioCampo.distribuidor.domain.Team.Team;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class TeamMaker {
        public void TeamMaker(List<Player> jogadores, DistributorPosition distributor){
            Team time1 = new Team();
            Team time2 = new Team();
            List<UUID> onTeamPlayers = new ArrayList<>();
            //DistributorPosition distributor = new DistributorPosition();
            //supõe-se que a lista esta ordenada aqui, da pra botar o metodo de organizar a lista aqui dps
            jogadores.sort(Comparator.comparingDouble(Player::getOverall).reversed());

            for (Player player : jogadores){//pega a classe baseada na string do player position no hashmap, key value e tal
                PlayerPosition currentPosition = distributor.getPlayerPositionMap().get(player.getPosition());
                if(!onTeamPlayers.contains(player.getId())) {
                    Player currentPlayer = currentPosition.getNextPlayer();
                    if (currentPlayer == null) continue;
                    //pega o jogador atual pela lista de posições
                    if (time1.getOverallScore() <= time2.getOverallScore()) {
                        time1.addPlayerToTeam(currentPlayer);
                        onTeamPlayers.add(currentPlayer.getId());
                        //adiciona o jogador a lista do time 1, e salv o jogador na lista OnTeamPlayers
                        currentPlayer = currentPosition.getNextPlayer();
                        if (currentPlayer != null){
                            time2.addPlayerToTeam(currentPlayer);
                        onTeamPlayers.add((currentPlayer.getId()));}
                        //adiciona o jogador seguinte ao outro time
                    } else {
                        time2.addPlayerToTeam(currentPlayer);
                        onTeamPlayers.add(currentPlayer.getId());
                        //adiciona o jogador a lista do time 1, e salv o jogador na lista OnTeamPlayers
                        currentPlayer = currentPosition.getNextPlayer();
                        if (currentPlayer != null) {
                        time1.addPlayerToTeam(currentPlayer);
                        onTeamPlayers.add((currentPlayer.getId()));}
                        //adiciona o jogador seguinte ao outro time
                    }
                }
            }

            System.out.println("Time 1 formado");
            time1.printPlayersOfTeam();

            System.out.println("Team 2 formado");
            time2.printPlayersOfTeam();
    }
}

/*(List<Player> jogadores) {
        for (Player p : jogadores) */



//le o jogador 1, com maior ponto, adiciona ao time 1
//player maior nota(adicionar ponteiro a lista principal tambem)
//time 1 add posição, lista_posição_jogador add to lista 1
//ponteiro move pro seguinte na lista_posição_jogador e lista_por nota(se a posição for diferente, especialmente)
//lista_posição_jogador add to time 2 //ai o ponteiro_da_posiçao pula pro proximo
//ponteiro pula de posição, le jogador e adiciona a equipe que tem menos ponto
//depois, adiciona a outra equipe que n recebeu jogador
//processo se repete até ter 0 jogadores
//1.variavel que le se cada equipe recebeu um jogador daquela posição
//2.variaveis que leem a pontuação de cada equipe(total de score points
//3.variavel que le o jogador atual
//4.depois que cada equipe recebeu um jogador, ele vai para o proximo do hashmap
//5.repete as posições até acabarem e volta para a primeira
//6.retorna a lista