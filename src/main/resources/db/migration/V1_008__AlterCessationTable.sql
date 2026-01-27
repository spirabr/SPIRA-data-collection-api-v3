ALTER TABLE cessation_time 
ADD COLUMN excluido BOOLEAN NOT NULL DEFAULT FALSE;

INSERT INTO cessation_time (time) VALUES
('Últimos 30 dias'),
('De 1 mês a 3 meses'),
('De 3 meses a 1 ano'),
('Mais de 1 ano');

UPDATE cessation_time
SET excluido = TRUE
WHERE id IN (1, 2, 3);