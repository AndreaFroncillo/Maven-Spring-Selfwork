package it.aulab;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import it.aulab.services.PokemonService;

public class App {

    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        PokemonService pokemonService = context.getBean("PokemonService", PokemonService.class);

        pokemonService.startBattle();
    }
}