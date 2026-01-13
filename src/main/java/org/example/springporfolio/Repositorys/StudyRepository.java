package org.example.springporfolio.Repositorys;

import org.example.springporfolio.Models.Study;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudyRepository extends JpaRepository<Study, Integer> {
}
