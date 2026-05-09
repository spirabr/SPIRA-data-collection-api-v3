package com.spira.backend.controller;

import com.spira.backend.model.education.Education;
import com.spira.backend.service.EducationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(EducationController.class)
public class EducationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EducationService educationService;

    @Test
    public void testGetAllEducations() throws Exception{

        Education mockEducation = new Education();
        mockEducation.setLevel("Ensino Fundamental completo");
        mockEducation.setId(3L);

        when(educationService.getAllEducations()).thenReturn(List.of(mockEducation));

        mockMvc.perform(get("/educations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(3))
                .andExpect(jsonPath("$[0].level").value("Ensino Fundamental completo"));
    }
}
