package com.meioCampo.distribuidor.domain.Player;

import com.meioCampo.distribuidor.domain.Player.Player;

import com.meioCampo.distribuidor.domain.Team.Team;

import com.meioCampo.distribuidor.domain.Position.*;

import java.util.*;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Player {
    private UUID id;
    private String name;
    private double overall;
    private String position;



    public void setPosition(String position) {
        this.position = (position == null) ? null : position.toLowerCase();
    }
}