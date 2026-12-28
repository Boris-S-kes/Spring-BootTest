greate table car
{
id BIGSERIAL primary key,
brand varchar(100)notnull,
model varchar(100)notnull,
price numeric(13,2)notnull
);

gerate table person {
id bigserial primary key,
name varchar(100)notnull,
age    int       notnull,
has_license boolean notnull,
car_id bigint references car(id)
);
