package com.intens.hr.service;

import com.intens.hr.model.Candidate;
import com.intens.hr.model.Skill;
import com.intens.hr.repository.CandidateRepository;
import com.intens.hr.repository.SkillRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CandidateServiceTest {

    @Mock
    CandidateRepository candidateRepo;

    @Mock
    SkillRepository skillRepo;

    @InjectMocks
    CandidateService service;

    Candidate candidate;
    Skill skill;

    @BeforeEach
    void init() {
        candidate = new Candidate();
        candidate.setId(1L);
        candidate.setName("Stefan Paunović");
        candidate.setEmail("stefan.paunovic003@gmail.com");
        candidate.setDateOfBirth(LocalDate.of(2003, 9, 13));

        skill = new Skill();
        skill.setId(1L);
        skill.setName("Java programming");
    }

    @Test
    void testSaveCandidate() {
        when(candidateRepo.save(any())).thenReturn(candidate);
        Candidate result = service.save(candidate);
        assertNotNull(result);
        assertEquals("Stefan Paunović", result.getName());
    }

    @Test
    void testGetByIdFound() {
        when(candidateRepo.findById(1L)).thenReturn(Optional.of(candidate));
        Candidate result = service.getById(1L);
        assertEquals("Stefan Paunović", result.getName());
    }

    @Test
    void testGetByIdNotFound() {
        when(candidateRepo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.getById(99L));
    }

    @Test
    void testDeleteCandidate() {
        service.delete(1L);
        verify(candidateRepo, times(1)).deleteById(1L);
    }

    @Test
    void testSearchByName() {
        when(candidateRepo.findByNameContainingIgnoreCase("Marko")).thenReturn(List.of(candidate));
        List<Candidate> result = service.searchByName("Marko");
        assertEquals(1, result.size());
        assertEquals("Stefan Paunović", result.get(0).getName());
    }

    @Test
    void testAddSkillToCandidate() {
        when(candidateRepo.findById(1L)).thenReturn(Optional.of(candidate));
        when(skillRepo.findById(1L)).thenReturn(Optional.of(skill));
        when(candidateRepo.save(any())).thenReturn(candidate);

        Candidate result = service.addSkill(1L, 1L);
        assertTrue(result.getSkills().contains(skill));
    }

    @Test
    void testRemoveSkillFromCandidate() {
        candidate.getSkills().add(skill);

        when(candidateRepo.findById(1L)).thenReturn(Optional.of(candidate));
        when(skillRepo.findById(1L)).thenReturn(Optional.of(skill));
        when(candidateRepo.save(any())).thenReturn(candidate);

        Candidate result = service.removeSkill(1L, 1L);
        assertFalse(result.getSkills().contains(skill));
    }
}
