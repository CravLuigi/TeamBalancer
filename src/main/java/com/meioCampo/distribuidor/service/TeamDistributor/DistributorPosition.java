package com.meioCampo.distribuidor.service.TeamDistributor;

import com.meioCampo.distribuidor.domain.Player.Player;


import com.meioCampo.distribuidor.domain.Position.PlayerPosition;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DistributorPosition {
    private Map<String, PlayerPosition> playerPositionMap = new HashMap<>();

    public void distributingToRespectivePosition(List<Player> jogadores){
        for (Player jogadorAtual : jogadores) {
            positionAdd(jogadorAtual);
        }
    }


    private void positionAdd(Player jogador){
        String positioning = jogador.getPosition();
        if (!playerPositionMap.containsKey(positioning)) {
            playerPositionMap.put(positioning, new PlayerPosition(positioning));
        }
        PlayerPosition currentPlayerPosition = playerPositionMap.get(positioning);
        currentPlayerPosition.addPlayer(jogador);
    }

    public Map<String, PlayerPosition> getPlayerPositionMap() {
        return playerPositionMap;
    }
}
