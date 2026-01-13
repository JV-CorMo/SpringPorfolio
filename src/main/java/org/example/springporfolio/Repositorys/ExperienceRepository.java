package org.example.springporfolio.Repositorys;

import org.example.springporfolio.Models.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExperienceRepository extends JpaRepository<Experience, Integer> {
}
