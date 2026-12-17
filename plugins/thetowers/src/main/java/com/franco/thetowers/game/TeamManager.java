package com.franco.thetowers.game;

import java.util.ArrayList;

import org.bukkit.Bukkit;
import org.bukkit.Location;

public class TeamManager {

    private final Team redTeam;
    private final Team blueTeam;

    public TeamManager() {
        this.redTeam = new Team("red", new ArrayList<>(), 0, new Location(Bukkit.getWorld("the_towers"), 181.546, 131, 28.490));
        this.blueTeam = new Team("blue", new ArrayList<>(), 0, new Location(Bukkit.getWorld("the_towers"), 181.546, 131, 28.490));
    }

    public Team getRedTeam() {
        return redTeam;
    }

    public Team getBlueTeam() {
        return blueTeam;
    }
}
