package com.intens.hr.repository;

import com.intens.hr.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    List<Candidate> findByNameContainingIgnoreCase(String name);

    @Query("SELECT DISTINCT c FROM Candidate c JOIN c.skills s WHERE s.name IN :skillNames")
    List<Candidate> findCandidatesBySkillNames(@Param("skillNames") List<String> skillNames);
}
