package it.aulab;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import it.aulab.models.Battle;
import it.aulab.models.Move;
import it.aulab.models.Pokemon;

@Configuration
@ComponentScan("it.aulab")
public class AppConfig {

    @Bean
    public Move thunderbolt() {
        return new Move("Fulmine", PokemonType.ELECTRIC, 40);
    }

    @Bean
    public Move quickAttack() {
        return new Move("Attacco Rapido", PokemonType.NORMAL, 20);
    }

    @Bean
    public Move flamethrower() {
        return new Move("Lanciafiamme", PokemonType.FIRE, 40);
    }

    @Bean
    public Move scratch() {
        return new Move("Graffio", PokemonType.NORMAL, 15);
    }

    @Bean
    public Pokemon pikachu() {
        return new Pokemon(
                "Pikachu",
                PokemonType.ELECTRIC,
                100,
                List.of(thunderbolt(), quickAttack())
        );
    }

    @Bean
    public Pokemon charmander() {
        return new Pokemon(
                "Charmander",
                PokemonType.FIRE,
                100,
                List.of(flamethrower(), scratch())
        );
    }

    @Bean
    public Battle battle() {
        return new Battle(pikachu(), charmander());
    }
}