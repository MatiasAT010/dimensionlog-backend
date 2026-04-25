package com.dimensionlog.controller;

import com.dimensionlog.entity.Character;
import com.dimensionlog.service.CharacterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/character")
@CrossOrigin(origins = "*")
public class CharacterController {

    @Autowired
    private CharacterService characterService;

    @GetMapping
    public ResponseEntity<?> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String species,
            @RequestParam(required = false) String gender,
            @RequestParam(defaultValue = "1") int page) {

        Map<String, Object> result = characterService.getAll(name, status, species, gender, page);

        if (result == null) {
            return ResponseEntity.status(404).body(Map.of("error", "There is nothing here"));
        }

        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        Optional<Character> character = characterService.getById(id);

        if (character.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("error", "Character not found"));
        }

        return ResponseEntity.ok(character.get());
    }
}
