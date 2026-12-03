package com.brunowbbs.escola.controllers;

import com.brunowbbs.escola.entities.DisciplinaEntity;
import com.brunowbbs.escola.repositories.DisciplinaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/disciplinas")
public class DisciplinaController {
    private final DisciplinaRepository repository;

    public DisciplinaController(DisciplinaRepository repository){
        this.repository = repository;
    }

    @GetMapping
    public List<DisciplinaEntity> getAll(){
        return this.repository.findAll();
    }

    @PostMapping
    public DisciplinaEntity create(@RequestBody DisciplinaEntity body){
        return this.repository.save(body);
    }

}
