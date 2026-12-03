package com.brunowbbs.escola;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RequestMatriculaDTO {

    private Long id_aluno;
    private Long id_disciplina;
}
