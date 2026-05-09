package com.spira.backend.service;

import com.spira.backend.model.education.Education;
import com.spira.backend.repository.EducationRepository;
import com.spira.backend.service.impl.EducationServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class EducationServiceImplTest {

    @Mock
    private EducationRepository educationRepository;

    @InjectMocks
    private EducationServiceImpl educationService;

    @Test
    public void testGetAllEducation(){
        Education mockEducation = new Education();
        mockEducation.setLevel("Ensino Médio completo");
        mockEducation.setId(5L);

        when(educationRepository.findAll()).thenReturn(List.of(mockEducation));

        List<Education> lista = educationService.getAllEducations();

        assertEquals(1, lista.size());
        assertEquals(5L, lista.getFirst().getId());
        assertEquals("Ensino Médio completo", lista.getLast().getLevel());
    }

}
