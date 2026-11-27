package org.example;

public enum Planet {
    MERKUR(0),
    VENUS(0),
    ERDE(1),
    MARS(2),
    JUPITER(115),
    SATURN(293),
    URANUS(29),
    NEPTUN(16);

    private final int numberOfMoons;

    Planet(int numberOfMoons){
        this.numberOfMoons=numberOfMoons;
    }
    public int getNumberOfMoons(){
        return numberOfMoons;
    }

    public boolean isCloserToSunThan(Planet other){
        return this.ordinal()<other.ordinal();
    }
}
