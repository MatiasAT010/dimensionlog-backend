package com.dimensionlog.service;

import com.dimensionlog.entity.Character;
import com.dimensionlog.repository.CharacterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CharacterService {

    @Autowired
    private CharacterRepository characterRepository;

    private static final int PAGE_SIZE = 5;

    private static final List<Map<String, Object>> characters = List.of(
        buildChar(1, "Rick Sanchez", "Alive", "Human", "", "Male", "Earth (C-137)", "Citadel of Ricks", "https://rickandmortyapi.com/api/character/avatar/1.jpeg", List.of("https://rickandmortyapi.com/api/episode/1", "https://rickandmortyapi.com/api/episode/2"), "2017-11-04T18:48:46.250Z"),
        buildChar(2, "Morty Smith", "Alive", "Human", "", "Male", "unknown", "Citadel of Ricks", "https://rickandmortyapi.com/api/character/avatar/2.jpeg", List.of("https://rickandmortyapi.com/api/episode/1", "https://rickandmortyapi.com/api/episode/2"), "2017-11-04T18:50:21.651Z"),
        buildChar(3, "Summer Smith", "Alive", "Human", "", "Female", "Earth (Replacement Dimension)", "Earth (Replacement Dimension)", "https://rickandmortyapi.com/api/character/avatar/3.jpeg", List.of("https://rickandmortyapi.com/api/episode/6"), "2017-11-04T19:09:56.428Z"),
        buildChar(4, "Beth Smith", "Alive", "Human", "", "Female", "Earth (Replacement Dimension)", "Earth (Replacement Dimension)", "https://rickandmortyapi.com/api/character/avatar/4.jpeg", List.of("https://rickandmortyapi.com/api/episode/6"), "2017-11-04T19:22:43.665Z"),
        buildChar(5, "Jerry Smith", "Alive", "Human", "", "Male", "Earth (Replacement Dimension)", "Earth (Replacement Dimension)", "https://rickandmortyapi.com/api/character/avatar/5.jpeg", List.of("https://rickandmortyapi.com/api/episode/6", "https://rickandmortyapi.com/api/episode/7"), "2017-11-04T19:26:56.301Z"),
        buildChar(6, "Abadango Cluster Princess", "Alive", "Alien", "", "Female", "Abadango", "Abadango", "https://rickandmortyapi.com/api/character/avatar/6.jpeg", List.of("https://rickandmortyapi.com/api/episode/27"), "2017-11-04T19:50:28.250Z"),
        buildChar(7, "Abradolf Lincler", "unknown", "Human", "Genetic experiment", "Male", "Earth (Replacement Dimension)", "Testicle Monster Dimension", "https://rickandmortyapi.com/api/character/avatar/7.jpeg", List.of("https://rickandmortyapi.com/api/episode/10", "https://rickandmortyapi.com/api/episode/11"), "2017-11-04T19:59:25.955Z"),
        buildChar(8, "Adjudicator Rick", "Dead", "Human", "", "Male", "unknown", "Citadel of Ricks", "https://rickandmortyapi.com/api/character/avatar/8.jpeg", List.of("https://rickandmortyapi.com/api/episode/28"), "2017-11-04T20:03:34.737Z"),
        buildChar(9, "Agency Director", "Dead", "Human", "", "Male", "Earth (Replacement Dimension)", "Earth (Replacement Dimension)", "https://rickandmortyapi.com/api/character/avatar/9.jpeg", List.of("https://rickandmortyapi.com/api/episode/24"), "2017-11-04T20:06:54.976Z"),
        buildChar(10, "Alan Rails", "Dead", "Human", "Superhuman", "Male", "unknown", "Interdimensional Cable", "https://rickandmortyapi.com/api/character/avatar/10.jpeg", List.of("https://rickandmortyapi.com/api/episode/25"), "2017-11-04T20:19:09.017Z")
    );

    public Map<String, Object> getAll(String name, String status, String species, String gender, int page) {
        List<Map<String, Object>> filtered = characters.stream()
            .filter(c -> name == null || ((String) c.get("name")).toLowerCase().contains(name.toLowerCase()))
            .filter(c -> status == null || c.get("status").equals(status))
            .filter(c -> species == null || c.get("species").equals(species))
            .filter(c -> gender == null || c.get("gender").equals(gender))
            .collect(Collectors.toList());

        int totalPages = (int) Math.ceil((double) filtered.size() / PAGE_SIZE);
        if (totalPages == 0) totalPages = 1;

        if (page > totalPages) return null;

        int start = (page - 1) * PAGE_SIZE;
        List<Map<String, Object>> results = filtered.subList(start, Math.min(start + PAGE_SIZE, filtered.size()));

        Map<String, Object> info = new LinkedHashMap<>();
        info.put("count", filtered.size());
        info.put("pages", totalPages);
        info.put("next", page < totalPages ? "http://localhost:8080/api/character?page=" + (page + 1) : null);
        info.put("prev", page > 1 ? "http://localhost:8080/api/character?page=" + (page - 1) : null);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("info", info);
        response.put("results", results);

        return response;
    }

    public Optional<Character> getById(Integer id) {
        return characterRepository.findById(id);
    }

    private static Map<String, Object> buildChar(int id, String name, String status, String species,
            String type, String gender, String originName, String locationName,
            String image, List<String> episode, String created) {
        Map<String, Object> c = new LinkedHashMap<>();
        c.put("id", id);
        c.put("name", name);
        c.put("status", status);
        c.put("species", species);
        c.put("type", type);
        c.put("gender", gender);
        c.put("origin", Map.of("name", originName, "url", ""));
        c.put("location", Map.of("name", locationName, "url", ""));
        c.put("image", image);
        c.put("episode", episode);
        c.put("url", "https://rickandmortyapi.com/api/character/" + id);
        c.put("created", created);
        return c;
    }
}
