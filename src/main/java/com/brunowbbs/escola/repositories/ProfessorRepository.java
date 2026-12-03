package com.brunowbbs.escola.repositories;

import com.brunowbbs.escola.entities.ProfessorEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProfessorRepository extends MongoRepository<ProfessorEntity, String> {
}
