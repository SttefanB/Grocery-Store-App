create table clienti(
    clientid bigint unsigned primary key not null auto_increment,
    nume varchar(45),
    prenume varchar(45),
    adresa varchar(45)
);

create table produsalimentar(
    produsid bigint unsigned primary key not null auto_increment,
    denumire varchar(45),
    data_producere date,
    data_expirare date
);

create table achizitii(
    achizitieid bigint unsigned primary key not null auto_increment,
    clientid bigint unsigned,
    produsid bigint unsigned,
    data_achizitie date,
    cantitate int
);

create table producatori(
    producatorid bigint unsigned primary key not null auto_increment,
    denumire varchar(45),
    tara_origine varchar(45),
    adresa varchar(45)
);

create table furnizare(
    furnizareid bigint unsigned primary key not null auto_increment,
    producatorid bigint unsigned,
    produsid bigint unsigned,
    pret float,
    data_livrare date
);


alter table achizitii 
add constraint fk1 foreign key (clientid) references clienti(clientid) 
on delete cascade on update cascade;

alter table achizitii 
add constraint fk2 foreign key(produsid) references produsalimentar(produsid)
on delete cascade on update cascade;

alter table furnizare 
add constraint fk3 foreign key(produsid) references produsalimentar(produsid)
on delete cascade on update cascade;

alter table furnizare 
add constraint fk4 foreign key(producatorid) references producatori(producatorid)
on delete cascade on update cascade;


alter user 'javauser'@'localhost' identified by '1234';
flush privileges;
grant all privileges on *.* to 'javauser'@'localhost' with grant option;
flush privileges;

create table utilizatori(
userid bigint unsigned primary key not null auto_increment,
email varchar(100),
parola varchar(255),
rol enum('admin','client','producator') default 'client'
);
insert into utilizatori(email,parola,rol) values("admin@gmail.ro", "admin123", "admin");
insert into utilizatori(email,parola,rol) values("client@gmail.ro", "client123", "client");
insert into utilizatori(email,parola,rol) values("producator@gmail.ro", "producator123", "producator");
SET SQL_SAFE_UPDATES = 0;

UPDATE utilizatori 
SET parola = '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9' 
WHERE email = 'admin@gmail.ro';

update utilizatori 
set parola = "186474c1f2c2f735a54c2cf82ee8e87f2a5cd30940e280029363fecedfc5328c"
where email= 'client@gmail.ro';

update utilizatori 
set parola = "9b5059224535864d7f280f96e8a8bd201fc2391eed072d54b36a709cd9f23e32"
where email= 'producator@gmail.ro';