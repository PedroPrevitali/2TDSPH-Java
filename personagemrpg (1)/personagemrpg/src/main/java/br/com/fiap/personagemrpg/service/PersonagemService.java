package br.com.fiap.personagemrpg.service;

import br.com.fiap.personagemrpg.dto.CharacterRequest;
import br.com.fiap.personagemrpg.entity.Personagem;
import br.com.fiap.personagemrpg.entity.ClassePersonagem;
import br.com.fiap.personagemrpg.repository.PersonagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonagemService {

    @Autowired
    private PersonagemRepository repository;

    public Personagem salvar(CharacterRequest dto) {
        Personagem personagem = new Personagem();

        // Era pra ter alimentando a classe com os dados do DTO do @Data mas n ta indo
        personagem.setName(dto.name());
        personagem.setEmail(dto.email());
        personagem.setAge(dto.age());
        personagem.setLevel(dto.level());
        personagem.setHp(dto.hp());
        personagem.setCreatedAt(dto.createdAt());
        personagem.setCharacterCode(dto.characterCode());

        // Converter a String do DTO para o Enum da Entity
        personagem.setCharacterClass(ClassePersonagem.valueOf(dto.characterClass().toUpperCase()));

        return repository.save(personagem);
    }
}
