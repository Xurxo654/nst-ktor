DROP TABLE IF EXISTS people;

CREATE TABLE people(
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    birth_date DATE,
    birth_country VARCHAR(50),
    height_cm INT,
    eye_color VARCHAR(50));

INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Malena Morgan', '1991-06-23', 'USA', 172, 'Blue');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Ariana Marie', '1993-03-15', 'USA', 165, 'Brown');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Bree Daniels', '1991-11-08', 'USA', 170, 'Green');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Chanel Preston', '1985-12-01', 'USA', 170, 'Brown');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Dillion Harper', '1991-09-27', 'USA', 165, 'Brown');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Eufrat', '1985-07-04', 'Czech Republic', 175, 'Blue');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Hayden Winters', '1991-02-17', 'USA', 160, 'Blue');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Jillian Janson', '1995-05-23', 'USA', 167, 'Blue');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Karlie Montana', '1986-05-14', 'USA', 167, 'Blue');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Lana Rhoades', '1996-09-06', 'USA', 160, 'Blue');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Mila Azul', '1997-01-12', 'Ukraine', 172, 'Hazel');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Nina North', '1995-03-05', 'USA', 160, 'Brown');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Serena Blair', '1988-01-25', 'USA', 152, 'Green');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Veronica Vain', '1991-05-03', 'USA', 160, 'Brown');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Whitney Westgate', '1994-01-31', 'USA', 167, 'Blue');
INSERT INTO people (name, birth_date, birth_country, height_cm, eye_color)
VALUES ('Ashley Adams', '1996-08-07', 'USA', 167, 'Brown');