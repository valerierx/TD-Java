package eu.valerierx.td.game.people;

import java.util.Objects;

public class Player {
    private int score;
    private final String name;
    public static int nombreDeJoueurs = 0;
    /**
     * @param name
     */
    public Player(String name) {
        nombreDeJoueurs++;
        this.score = 0;
        this.name = name;
    }

    public Player() {
        nombreDeJoueurs++;
        this.score = 0;
        this.name = "Player" + nombreDeJoueurs;
    }


    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return score
     */
    public Integer getScore() {
        return this.score;
    }

    /**
     * @param score
     */
    public void addScore(Integer score) {
        this.score = Math.max(this.score + score, 0);
    }

    @Override
    public String toString() {
        return this.score + ((this.score <= 1) ? " pt": " pts");
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Player p && this.name.equalsIgnoreCase(p.getName());
    }
}