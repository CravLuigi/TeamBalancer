package com.meioCampo.distribuidor.service.TeamDistributor;
import com.meioCampo.distribuidor.domain.Player.Player;
import com.meioCampo.distribuidor.domain.Position.PlayerPosition;
import com.meioCampo.distribuidor.service.TeamDistributor.DistributorPosition;
import com.meioCampo.distribuidor.service.TeamDistributor.TeamMaker;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class TeamDistributor {
    DistributorPosition distributionPosition = new DistributorPosition();
    public void organizePlayersByScore(List<Player> jogadores) {
        jogadores.sort(Comparator.comparingDouble(Player::getOverall).reversed());

    }
    public void printingPlayers(List<Player> jogadores) {
        for (Player p : jogadores) {
            System.out.println(p.getName() + " - " + p.getPosition() + " - " + p.getOverall());
        }
    }

    public void organizeByPosition(List<Player> jogadores){
        distributionPosition.distributingToRespectivePosition(jogadores);
    }

    //so pra teste, tirar essa classe dps
    public void printingList(List<Player> jogadores){
        for (Player player : jogadores)
            System.out.println(player.getName() + " - " + player.getOverall());
    }

    public void printAllPositionAndPlayers(){
        Map<String, PlayerPosition> positions = distributionPosition.getPlayerPositionMap();
            for (Map.Entry<String, PlayerPosition> entry : positions.entrySet()){
                String positionName = entry.getKey();
                PlayerPosition playerPosition = entry.getValue();
                System.out.println("##Position " + positionName);
                for (Player p : playerPosition.getPlayers()){
                    System.out.println(" - " + p.getName() + " - " + p.getOverall());
                }
            }
        }
    public void teamMakerMaker(List<Player> jogadores){
        TeamMaker teamMaker = new TeamMaker();
        teamMaker.TeamMaker(jogadores, distributionPosition);
    }

}
