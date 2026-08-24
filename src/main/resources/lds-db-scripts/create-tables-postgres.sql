DROP TABLE IF EXISTS user_model;
-- DROP TABLE IF EXISTS user_role;

CREATE TABLE user_model
(
    id SERIAL not null,
    email VARCHAR(50) not null,
    fullname varchar(50) not null,
    password varchar(60) not null,
    role varchar(60) not null,
    PRIMARY KEY (id)
);