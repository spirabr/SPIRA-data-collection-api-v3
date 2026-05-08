package com.spira.backend.model.education;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EducationTest {

    @Test
    public void testeCreateEducation(){
        Education education = new Education();

        education.setId(0L);
        education.setLevel("Não Informado");

        assertEquals(0L, education.getId());
        assertEquals("Não Informado", education.getLevel());
    }

}
