CREATE TABLE education (
    id BIGSERIAL NOT NULL PRIMARY KEY,
    level varchar(50) NOT NULL UNIQUE
);

INSERT INTO education (level) VALUES
('Não Informado'),
('Não Alfabetizado'),
('Ensino Fundamental incompleto'),
('Ensino Fundamental completo'),
('Ensino Médio incompleto'),
('Ensino Médio completo'),
('Ensino Superior incompleto'),
('Ensino Superior completo');