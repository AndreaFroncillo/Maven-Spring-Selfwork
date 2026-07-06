package it.aulab.models;

import java.util.List;
import it.aulab.PokemonType;

public class Pokemon {

    private String name;
    private PokemonType type;
    private int health;
    private List<Move> moves;

    public Pokemon(String name, PokemonType type, int health, List<Move> moves) {
        this.name = name;
        this.type = type;
        this.health = health;
        this.moves = moves;
    }

    public void attack(Pokemon enemy, Move move) {
        int finalDamage = calculateDamage(enemy, move);

        System.out.println(name + " usa " + move.getName() + "!");
        enemy.receiveDamage(finalDamage);

        System.out.println(enemy.getName() + " subisce " + finalDamage + " danni.");
        System.out.println("Vita rimasta di " + enemy.getName() + ": " + enemy.getHealth());
        System.out.println();
    }

    private int calculateDamage(Pokemon enemy, Move move) {
        double multiplier = 1.0;

        if (move.getType() == PokemonType.FIRE && enemy.getType() == PokemonType.GRASS) {
            multiplier = 2.0;
            System.out.println("È superefficace!");
        } else if (move.getType() == PokemonType.FIRE && enemy.getType() == PokemonType.WATER) {
            multiplier = 0.5;
            System.out.println("Non è molto efficace...");
        } else if (move.getType() == PokemonType.WATER && enemy.getType() == PokemonType.FIRE) {
            multiplier = 2.0;
            System.out.println("È superefficace!");
        } else if (move.getType() == PokemonType.WATER && enemy.getType() == PokemonType.GRASS) {
            multiplier = 0.5;
            System.out.println("Non è molto efficace...");
        } else if (move.getType() == PokemonType.GRASS && enemy.getType() == PokemonType.WATER) {
            multiplier = 2.0;
            System.out.println("È superefficace!");
        } else if (move.getType() == PokemonType.GRASS && enemy.getType() == PokemonType.FIRE) {
            multiplier = 0.5;
            System.out.println("Non è molto efficace...");
        } else if (move.getType() == PokemonType.ELECTRIC && enemy.getType() == PokemonType.WATER) {
            multiplier = 2.0;
            System.out.println("È superefficace!");
        } else if (move.getType() == PokemonType.ELECTRIC && enemy.getType() == PokemonType.GRASS) {
            multiplier = 0.5;
            System.out.println("Non è molto efficace...");
        }

        return (int) (move.getDamage() * multiplier);
    }

    public void receiveDamage(int damage) {
        this.health -= damage;

        if (this.health < 0) {
            this.health = 0;
        }
    }

    public boolean isAlive() {
        return health > 0;
    }

    public String getName() {
        return name;
    }

    public PokemonType getType() {
        return type;
    }

    public int getHealth() {
        return health;
    }

    public List<Move> getMoves() {
        return moves;
    }
}