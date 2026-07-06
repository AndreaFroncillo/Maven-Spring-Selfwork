package it.aulab.repository;

import it.aulab.models.Battle;

public interface PokemonRepository {

    Battle getBattle();

    void setBattle(Battle battle);
}