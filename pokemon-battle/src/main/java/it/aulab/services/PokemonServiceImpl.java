package it.aulab.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import it.aulab.repository.PokemonRepository;

@Component("PokemonService")
public class PokemonServiceImpl implements PokemonService {

    @Autowired
    private PokemonRepository repository;

    @Override
    public void startBattle() {
        repository.getBattle().start();
    }
}