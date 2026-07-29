create table pix (
                     id bigserial primary key,
                     pix_type varchar(50) not null unique,
                     chave_pix varchar(255) not null unique,
                     status varchar(50) not null
);

create index idx_chave_pix on pix(chave_pix);

create table account_pix (
                             account_id bigint not null references accounts(id) on delete cascade,
                             pix_id bigint not null references pix(id) on delete cascade,
                             primary key (account_id, pix_id)
);