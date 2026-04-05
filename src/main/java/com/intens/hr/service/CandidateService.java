package com.intens.hr.service;

import com.intens.hr.model.Candidate;
import com.intens.hr.model.Skill;
import com.intens.hr.repository.CandidateRepository;
import com.intens.hr.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CandidateService {

    @Autowired
    CandidateRepository candidateRepo;

    @Autowired
    SkillRepository skillRepo;

    public List<Candidate> getAll() {
        return candidateRepo.findAll();
    }

    public Candidate getById(Long id) {
        return candidateRepo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public Candidate save(Candidate c) {
        return candidateRepo.save(c);
    }

    public Candidate update(Long id, Candidate updated) {
        Candidate c = getById(id);
        c.setName(updated.getName());
        c.setDateOfBirth(updated.getDateOfBirth());
        c.setContactNumber(updated.getContactNumber());
        c.setEmail(updated.getEmail());
        return candidateRepo.save(c);
    }

    public void delete(Long id) {
        candidateRepo.deleteById(id);
    }

    public List<Candidate> searchByName(String name) {
        return candidateRepo.findByNameContainingIgnoreCase(name);
    }

    public List<Candidate> searchBySkills(List<String> skillNames) {
        return candidateRepo.findCandidatesBySkillNames(skillNames);
    }

    public Skill saveSkill(Skill skill) {
        return skillRepo.save(skill);
    }

    public List<Skill> getAllSkills() {
        return skillRepo.findAll();
    }

    @Transactional
    public Candidate addSkill(Long candidateId, Long skillId) {
        Candidate c = getById(candidateId);
        Skill skill = skillRepo.findById(skillId).orElseThrow(() -> new RuntimeException("Skill not found"));
        c.getSkills().add(skill);
        return candidateRepo.save(c);
    }

    @Transactional
    public Candidate removeSkill(Long candidateId, Long skillId) {
        Candidate c = getById(candidateId);
        Skill skill = skillRepo.findById(skillId).orElseThrow(() -> new RuntimeException("Skill not found"));
        c.getSkills().remove(skill);
        return candidateRepo.save(c);
    }
}
