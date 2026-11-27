package org.example;

public final class ObjectWars implements Playable {//Teilaufgabe b) Implementation eines Interfaces und Teilaufgabe
    //d) final bei der Klasse, damit kann nicht geerbt werden
    private double version = 1.0;
    public void playGame() {
        System.out.println("Running ObjectWars, Version " + version);
    }
    public void update() {
        version = version + 0.1;
    }
}
