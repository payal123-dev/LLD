package Entity;

import enums.Color;

public class Player {
    private String playerName;
    private Color playingSide;

    public Player(String playerName, Color playingSide) {
        this.playerName = playerName;
        this.playingSide = playingSide;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Color getPlayingSide() {
        return playingSide;
    }
}
