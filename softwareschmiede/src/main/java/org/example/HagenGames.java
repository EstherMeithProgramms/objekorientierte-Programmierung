package org.example;

public class HagenGames {
    public ObjectWars buyGame() {
        return new ObjectWars();
    }
    public void updateGame(Playable objectWars){//Teilaufgabe a) und c) Interface als Datentyp
        ((ObjectWars)objectWars).update(); //Teilaufgabe c) Casting
    }
}
