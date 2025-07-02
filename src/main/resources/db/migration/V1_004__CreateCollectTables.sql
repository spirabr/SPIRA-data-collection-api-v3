CREATE TABLE patient_collection (
    id SERIAL PRIMARY KEY,
    collection_site VARCHAR(255) NOT NULL,
    identifier VARCHAR(255) NOT NULL,
    other_comorbidities VARCHAR(400),
    smoker_id INT NOT NULL,
    gender_id INT NOT NULL,
    weight DECIMAL(5,2),
    height DECIMAL(5,2),
    blood_pressure VARCHAR(7),
    age INT,
    heart_rate INT,
    respiratory_rate INT,
    saturation DECIMAL(5,2),
    study_type_id INT NOT NULL,
    collector_user_id INT NOT NULL,
    collection_date TIMESTAMP NOT NULL,
    FOREIGN KEY (smoker_id) REFERENCES smoker (id),
    FOREIGN KEY (gender_id) REFERENCES gender (id),
    FOREIGN KEY (study_type_id) REFERENCES study_type (id),
    FOREIGN KEY (collector_user_id) REFERENCES users (id)
);

CREATE TABLE patient_audio (
    id SERIAL PRIMARY KEY,
    patient_collection_id INT NOT NULL,
    audio_type VARCHAR(50) NOT NULL,
    file_path VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_collection_id) REFERENCES patient_collection (id) ON DELETE CASCADE
);


CREATE TABLE patient_comorbidity (
    patient_collection_id INT NOT NULL,
    comorbidity_id INT NOT NULL,
    FOREIGN KEY (patient_collection_id) REFERENCES patient_collection (id) ON DELETE CASCADE,
    FOREIGN KEY (comorbidity_id) REFERENCES comorbidity (id) ON DELETE CASCADE,
    PRIMARY KEY (patient_collection_id, comorbidity_id)
);

CREATE TABLE respiratory_insufficiency_data (
    id SERIAL PRIMARY KEY,
    patient_collection_id INT NOT NULL,
    gasometry_pa02 DECIMAL(5,2),
    gasometry_paco2 DECIMAL(5,2),
    gasometry_ph DECIMAL(5,2),
    hospitalization_days INT,
    hospitalization_site_id INT NOT NULL,
    respiratory_insufficiency_type_id INT,
    hemodynamic_assessment  VARCHAR(255),
    medical_diagnosis  VARCHAR(255),
    FOREIGN KEY (patient_collection_id) REFERENCES patient_collection (id),
    FOREIGN KEY (hospitalization_site_id) REFERENCES hospitalization_site (id),
    FOREIGN KEY (respiratory_insufficiency_type_id) REFERENCES respiratory_insufficiency (id)
);

CREATE TABLE smoking_data (
    id SERIAL PRIMARY KEY,
    patient_collection_id INT NOT NULL,
    cigarette_type_id INT NOT NULL,
    carbon_monoxide DECIMAL(5,2),
    tobacco_load DECIMAL(5,2),
    tobacco_load_traditional DECIMAL(5,2),
    tobacco_load_vaping DECIMAL(5,2),
    consumption_duration_years INT,
    consumption_duration_months INT,
    nicotine_quantity_id INT,
    consumption_duration_traditional_years INT,
    consumption_duration_traditional_months INT,
    consumption_duration_vaping_years INT,
    consumption_duration_vaping_months INT,
    participation_week INT,
    cessation_time_id INT,
    health_perception_id INT,
    FOREIGN KEY (patient_collection_id) REFERENCES patient_collection (id),
    FOREIGN KEY (cessation_time_id) REFERENCES cessation_time (id),
    FOREIGN KEY (health_perception_id) REFERENCES health_perception (id),
    FOREIGN KEY (cigarette_type_id) REFERENCES cigarette_type (id),
    FOREIGN KEY (nicotine_quantity_id) REFERENCES nicotine_quantity (id)
);
