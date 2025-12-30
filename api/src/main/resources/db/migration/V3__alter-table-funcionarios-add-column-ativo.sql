alter table medicos add ativo tinyint;
update medicos set ativo = 1;

alter table pacientes add ativo tinyint;
update pacientes set ativo = 1;

alter table funcionarios add ativo tinyint;
update funcionarios set ativo = 1;

alter table prestador add ativo tinyint;
update prestador set ativo = 1;