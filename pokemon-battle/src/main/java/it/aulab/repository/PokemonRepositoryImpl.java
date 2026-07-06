package it.aulab.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import it.aulab.models.Battle;

@Repository("PokemonRepository")
public class PokemonRepositoryImpl implements PokemonRepository {

    @Autowired
    private Battle battle;

    @Override
    public Battle getBattle() {
        return battle;
    }

    @Override
    public void setBattle(Battle battle) {
        this.battle = battle;
    }
}