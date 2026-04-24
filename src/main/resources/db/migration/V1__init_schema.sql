create table users (
    id uuid primary key,
    name varchar(100) not null,
    email varchar(255) not null unique,
    created_at timestamptz not null
);

create table orders (
    id uuid primary key,
    user_id uuid not null,
    description varchar(255) not null,
    quantity integer not null check (quantity > 0),
    created_at timestamptz not null,
    constraint fk_orders_user foreign key (user_id) references users (id)
);

create table event_publication (
    id uuid primary key,
    publication_date timestamptz not null,
    listener_id varchar(255) not null,
    serialized_event varchar(255) not null,
    event_type varchar(255) not null,
    completion_date timestamptz,
    last_resubmission_date timestamptz,
    completion_attempts integer not null,
    status varchar(255) not null
);

create table event_publication_archive (
    id uuid primary key,
    publication_date timestamptz not null,
    listener_id varchar(255) not null,
    serialized_event varchar(255) not null,
    event_type varchar(255) not null,
    completion_date timestamptz,
    last_resubmission_date timestamptz,
    completion_attempts integer not null,
    status varchar(255) not null
);
