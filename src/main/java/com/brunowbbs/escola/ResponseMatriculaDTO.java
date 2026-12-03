package com.brunowbbs.escola;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResponseMatriculaDTO {
    private Long id_disciplina;
    private Long id_aluno;
    private String message;
}
