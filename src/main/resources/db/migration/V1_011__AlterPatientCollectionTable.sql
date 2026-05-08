ALTER TABLE patient_collection
ADD COLUMN education_id BIGINT;

ALTER TABLE patient_collection
ADD CONSTRAINT fk_patient_education
FOREIGN KEY (education_id) REFERENCES education(id);