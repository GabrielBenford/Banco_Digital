create table users (
                       id bigserial primary key,
                       full_name varchar(255) not null,
                       email varchar(255) not null unique,
                       phone_number varchar(255) not null unique,
                       cpf varchar(11) not null unique,
                       password varchar(255) not null,
                       active varchar(50) not null
);

create index idx_email on users(email);