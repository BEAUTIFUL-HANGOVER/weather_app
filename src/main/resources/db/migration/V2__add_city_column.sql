-- ① まずNULL許可で追加
alter table weather_log
    add column city varchar(100);

-- ② 既存データに仮値を入れる
update weather_log
set city = '011000'
where city is null;

-- ③ NOT NULL制約を追加
alter table weather_log
    alter column city set not null;

-- ④ インデックス追加（検索用）
create index if not exists idx_weather_log_city
    on weather_log(city);
