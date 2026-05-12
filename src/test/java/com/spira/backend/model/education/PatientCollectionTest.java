package com.spira.backend.model.education;

import com.spira.backend.model.patient.PatientCollection;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class PatientCollectionTest {

    @Test
    public void testAdicionarEducation(){
        Education education = new Education();
        education.setId(3L);
        education.setLevel("Ensino Médio completo");

        PatientCollection patientCollection = new PatientCollection();
        patientCollection.setEducation(education);

        assertNotNull(patientCollection.getEducation());
        assertEquals(3L, patientCollection.getEducation().getId());
        assertEquals("Ensino Médio completo", patientCollection.getEducation().getLevel());
    }


}
