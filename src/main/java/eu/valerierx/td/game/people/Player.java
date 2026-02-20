package eu.valerierx.td.game.people;

/**
 * Classe joueur, doté d'un score et d'un nom.
 * Possibilité de voir le nombre total de joueurs ayant été instanciés
 */
public class Player {
    private int score;
    private final String name;
    public static int nombreDeJoueurs = 0;
    /**
     * Initialise un joueur en lui attribuant un nom personnalisé
     * @param name Nom du joueur
     */
    public Player(String name) {
        nombreDeJoueurs++;
        this.score = 0;
        this.name = name;
    }

    /**
     * Initialise un joueur avec un nom par défaut
     */
    public Player() {
        nombreDeJoueurs++;
        this.score = 0;
        this.name = "Player" + nombreDeJoueurs;
    }

    /**
     * Obtient le nom du joueur
     * @return nom du joueur
     */
    public String getName() {
        return this.name;
    }

    /**
     * Obtient le score du joueur
     * @return Entier naturel, score du joueur
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Ajout/retrait de points au joueur
     * Est mis à zéro si l'on retire un nombre supérieur au score de points
     * @param score entier relatif, contient le nombre de points à ajouter/retirer
     * @see Player
     */
    public void addScore(int score) {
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