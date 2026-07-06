package it.aulab.models;

import it.aulab.PokemonType;

public class Move {

    private String name;
    private PokemonType type;
    private int damage;

    public Move(String name, PokemonType type, int damage) {
        this.name = name;
        this.type = type;
        this.damage = damage;
    }

    public String getName() {
        return name;
    }

    public PokemonType getType() {
        return type;
    }

    public int getDamage() {
        return damage;
    }
}