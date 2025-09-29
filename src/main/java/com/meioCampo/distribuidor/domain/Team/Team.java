package com.meioCampo.distribuidor.domain.Team;

import com.meioCampo.distribuidor.domain.Player.Player;
import com.meioCampo.distribuidor.domain.Position.PlayerPosition;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Team{
    private String name;
    private List<Player> players = new ArrayList<>();
    private double overallScore;
    private UUID id;

    public void addPlayerToTeam(Player player){
        players.add(player);
        overallScore = overallScore + player.getOverall();
        //o jogador aqui vai ir para a lista desse time
    }
    public void printPlayersOfTeam(){
        for (Player p : players){
                System.out.println(" - " + p.getName() + " - " + p.getOverall());
            }
        }

    }


