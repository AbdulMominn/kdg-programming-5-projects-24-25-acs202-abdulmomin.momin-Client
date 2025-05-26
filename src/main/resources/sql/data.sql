INSERT INTO actors (actorid, birthdate, name, nationality) VALUES
                                                               (2000, '1963-06-09', 'Johnny Depp', 'American'),
                                                               (2001, '1981-05-13', 'Robert Pattinson', 'British'),
                                                               (2002, '1975-11-04', 'Matthew McConaughey', 'American'),
                                                               (2003, '1985-07-04', 'Margot Robbie', 'Australian'),
                                                               (2004, '1965-12-18', 'Brad Pitt', 'American'),
                                                               (2005, '1990-04-15', 'Emma Watson', 'British'),
                                                               (2006, '1974-11-11', 'Leonardo DiCaprio', 'American'),
                                                               (2007, '1988-02-22', 'Jenna Ortega', 'American'),
                                                               (2008, '1961-07-03', 'Tom Cruise', 'American'),
                                                               (2009, '1996-02-12', 'Timothée Chalamet', 'American');

INSERT INTO directors (id, birthdate, name, numberofawards) VALUES
                                                                (2000, '1969-08-16', 'Quentin Tarantino', 10),
                                                                (2001, '1970-07-30', 'Christopher Nolan', 8),
                                                                (2002, '1963-11-17', 'Martin Scorsese', 12),
                                                                (2003, '1975-06-18', 'Denis Villeneuve', 6),
                                                                (2004, '1946-12-18', 'Steven Spielberg', 15),
                                                                (2005, '1980-02-07', 'Taika Waititi', 4),
                                                                (2006, '1967-06-21', 'J.J. Abrams', 5),
                                                                (2007, '1974-09-28', 'Greta Gerwig', 3),
                                                                (2008, '1971-10-04', 'Guillermo del Toro', 7),
                                                                (2009, '1983-01-23', 'Damien Chazelle', 5);


INSERT INTO application_user (email, password, role)
VALUES
    ('user@example.com', '$2a$12$H9/pmhv/YrUGFj0lW6HWouxU7E8Cnn1xhF.HxKiHpLvV3fWdDTAXW', 'USER'),
    ('user2@example.com', '$2a$12$H9/pmhv/YrUGFj0lW6HWouxU7E8Cnn1xhF.HxKiHpLvV3fWdDTAXW', 'USER'),
    ('user3@example.com', '$2a$12$H9/pmhv/YrUGFj0lW6HWouxU7E8Cnn1xhF.HxKiHpLvV3fWdDTAXW', 'USER'),
    ('admin@admin.com', '$2a$12$H9/pmhv/YrUGFj0lW6HWouxU7E8Cnn1xhF.HxKiHpLvV3fWdDTAXW', 'ADMIN');




INSERT INTO movies (movieid, budget, directorid, duration, genre, releasedate, title, maintainer_id ) VALUES
                                                                                                              (2000, 100000000, 2001, 169, 'ACTION', '2014-11-07', 'Interstellar', 1),
                                                                                                              (2001, 160000000, 2000, 154, 'ACTION', '2003-10-10', 'Kill Bill: Vol. 1', 2),
                                                                                                              (2002, 185000000, 2004, 195, 'THRILLER', '1993-06-11', 'Jurassic Park', 1),
                                                                                                              (2003, 225000000, 2002, 180, 'ACTION', '2019-09-27', 'The Irishman', 2),
                                                                                                              (2004, 165000000, 2003, 155, 'HORROR', '2021-10-22', 'Dune', 1),
                                                                                                              (2005, 100000000, 2006, 138, 'THRILLER', '2015-12-18', 'Star Wars: The Force Awakens', 2),
                                                                                                              (2006, 140000000, 2005, 108, 'COMEDY', '2017-10-19', 'Thor: Ragnarok', 1),
                                                                                                              (2007, 55, 2007, 114, 'DRAMA', '2019-06-21', 'Little Women', 2),
                                                                                                              (2008, 195000000, 2008, 119, 'COMEDY', '2006-10-20', 'Pan’s Labyrinth', 1),
                                                                                                              (2009, 30, 2009, 128, 'DOCUMENTARY', '2016-12-09', 'La La Land', 2);

INSERT INTO movie_actor (id, movie_id, actor_id, role) VALUES
                                                           (2000, 2000, 2002, 'Pilot'),         -- Interstellar: Matthew McConaughey
                                                           (2001, 2000, 2006, 'Scientist'),     -- Interstellar: Leonardo DiCaprio
                                                           (2002, 2001, 2003, 'The Bride'),     -- Kill Bill: Margot Robbie
                                                           (2003, 2002, 2004, 'Paleontologist'), -- Jurassic Park: Brad Pitt
                                                           (2004, 2003, 2000, 'Mob Boss'),      -- The Irishman: Johnny Depp
                                                           (2005, 2003, 2006, 'Hitman'),        -- The Irishman: Leonardo DiCaprio
                                                           (2006, 2004, 2009, 'Paul Atreides'), -- Dune: Timothée Chalamet
                                                           (2007, 2004, 2005, 'Chani'),         -- Dune: Emma Watson
                                                           (2008, 2005, 2008, 'Jedi Knight'),   -- Star Wars: Tom Cruise
                                                           (2009, 2006, 2005, 'Valkyrie');      -- Thor: Ragnarok: Emma Watson


