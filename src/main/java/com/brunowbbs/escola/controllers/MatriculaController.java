package com.brunowbbs.escola.controllers;

import com.brunowbbs.escola.RequestMatriculaDTO;
import com.brunowbbs.escola.ResponseMatriculaDTO;
import com.brunowbbs.escola.entities.AlunoEntity;
import com.brunowbbs.escola.entities.DisciplinaEntity;
import com.brunowbbs.escola.repositories.AlunoRepository;
import com.brunowbbs.escola.repositories.DisciplinaRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/matricula")
public class MatriculaController {


    public AlunoRepository alunoRepository;
    public DisciplinaRepository disciplinaRepository;

    public MatriculaController(AlunoRepository alunoRepository, DisciplinaRepository disciplinaRepository){
        this.alunoRepository = alunoRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    @PostMapping
    public ResponseMatriculaDTO create(@RequestBody RequestMatriculaDTO body){
        AlunoEntity alunoExistente = this.alunoRepository.findById(body.getId_aluno()).orElseThrow(()-> new RuntimeException("Aluno não encontrado!"));

        DisciplinaEntity disciplinaEntity = this.disciplinaRepository.findById(body.getId_disciplina()).orElseThrow(()-> new RuntimeException("Disciplina não encontrado!"));

        alunoExistente.getDisciplinas().add(disciplinaEntity);

        this.alunoRepository.save(alunoExistente);

        return new ResponseMatriculaDTO(disciplinaEntity.getId(), alunoExistente.getId(), "Matricula concluida com sucesso!");

    }


}
