package org.example;

public class Test {
    public static void main(String[] args) {
        HagenGames hg = new HagenGames();
        ObjectWars game = hg.buyGame();
        game.playGame();
        //game.update(); Teilaufgabe a) Änderung zu:
        hg.updateGame(game);
        game.playGame();
    }
}
