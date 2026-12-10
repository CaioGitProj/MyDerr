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
                           descricao		varchar(600),

                           constraint fk_generic_user_join foreign key(id) references generic_user(id)

);

drop table if exists preco_petsitter;
drop table if exists pet_sitter;



create table log_pet_sitter_username(

                                        id 					uuid primary key,
                                        antigo_username		varchar(50) not null unique,
                                        novo_username		varchar(50) not null unique

);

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
                    on gu.id = ps.id
         left join preco_petsitter pp
                   on pp.pet_sitter_id = ps.id
group by
    ps.id,
    gu.username,
    gu.creation_data
order by
    quantidade_modalidades,
    menor_preco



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

insert into log_pett_sitter_username(id, antigo_username, novo_username)
values(new.id, old.username, new.username);
end;
$$;

create or replace trigger trg_troca_username_pet_sitter
before update of username on generic_user
    for each row execute function fn_troca_username_pet_sitter();