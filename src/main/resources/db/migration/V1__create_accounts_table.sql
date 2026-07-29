create table accounts (
    id bigserial primary key,
    bank_branch integer not null unique,
    balance numeric(10, 2),
    status varchar(255) not null,
    user_id bigint not null references users(id) on delete cascade
);

create index idx_bank_branch on accounts(bank_branch);