package it.aulab.models;

public class Battle {

    private Pokemon pokemonOne;
    private Pokemon pokemonTwo;

    public Battle(Pokemon pokemonOne, Pokemon pokemonTwo) {
        this.pokemonOne = pokemonOne;
        this.pokemonTwo = pokemonTwo;
    }

    public void start() {
        System.out.println("Inizia la battaglia!");
        System.out.println(pokemonOne.getName() + " VS " + pokemonTwo.getName());
        System.out.println();

        pokemonOne.attack(pokemonTwo, pokemonOne.getMoves().get(0));

        if (pokemonTwo.isAlive()) {
            pokemonTwo.attack(pokemonOne, pokemonTwo.getMoves().get(0));
        }

        if (pokemonOne.isAlive()) {
            pokemonOne.attack(pokemonTwo, pokemonOne.getMoves().get(1));
        }

        if (pokemonTwo.isAlive()) {
            pokemonTwo.attack(pokemonOne, pokemonTwo.getMoves().get(1));
        }

        printWinner();
    }

    private void printWinner() {
        System.out.println("Battaglia terminata!");

        if (pokemonOne.getHealth() > pokemonTwo.getHealth()) {
            System.out.println("Vincitore: " + pokemonOne.getName());
        } else if (pokemonTwo.getHealth() > pokemonOne.getHealth()) {
            System.out.println("Vincitore: " + pokemonTwo.getName());
        } else {
            System.out.println("Pareggio!");
        }
    }
}