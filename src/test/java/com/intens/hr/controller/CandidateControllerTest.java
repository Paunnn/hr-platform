package com.intens.hr.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.intens.hr.model.Candidate;
import com.intens.hr.model.Skill;
import com.intens.hr.service.CandidateService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CandidateController.class)
class CandidateControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    CandidateService service;

    @Autowired
    ObjectMapper objectMapper;

    Candidate candidate;
    Skill skill;

    @BeforeEach
    void init() {
        candidate = new Candidate();
        candidate.setId(1L);
        candidate.setName("Jovana Paunović");
        candidate.setEmail("jovana.paunovic@gmail.com");
        candidate.setDateOfBirth(LocalDate.of(2007, 5, 23));

        skill = new Skill();
        skill.setId(1L);
        skill.setName("Java programming");
    }

    @Test
    void getAllReturnsList() throws Exception {
        when(service.getAll()).thenReturn(List.of(candidate));

        mockMvc.perform(get("/api/candidates"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Jovana Paunović"));
    }

    @Test
    void addCandidateReturnsCreated() throws Exception {
        when(service.save(any())).thenReturn(candidate);

        mockMvc.perform(post("/api/candidates")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(candidate)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Jovana Paunović"));
    }

    @Test
    void updateCandidateReturnsOk() throws Exception {
        when(service.update(eq(1L), any())).thenReturn(candidate);

        mockMvc.perform(put("/api/candidates/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(candidate)))
                .andExpect(status().isOk());
    }

    @Test
    void deleteCandidateReturnsOk() throws Exception {
        mockMvc.perform(delete("/api/candidates/1"))
                .andExpect(status().isOk());
    }

    @Test
    void searchByNameReturnsList() throws Exception {
        when(service.searchByName("Ana")).thenReturn(List.of(candidate));

        mockMvc.perform(get("/api/candidates/search?name=Ana"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Jovana Paunović"));
    }

    @Test
    void addSkillToCandidateReturnsUpdated() throws Exception {
        candidate.getSkills().add(skill);
        when(service.addSkill(1L, 1L)).thenReturn(candidate);

        mockMvc.perform(put("/api/candidates/1/skills/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.skills[0].name").value("Java programming"));
    }

    @Test
    void getAllSkillsReturnsList() throws Exception {
        when(service.getAllSkills()).thenReturn(List.of(skill));

        mockMvc.perform(get("/api/skills"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Java programming"));
    }
}
