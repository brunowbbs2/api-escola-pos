package com.brunowbbs.escola.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.lang.annotation.Documented;

//@Documented

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "professores")
public class ProfessorEntity {

    @Id
    private String id;

    private String nome;
}
