create table if not exists weather_log (
    id bigserial primary key,
    title varchar(255) not null,
    today_date date not null,
    today_telop varchar(100) not null,
    tomorrow_telop varchar(100) not null,
    description text not null,
    created_at timestamptz not null default now()
);

create index if not exists idx_weather_log_today_date
    on weather_log(today_date);