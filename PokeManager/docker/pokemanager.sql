create database if not exists pokemanagerdb;

use pokemanagerdb;

create table if not exists pokemon (
    codigo char(5) primary key,
    nombre varchar(100) not null,
    tipo varchar(50),
    nivel int,
    ataque int
);

insert into pokemon values
('P0025','Pikachu','Electrico',15,55),
('P0004','Charmander','Fuego',20,52),
('P0007','Squirtle','Agua',18,48),
('P0001','Bulbasaur','Planta',16,49),
('P0094','Gengar','Fantasma',45,65),
('P0149','Dragonite','Dragon',60,134),
('P0133','Eevee','Normal',12,55),
('P0143','Snorlax','Normal',40,110),
('P0150','Mewtwo','Psiquico',70,110),
('P0448','Lucario','Lucha',50,110);