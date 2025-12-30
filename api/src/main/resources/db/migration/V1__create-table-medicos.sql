create table medicos(

                        id bigint not null auto_increment,
                        nome varchar(100) not null,
                        email varchar(100) not null unique,
                        crm varchar(6) not null unique,
                        especialidade varchar(100) not null,
                        logradouro varchar(100) not null,
                        bairro varchar(100) not null,
                        cep varchar(9) not null,
                        complemento varchar(100),
                        numero varchar(20),
                        uf char(2) not null,
                        cidade varchar(100) not null,

                        primary key(id)

);

create table pacientes(

                        id bigint not null auto_increment,
                        nome varchar(100) not null,
                        email varchar(100) not null unique,
                        cpf varchar(6) not null unique,
                        logradouro varchar(100) not null,
                        bairro varchar(100) not null,
                        cep varchar(9) not null,
                        complemento varchar(100),
                        numero varchar(20),
                        uf char(2) not null,
                        cidade varchar(100) not null,

                        primary key(id)

);

create table funcionarios(

                        id bigint not null auto_increment,
                        nome varchar(100) not null,
                        email varchar(100) not null unique,
                        cpf varchar(6) not null unique,
                        setor varchar(100) not null,
                        logradouro varchar(100) not null,
                        bairro varchar(100) not null,
                        cep varchar(9) not null,
                        complemento varchar(100),
                        numero varchar(20),
                        uf char(2) not null,
                        cidade varchar(100) not null,

                        primary key(id)

);

create table prestador(

                        id bigint not null auto_increment,
                        nome varchar(100) not null,
                        email varchar(100) not null unique,
                        cpf varchar(20) not null unique,
                        cnpj varchar(20) not null unique,
                        tipo_servico varchar(100) not null,
                        logradouro varchar(100) not null,
                        bairro varchar(100) not null,
                        cep varchar(9) not null,
                        complemento varchar(100),
                        numero varchar(20),
                        uf char(2) not null,
                        cidade varchar(100) not null,

                        primary key(id)

);