create table transactions (
    id bigserial primary key,
    source_account_id bigint not null references accounts(id) on delete restrict,
    destination_account_id bigint not null references accounts(id) on delete restrict,
    amount numeric(19,2) not null,
    transaction_type varchar(50) not null,
    description text,
    transaction_date timestamp not null default current_timestamp,
    status varchar(50) not null,
    idempotency_key varchar(255) unique,
    failure_reason text
);

create index idx_source_account on transactions(source_account_id);
create index idx_destination_account on transactions(destination_account_id);
create index idx_transaction_date on transactions(transaction_date);
