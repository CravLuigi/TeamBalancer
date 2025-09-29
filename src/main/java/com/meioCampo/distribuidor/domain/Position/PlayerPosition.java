package com.meioCampo.distribuidor.domain.Position;

import com.meioCampo.distribuidor.domain.Player.Player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PlayerPosition {
    private String position;
    private List<Player> players;

    public PlayerPosition(String position) {
        this.position = position;
        this.players = new ArrayList<>();
    }

    public void addPlayer(Player p) {
        players.add(p);
        // Ordena sempre que adiciona
        players.sort(Comparator.comparingDouble(Player::getOverall).reversed());
    }

    public String getPosition() { return position; }
    public List<Player> getPlayers() { return players; }

    private int currentIndex = 0;
    public void resetPointer() {
        currentIndex = 0;
    }

    public Player getNextPlayer() {
        if (currentIndex < players.size()) {
            Player p = players.get(currentIndex);
            currentIndex++;
            return p;
        } else {
            return null;
        }
    }

}
