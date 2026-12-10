create table generic_user(

                             id 				uuid primary key,
                             username		varchar(50) not null unique,
                             creation_data	timestamp not null,
                             user_password	varchar(100) not null

);

create table preco_petsitter(

                                id 					uuid not null primary key,
                                modalidade			varchar(15) not null,
                                preco				numeric(7,2) not null,
                                pet_sitter_id		uuid not null,

                                constraint preco_nao_zero check(preco > 0),

                                constraint enum_modalidade check( modalidade in('HORA', 'DIARIA', 'SEMANAL', 'MENSAL')),

                                constraint fk_petsitter foreign key(pet_sitter_id) references pet_sitter(id)

);

create table pet_sitter(

                           id 				uuid not null primary key,
                           user_id			uuid not null unique,
                           descricao		varchar(600),

                           constraint fk_generic_user foreign key(user_id) references generic_user(id)

);

drop table if exists preco_petsitter;
drop table if exists pet_sitter;
drop table if exists generic_user;



create table log_pet_sitter_username(

                                        id_log				bigint generated always as identity primary key,
                                        id_pet_sitter 		uuid,
                                        antigo_username		varchar(50) not null,
                                        novo_username		varchar(50) not null

);

drop table if exists log_pet_sitter_username;

select * from generic_user gu;
select * from pet_sitter ps;

---------------------------------------- Começo do código
--- view dos petSitters indicando qual tem o menor preço e mais modalidades
create or replace view vw_relatorio_pet_sitter as
select
    ps.id as pett_sitter_id,
    gu.username,
    ps.descricao,
    count(distinct pp.modalidade) as quantidade_modalidades,
    round(min(pp.preco),2) as menor_preco,
    gu.creation_data

from pet_sitter ps
         inner join generic_user gu
                    on gu.id = ps.user_id
         left join preco_petsitter pp
                   on pp.pet_sitter_id = ps.id
group by
    ps.id,
    gu.username,
    gu.creation_data
order by
    quantidade_modalidades,
    menor_preco


drop view vw_relatorio_pet_sitter;
select * from vw_relatorio_pet_sitter vrps;

--- Trigger se alguém for trocar de username
create or replace function fn_troca_username_pet_sitter()
returns trigger
language plpgsql
as
$$
begin
		if old.username = new.username then
			raise exception 'Novo username deve ser diferente do antigo';
end if;

insert into log_pett_sitter_username(id_pet_sitter, antigo_username, novo_username)
values(new.id, old.username, new.username);

return new;
end;
$$;

create or replace trigger trg_troca_username_pet_sitter
before update of username on generic_user
    for each row execute function fn_troca_username_pet_sitter();


create or replace function fn_descricao_nula()
returns trigger
language plpgsql
as
$$
begin
		if new.descricao is null then
			new.descricao := 'Descrição ainda não fornecida pelo usuário';
end if;

return new;
end;
$$;

create or replace trigger trg_descricao_nula
before insert on pet_sitter
for each row execute function fn_descricao_nula();
















