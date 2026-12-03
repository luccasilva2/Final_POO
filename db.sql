create table tb_contatos(
  id serial primary key,
  nome varchar(30),
  email varchar(100),
  celular varchar(15)
)

create table tb_locais(
    id serial primary key,
    nome varchar(100),
    endereco varchar(200),
    responsavel varchar(100),
    celular varchar(15),
    email varchar(100)
)