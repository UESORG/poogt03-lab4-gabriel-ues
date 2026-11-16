package com.lab.rickandmorty.service;

import com.lab.rickandmorty.dto.CharacterDTO;
import com.lab.rickandmorty.dto.CharacterResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class RickAndMortyService {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public RickAndMortyService(
            RestTemplate restTemplate,
            @Value("${rickandmorty.api.base-url:https://rickandmortyapi.com/api}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<CharacterDTO> obtenerPersonajes() {
        String url = baseUrl + "/character";
        CharacterResponseDTO response = restTemplate.getForObject(url, CharacterResponseDTO.class);
        if (response == null || response.getResults() == null) {
            throw new RuntimeException("Respuesta invalida del servicio externo");
        }
        return response.getResults();
    }

    public CharacterDTO obtenerPersonajePorId(int id) {
        String url = baseUrl + "/character/" + id;
        return restTemplate.getForObject(url, CharacterDTO.class);
    }
}
