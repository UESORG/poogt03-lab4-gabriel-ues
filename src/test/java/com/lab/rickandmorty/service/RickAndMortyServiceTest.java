package com.lab.rickandmorty.service;

import com.lab.rickandmorty.dto.CharacterDTO;
import com.lab.rickandmorty.dto.CharacterResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RickAndMortyServiceTest {

    @Mock
    private RestTemplate restTemplate;

    private RickAndMortyService service;

    @BeforeEach
    void setUp() {
        service = new RickAndMortyService(restTemplate, "https://rickandmortyapi.com/api");
    }

    @Test
    void obtenerPersonajes_retornaListaSimplificada() {
        CharacterDTO rick = new CharacterDTO(1, "Rick Sanchez", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/1.jpeg");
        CharacterDTO morty = new CharacterDTO(2, "Morty Smith", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/2.jpeg");

        CharacterResponseDTO mockResponse = new CharacterResponseDTO();
        mockResponse.setResults(List.of(rick, morty));

        when(restTemplate.getForObject("https://rickandmortyapi.com/api/character", CharacterResponseDTO.class))
                .thenReturn(mockResponse);

        List<CharacterDTO> resultado = service.obtenerPersonajes();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Rick Sanchez", resultado.get(0).getName());
        verify(restTemplate, times(1)).getForObject("https://rickandmortyapi.com/api/character", CharacterResponseDTO.class);
    }

    @Test
    void obtenerPersonajePorId_retornaPersonaje() {
        CharacterDTO rick = new CharacterDTO(1, "Rick Sanchez", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/1.jpeg");

        when(restTemplate.getForObject("https://rickandmortyapi.com/api/character/1", CharacterDTO.class))
                .thenReturn(rick);

        CharacterDTO resultado = service.obtenerPersonajePorId(1);

        assertNotNull(resultado);
        assertEquals(1, resultado.getId());
        assertEquals("Rick Sanchez", resultado.getName());
        verify(restTemplate, times(1)).getForObject("https://rickandmortyapi.com/api/character/1", CharacterDTO.class);
    }

    @Test
    void obtenerPersonajePorId_lanzaNotFoundCuandoNoExiste() {
        when(restTemplate.getForObject("https://rickandmortyapi.com/api/character/9999", CharacterDTO.class))
                .thenThrow(HttpClientErrorException.create(HttpStatus.NOT_FOUND, "Not Found", null, null, null));

        assertThrows(HttpClientErrorException.NotFound.class, () -> service.obtenerPersonajePorId(9999));
    }
}
