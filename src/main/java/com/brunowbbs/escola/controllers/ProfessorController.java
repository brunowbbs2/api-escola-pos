package com.brunowbbs.escola.controllers;

import com.brunowbbs.escola.entities.ProfessorEntity;
import com.brunowbbs.escola.repositories.ProfessorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorRepository repository;

    public ProfessorController(ProfessorRepository repository){
        this.repository = repository;
    }

    @PostMapping
    public ProfessorEntity cadastrar(@RequestBody ProfessorEntity body){
        return this.repository.save(body);
    }

    @GetMapping
    public List<ProfessorEntity> getAll(){
        return this.repository.findAll();
    }
}
