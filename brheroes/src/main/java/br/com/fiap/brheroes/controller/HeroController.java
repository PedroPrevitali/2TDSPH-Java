package br.com.fiap.brheroes.controller;

import br.com.fiap.brheroes.model.Hero;
import br.com.fiap.brheroes.services.HeroService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("heroes")
@Slf4j
public class HeroController {

    @Autowired
    private HeroService service;

    @GetMapping
    public List<Hero> listAll(){
        return service.getAllHeroes();
    }

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public Hero createHero(@RequestBody Hero hero){
        return service.addHero(hero);
    }
}
