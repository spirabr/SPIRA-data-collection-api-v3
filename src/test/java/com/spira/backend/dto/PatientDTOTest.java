package com.spira.backend.dto;

import com.spira.backend.dto.collect.PatientDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;

@JsonTest
public class PatientDTOTest {

    @Autowired
    private JacksonTester<PatientDTO> json;

    @Test
    public void testCreatingPatientDTOWithEducation() throws Exception{
        String jsonConteudo = """
                {
                    "collectionSite": "Hospital de teste",
                    "educationId": 3,
                    "age": 19,
                    "weight": 80.5 
                }
                """;

        PatientDTO mockPatientDTO = json.parseObject(jsonConteudo);

        assertThat(mockPatientDTO.collectionSite()).isEqualTo("Hospital de teste");
        assertThat(mockPatientDTO.educationId()).isEqualTo(3L);
    }
}
