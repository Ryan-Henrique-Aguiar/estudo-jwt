CREATE EXTENSION IF NOT EXISTS pgcrypto;

INSERT INTO user_model (email, fullname, password, role)
VALUES ('a@a', 'db tiburisnho', crypt('aa',gen_salt('bf')), 'ADMINISTRADOR');
INSERT INTO user_model (email, fullname, password, role)
VALUES ('b@b', 'db tiburisnho2', crypt('aa',gen_salt('bf')), 'ADMINISTRADOR');
INSERT INTO user_model (email, fullname, password, role)
VALUES ('c@c', 'db tiburisnho3', crypt('aa',gen_salt('bf')), 'USER');
INSERT INTO user_model (email, fullname, password, role)
VALUES ('d@d', 'db tiburisnho4', crypt('aa',gen_salt('bf')), 'USER');