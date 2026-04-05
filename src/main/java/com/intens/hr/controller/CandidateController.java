package com.intens.hr.controller;

import com.intens.hr.model.Candidate;
import com.intens.hr.model.Skill;
import com.intens.hr.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CandidateController {

    @Autowired
    private CandidateService canServ;

    @GetMapping("/candidates")
    public List<Candidate> getAll() {
        return canServ.getAll();
    }

    @GetMapping("/candidates/{id}")
    public Candidate getOne(@PathVariable Long id) {
        return canServ.getById(id);
    }

    @PostMapping("/candidates")
    public Candidate add(@RequestBody Candidate candidate) {
        return canServ.save(candidate);
    }

    @PutMapping("/candidates/{id}")
    public Candidate update(@PathVariable Long id, @RequestBody Candidate candidate) {
        return canServ.update(id, candidate);
    }

    @DeleteMapping("/candidates/{id}")
    public void delete(@PathVariable Long id) {
        canServ.delete(id);
    }

    @GetMapping("/candidates/search")
    public List<Candidate> search(@RequestParam String name) {
        return canServ.searchByName(name);
    }

    @GetMapping("/candidates/by-skills")
    public List<Candidate> bySkills(@RequestParam List<String> skills) {
        return canServ.searchBySkills(skills);
    }

    @PutMapping("/candidates/{cId}/skills/{sId}")
    public Candidate addSkill(@PathVariable Long cId, @PathVariable Long sId) {
        return canServ.addSkill(cId, sId);
    }

    @DeleteMapping("/candidates/{cId}/skills/{sId}")
    public Candidate removeSkill(@PathVariable Long cId, @PathVariable Long sId) {
        return canServ.removeSkill(cId, sId);
    }

    @GetMapping("/skills")
    public List<Skill> getSkills() {
        return canServ.getAllSkills();
    }

    @PostMapping("/skills")
    public Skill addSkill(@RequestBody Skill skill) {
        return canServ.saveSkill(skill);
    }
}
