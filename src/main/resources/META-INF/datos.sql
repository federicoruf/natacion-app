INSERT INTO nadador (nombre, apellido, anioNacimiento, club) VALUES ('Ana', 'Lopez', 2008, 'CN Almeria');
INSERT INTO nadador (nombre, apellido, anioNacimiento, club) VALUES ('Luis', 'Garcia', 2007, 'CN Roquetas');
INSERT INTO nadador (nombre, apellido, anioNacimiento, club) VALUES ('Marta', 'Ruiz', 2009, 'CN Almeria');

INSERT INTO prueba (estilo, distancia, categoria) VALUES ('LIBRE', 100, 'Junior');
INSERT INTO prueba (estilo, distancia, categoria) VALUES ('BRAZA', 50, 'Junior');

INSERT INTO tiempo (milisegundos, fecha, nadador_id, prueba_id) VALUES (62450, DATE '2026-12-03', (SELECT id FROM nadador WHERE nombre = 'Ana'),   (SELECT id FROM prueba WHERE estilo = 'LIBRE'));
INSERT INTO tiempo (milisegundos, fecha, nadador_id, prueba_id) VALUES (58230, DATE '2026-12-03', (SELECT id FROM nadador WHERE nombre = 'Luis'),  (SELECT id FROM prueba WHERE estilo = 'LIBRE'));
INSERT INTO tiempo (milisegundos, fecha, nadador_id, prueba_id) VALUES (60110, DATE '2026-12-03', (SELECT id FROM nadador WHERE nombre = 'Marta'), (SELECT id FROM prueba WHERE estilo = 'LIBRE'));
INSERT INTO tiempo (milisegundos, fecha, nadador_id, prueba_id) VALUES (34100, DATE '2026-12-03', (SELECT id FROM nadador WHERE nombre = 'Ana'),   (SELECT id FROM prueba WHERE estilo = 'BRAZA'));
INSERT INTO tiempo (milisegundos, fecha, nadador_id, prueba_id) VALUES (36520, DATE '2026-12-03', (SELECT id FROM nadador WHERE nombre = 'Marta'), (SELECT id FROM prueba WHERE estilo = 'BRAZA'));