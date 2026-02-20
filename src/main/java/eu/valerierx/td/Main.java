package eu.valerierx.td;

import eu.valerierx.td.game.people.Player;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Player alice = new Player("Alice");
        Player bob = new Player("Bob");

        System.out.println("Nombre de joueurs: " + Player.nombreDeJoueurs);
        System.out.println("Alice: " + alice.getName());
        System.out.println("Bob: " + bob.getName());

        System.out.println(alice);
        System.out.println(bob);

        alice.addScore(1);
        bob.addScore(100);

        System.out.println(alice);
        System.out.println(bob);

        bob.addScore(-200);
        System.out.println(bob);
        System.out.println(alice.equals("alice"));
        System.out.println(alice.equals(new Player("BOB")));
        System.out.println(bob == new Player("BOB"));

        Player player5 = new Player();

        System.out.println(player5.getName());
        System.out.println("Nombre de joueurs: " + Player.nombreDeJoueurs);


    }
}
