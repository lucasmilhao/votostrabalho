CREATE TABLE IF NOT EXISTS funcionario (
    id_funcionario varchar(36) primary key not null,
    nome varchar(60) not null
);

CREATE TABLE IF NOT EXISTS restaurante (
    id_restaurante varchar(36) primary key not null,
    nome varchar(60) not null
);

CREATE TABLE IF NOT EXISTS voto (
    id_voto varchar(36) primary key not null,
    data_voto DATE not null,
    id_funcionario varchar(36) not null,
    id_restaurante varchar(36) not null,

    foreign key (id_funcionario) references funcionario(id_funcionario),
    foreign key (id_restaurante) references funcionario(id_funcionario)
);