package com.lab.rickandmorty.controller;

import com.lab.rickandmorty.dto.CharacterDTO;
import com.lab.rickandmorty.service.RickAndMortyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@RestController
@RequestMapping("/api/rickandmorty")
public class RickAndMortyController {

    private final RickAndMortyService rickAndMortyService;

    public RickAndMortyController(RickAndMortyService rickAndMortyService) {
        this.rickAndMortyService = rickAndMortyService;
    }

    @GetMapping("/personajes")
    public ResponseEntity<List<CharacterDTO>> listarPersonajes() {
        try {
            return ResponseEntity.ok(rickAndMortyService.obtenerPersonajes());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/personajes/{id}")
    public ResponseEntity<CharacterDTO> obtenerPersonajePorId(@PathVariable int id) {
        try {
            CharacterDTO personaje = rickAndMortyService.obtenerPersonajePorId(id);
            if (personaje == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(personaje);
        } catch (HttpClientErrorException.NotFound e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
