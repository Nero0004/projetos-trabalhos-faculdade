create database BDMuseuTrezeMaio;

show databases;
use BDMuseuTrezeMaio;

create table usuario (
    id int auto_increment primary key,
    nome varchar(100) not null,
    email varchar(120) not null unique,
    senha varchar(255) not null,
    perfil varchar(20) not null,
    ativo boolean not null default true
);

show tables;
desc usuario;
select * from usuario;

create table categoria (
    id int auto_increment primary key,
    nome varchar(60) not null unique,
    descricao varchar(200)
);

show tables;
desc categoria;
select * from categoria;

create table noticia (
    id int auto_increment primary key,
    titulo varchar(150) not null,
    resumo varchar(300) not null,
    texto text not null,
    imagem_capa varchar(255),
    situacao varchar(20) not null,
    destaque boolean not null default false,
    data_publicacao datetime,
    id_categoria int not null,
    id_autor int not null,
    foreign key (id_categoria) references categoria(id),
    foreign key (id_autor) references usuario(id)
);

show tables;
desc noticia;
select * from noticia;