package com.brunowbbs.escola.controllers;

import com.brunowbbs.escola.entities.AlunoEntity;
import com.brunowbbs.escola.repositories.AlunoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoRepository repository;

    public AlunoController(AlunoRepository repository){
        this.repository = repository;
    }

    @GetMapping
    public List<AlunoEntity> getAll(){
        return this.repository.findAll();
    }

    @PostMapping
    public AlunoEntity create(@RequestBody AlunoEntity body){
        return this.repository.save(body);
    }

}
