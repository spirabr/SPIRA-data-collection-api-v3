-- Criar tabela para Tipos de Estudo
CREATE TABLE study_type (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

-- Inserir dados pré-cadastrados para Tipos de Estudo
INSERT INTO study_type (name) VALUES ('Asma');
INSERT INTO study_type (name) VALUES ('Insuficiência Respiratória');
INSERT INTO study_type (name) VALUES ('Tabagismo');
INSERT INTO study_type (name) VALUES ('Controle');

-- Criar tabela para Sexo
CREATE TABLE gender (
    id BIGSERIAL PRIMARY KEY,
    gender VARCHAR(50) NOT NULL UNIQUE
);

-- Inserir dados pré-cadastrados para Sexo
INSERT INTO gender (gender) VALUES ('Masculino');
INSERT INTO gender (gender) VALUES ('Feminino');
INSERT INTO gender (gender) VALUES ('Outro');

-- Criar tabela para Comorbidades
CREATE TABLE comorbidity (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

-- Inserir dados pré-cadastrados para Comorbidades
INSERT INTO comorbidity (name) VALUES ('obesidade');
INSERT INTO comorbidity (name) VALUES ('rinite');
INSERT INTO comorbidity (name) VALUES ('disfunção de prega vogal');
INSERT INTO comorbidity (name) VALUES ('refluxo gastroesofágico');
INSERT INTO comorbidity (name) VALUES ('hipertensão arterial');
INSERT INTO comorbidity (name) VALUES ('distúrbios do sono');

-- Criar tabela para Locais de Coleta
CREATE TABLE collection_site (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

-- Inserir dados pré-cadastrados para Locais de Coleta
INSERT INTO collection_site (name) VALUES ('Hospital');

-- Criar tabela para Fumantes
CREATE TABLE smoker (
    id BIGSERIAL PRIMARY KEY,
    status VARCHAR(50) NOT NULL UNIQUE
);

-- Inserir dados pré-cadastrados para Fumantes
INSERT INTO smoker (status) VALUES ('Fumante');
INSERT INTO smoker (status) VALUES ('Não fumante');
INSERT INTO smoker (status) VALUES ('Ex-fumante');

-- Criar tabela para Quantidade de Nicotina
CREATE TABLE nicotine_quantity (
    id BIGSERIAL PRIMARY KEY,
    amount VARCHAR(50) NOT NULL UNIQUE
);

-- Inserir dados pré-cadastrados para Quantidade de Nicotina
INSERT INTO nicotine_quantity (amount) VALUES ('20 mg');
INSERT INTO nicotine_quantity (amount) VALUES ('30 mg');
INSERT INTO nicotine_quantity (amount) VALUES ('50 mg');

-- Criar tabela para Locais de Internação
CREATE TABLE hospitalization_site (
    id BIGSERIAL PRIMARY KEY,
    site VARCHAR(50) NOT NULL UNIQUE
);

-- Inserir dados pré-cadastrados para Locais de Internação
INSERT INTO hospitalization_site (site) VALUES ('UTI');
INSERT INTO hospitalization_site (site) VALUES ('Enfermaria');

-- Criar tabela para Tipo de Insuficiência Respiratória
CREATE TABLE respiratory_insufficiency (
    id BIGSERIAL PRIMARY KEY,
    type VARCHAR(50) NOT NULL UNIQUE
);

-- Inserir dados pré-cadastrados para Tipo de Insuficiência Respiratória
INSERT INTO respiratory_insufficiency (type) VALUES ('Pulmonar');
INSERT INTO respiratory_insufficiency (type) VALUES ('Extrapulmonar');

-- Criar tabela para Tipo de Cigarro
CREATE TABLE cigarette_type (
    id BIGSERIAL PRIMARY KEY,
    type VARCHAR(50) NOT NULL UNIQUE
);

-- Inserir dados pré-cadastrados para Tipo de Cigarro
INSERT INTO cigarette_type (type) VALUES ('Tradicional');
INSERT INTO cigarette_type (type) VALUES ('Eletrônico');
INSERT INTO cigarette_type (type) VALUES ('Ambos');

-- Criar tabela para Tempo de Cessação do Cigarro
CREATE TABLE cessation_time (
    id BIGSERIAL PRIMARY KEY,
    time VARCHAR(50) NOT NULL UNIQUE
);

-- Inserir dados pré-cadastrados para Tempo de Cessação do Cigarro
INSERT INTO cessation_time (time) VALUES ('Imediato');
INSERT INTO cessation_time (time) VALUES ('7 dias');
INSERT INTO cessation_time (time) VALUES ('4 semanas ou mais');

-- Criar tabela para Percepção sobre a Saúde
CREATE TABLE health_perception (
    id BIGSERIAL PRIMARY KEY,
    perception VARCHAR(50) NOT NULL UNIQUE
);

-- Inserir dados pré-cadastrados para Percepção sobre a Saúde
INSERT INTO health_perception (perception) VALUES ('Ruim');
INSERT INTO health_perception (perception) VALUES ('Razoável');
INSERT INTO health_perception (perception) VALUES ('Boa');
