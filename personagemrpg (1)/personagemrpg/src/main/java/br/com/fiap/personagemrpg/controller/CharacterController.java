package br.com.fiap.personagemrpg.controller;

import br.com.fiap.personagemrpg.dto.CharacterRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/characters")
public class CharacterController {

    @PostMapping
    public ResponseEntity<String> createCharacter(@RequestBody @Valid CharacterRequest request) {
        // Se chegar aqui, os dados já foram validados
        return ResponseEntity.ok("Personagem " + request.name() + " criado com sucesso!");
    }
}
