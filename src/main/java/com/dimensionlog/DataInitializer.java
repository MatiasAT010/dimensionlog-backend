package com.dimensionlog;

import com.dimensionlog.entity.Character;
import com.dimensionlog.repository.CharacterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CharacterRepository characterRepository;

    @Override
    public void run(String... args) {
        if (characterRepository.count() > 0) return;

        characterRepository.saveAll(List.of(
            new Character(1, "Rick Sanchez", "Alive", "Human", "", "Male", "Earth (C-137)", "Citadel of Ricks", "https://rickandmortyapi.com/api/character/avatar/1.jpeg", "https://rickandmortyapi.com/api/character/1", "2017-11-04T18:48:46.250Z", List.of("https://rickandmortyapi.com/api/episode/1", "https://rickandmortyapi.com/api/episode/2")),
            new Character(2, "Morty Smith", "Alive", "Human", "", "Male", "unknown", "Citadel of Ricks", "https://rickandmortyapi.com/api/character/avatar/2.jpeg", "https://rickandmortyapi.com/api/character/2", "2017-11-04T18:50:21.651Z", List.of("https://rickandmortyapi.com/api/episode/1", "https://rickandmortyapi.com/api/episode/2")),
            new Character(3, "Summer Smith", "Alive", "Human", "", "Female", "Earth (Replacement Dimension)", "Earth (Replacement Dimension)", "https://rickandmortyapi.com/api/character/avatar/3.jpeg", "https://rickandmortyapi.com/api/character/3", "2017-11-04T19:09:56.428Z", List.of("https://rickandmortyapi.com/api/episode/6")),
            new Character(4, "Beth Smith", "Alive", "Human", "", "Female", "Earth (Replacement Dimension)", "Earth (Replacement Dimension)", "https://rickandmortyapi.com/api/character/avatar/4.jpeg", "https://rickandmortyapi.com/api/character/4", "2017-11-04T19:22:43.665Z", List.of("https://rickandmortyapi.com/api/episode/6")),
            new Character(5, "Jerry Smith", "Alive", "Human", "", "Male", "Earth (Replacement Dimension)", "Earth (Replacement Dimension)", "https://rickandmortyapi.com/api/character/avatar/5.jpeg", "https://rickandmortyapi.com/api/character/5", "2017-11-04T19:26:56.301Z", List.of("https://rickandmortyapi.com/api/episode/6", "https://rickandmortyapi.com/api/episode/7")),
            new Character(6, "Abadango Cluster Princess", "Alive", "Alien", "", "Female", "Abadango", "Abadango", "https://rickandmortyapi.com/api/character/avatar/6.jpeg", "https://rickandmortyapi.com/api/character/6", "2017-11-04T19:50:28.250Z", List.of("https://rickandmortyapi.com/api/episode/27")),
            new Character(7, "Abradolf Lincler", "unknown", "Human", "Genetic experiment", "Male", "Earth (Replacement Dimension)", "Testicle Monster Dimension", "https://rickandmortyapi.com/api/character/avatar/7.jpeg", "https://rickandmortyapi.com/api/character/7", "2017-11-04T19:59:25.955Z", List.of("https://rickandmortyapi.com/api/episode/10", "https://rickandmortyapi.com/api/episode/11")),
            new Character(8, "Adjudicator Rick", "Dead", "Human", "", "Male", "unknown", "Citadel of Ricks", "https://rickandmortyapi.com/api/character/avatar/8.jpeg", "https://rickandmortyapi.com/api/character/8", "2017-11-04T20:03:34.737Z", List.of("https://rickandmortyapi.com/api/episode/28")),
            new Character(9, "Agency Director", "Dead", "Human", "", "Male", "Earth (Replacement Dimension)", "Earth (Replacement Dimension)", "https://rickandmortyapi.com/api/character/avatar/9.jpeg", "https://rickandmortyapi.com/api/character/9", "2017-11-04T20:06:54.976Z", List.of("https://rickandmortyapi.com/api/episode/24")),
            new Character(10, "Alan Rails", "Dead", "Human", "Superhuman", "Male", "unknown", "Interdimensional Cable", "https://rickandmortyapi.com/api/character/avatar/10.jpeg", "https://rickandmortyapi.com/api/character/10", "2017-11-04T20:19:09.017Z", List.of("https://rickandmortyapi.com/api/episode/25"))
        ));

        System.out.println("Personajes insertados en la base de datos");
    }
}
