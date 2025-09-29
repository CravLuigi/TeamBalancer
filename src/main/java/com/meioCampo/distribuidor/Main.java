package com.meioCampo.distribuidor;
import java.util.*;

import com.meioCampo.distribuidor.service.TeamDistributor.DistributorPosition;
import com.meioCampo.distribuidor.service.TeamDistributor.TeamDistributor;
import com.meioCampo.distribuidor.domain.Player.Player;
import com.meioCampo.distribuidor.domain.Position.PlayerPosition;

public class Main {
    public static void main(String[] args) {
        List<Player> jogadores = new ArrayList<>();

        jogadores.add(new Player(UUID.randomUUID(), "Paulo Gabriel", 100, "Knight"));
        jogadores.add(new Player(UUID.randomUUID(), "Fernando", 95, "Paw"));
        jogadores.add(new Player(UUID.randomUUID(), "Jimin", 50, "Bishop"));
        jogadores.add(new Player(UUID.randomUUID(), "Jackson", 55, "Knight"));
        jogadores.add(new Player(UUID.randomUUID(), "Jungkook", 52, "Bishop"));
        jogadores.add(new Player(UUID.randomUUID(), "Kaique", 62, "Paw"));
        jogadores.add(new Player(UUID.randomUUID(), "Mauricio", 70, "Rook"));
        jogadores.add(new Player(UUID.randomUUID(), "José", 92, "Rook"));
        jogadores.add(new Player(UUID.randomUUID(), "Gumball", 8, "Knight"));
        jogadores.add(new Player(UUID.randomUUID(), "Nicolas", 65, "King"));
        jogadores.add(new Player(UUID.randomUUID(), "Suga", 25, "Bishop"));
        jogadores.add(new Player(UUID.randomUUID(), "Darwin", 22, "King"));
        jogadores.add(new Player(UUID.randomUUID(), "Taeyeon", 30, "Knight"));


        TeamDistributor printer = new TeamDistributor();
        printer.organizePlayersByScore(jogadores);
        printer.printingPlayers(jogadores);
        printer.organizeByPosition(jogadores);
        printer.printAllPositionAndPlayers();
        printer.teamMakerMaker(jogadores);

    } }
