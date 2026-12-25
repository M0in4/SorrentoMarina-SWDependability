create table if not exists TURISTA (
    id int not null auto_increment,
    nome varchar(32) not null,
    cognome varchar(32) not null,
    email varchar(32) not null,
    username varchar(32),
    password_turista varchar(64),
    primary key (id)
);

create table if not exists RESPONSABILE_ENTE (
    id int not null auto_increment,
    nome varchar(32) not null,
    cognome varchar(32) not null,
    email varchar(32) not null,
    username varchar(32),
    password_ente varchar(64),
    primary key (id)
);

create table if not exists SERVIZI (
    id int not null auto_increment,
    bar boolean not null,
    ristorante boolean not null,
    animazione boolean not null,
    wifi boolean not null,
    cabina boolean not null,
    beach_volley boolean not null,
    canoa boolean not null,
    primary key (id)
);

create table if not exists LIDO (
    id int not null auto_increment,
    nome varchar(32) not null,
    indirizzo varchar(32) not null,
    telefono varchar(32) not null,
    email varchar(32) not null,
    logo varchar(64),
    prezzo_singolo float not null,
    num_righe int not null,
    num_colonne int not null,
    id_servizi int not null,
    id_resp_ente int,
    foreign key (id_resp_ente) references RESPONSABILE_ENTE(id) on update cascade,
    foreign key (id_servizi) references SERVIZI(id) on update cascade on delete cascade,
    primary key (id)
);

create table if not exists RESPONSABILE_LIDO (
    id int not null auto_increment,
    nome varchar(32) not null,
    cognome varchar(32) not null,
    email varchar(32) not null,
    username varchar(32) not null,
    password_responsabile_lido varchar(64) not null,
    id_lido int not null,
    id_resp_ente int,
    foreign key (id_resp_ente) references RESPONSABILE_ENTE(id) on update cascade,
    foreign key (id_lido) references LIDO(id) on update cascade on delete cascade,
    primary key (id)
);

create table if not exists PRENOTAZIONE (
    id int not null auto_increment,
    data_inizio date not null,
    data_fine date not null,
    num_posti int not null,
    costo float not null,
    codice varchar(32) not null,
    id_lido int not null,
    id_turista int not null,
    foreign key (id_lido) references LIDO(id) on update cascade on delete cascade,
    foreign key (id_turista) references TURISTA(id) on update cascade on delete cascade,
    primary key (id)
);

create table if not exists ANNUNCIO (
    id int not null auto_increment,
    titolo varchar(32) not null,
    contenuto varchar(64) not null,
    foto varchar(64),
    id_lido int not null,
    foreign key (id_lido) references LIDO(id) on update cascade on delete cascade,
    primary key (id)
);

create table if not exists RECENSIONE (
    id int not null auto_increment,
    giudizio int not null check (giudizio between 1 AND 5),
    contenuto varchar(64),
    id_lido int not null,
    id_turista int not null,
    primary key (id),
    foreign key (id_lido) references LIDO(id) on update cascade on delete cascade,
    foreign key (id_turista) references TURISTA(id) on update cascade on delete cascade
);
create table if not exists OMBRELLONE (
    id int not null auto_increment,
    num_riga int not null,
    num_colonna int not null,
    id_prenotazione int not null,
    primary key (id),
    foreign key (id_prenotazione) references PRENOTAZIONE(id) on update cascade on delete cascade
);

insert into SERVIZI(bar,ristorante,animazione,wifi,cabina,beach_volley,canoa) values (true,false,true,false,true,false,true);
insert into SERVIZI(bar,ristorante,animazione,wifi,cabina,beach_volley,canoa) values (false,false,true,true,true,false,true);
insert into SERVIZI(bar,ristorante,animazione,wifi,cabina,beach_volley,canoa) values (false,true,true,true,true,false,true);
insert into SERVIZI(bar,ristorante,animazione,wifi,cabina,beach_volley,canoa) values (true,false,false,true,false,false,true);
insert into RESPONSABILE_ENTE(nome, cognome, email, username, password_ente) values ('Nome1', 'Cognome1', 'Email1', 'Username1', '$2a$04$h31pjvKC3jRtQH2ZC8xYx.ns8v4/qjQ.qVbBvMOxUY5lBvqJQGeEG');
insert into RESPONSABILE_ENTE(nome, cognome, email, username, password_ente) values ('Nome2', 'Cognome2', 'Email2', 'Username2', '$2a$04$K9rQeDw8nh0jLoKmPh1pKOsNV7nsTiIeacCzsu2wEDy5Wu7eOgK6y');
insert into RESPONSABILE_ENTE(nome, cognome, email, username, password_ente) values ('Nome3', 'Cognome3', 'Email3', 'Username3', '$2a$04$gXxKJrGIuXhhX9Qi9DJFk.W2SyVzpWgZpsyG5SymbSCrc.SjzEzvi');
insert into RESPONSABILE_ENTE(nome, cognome, email, username, password_ente) values ('Nome4', 'Cognome4', 'Email4', 'Username4', '$2a$04$ad1.bEYp8aN8zGra7IvYSeUM/Gpr4R2dg0kIdYoYN5jR3s7fs5tOO');
INSERT into LIDO (nome, indirizzo, telefono, email, logo,prezzo_singolo,num_righe,num_colonne,id_servizi,id_resp_ente) values('Lido Chicco d''Oro','Via Marina Piccola 172, Sorrento','081 8073198','chiccodoro@sorrentomarina.it','/images/chiccodoro.jpg',15.0,6,8,1,1);
INSERT into LIDO (nome, indirizzo, telefono, email, logo,prezzo_singolo,num_righe,num_colonne,id_servizi,id_resp_ente) values('Bagni Regina Margherita','Via Marina Grande 84, Sorrento','081 8781012','margherita@sorrentomarina.it','/images/margherita.jpg',18.5,5,10,2,1);
INSERT into LIDO (nome, indirizzo, telefono, email, logo,prezzo_singolo,num_righe,num_colonne,id_servizi,id_resp_ente) values('Stabilimento Nettuno','Corso Italia 267, Sorrento','081 8073465','nettuno@sorrentomarina.it','/images/nettuno.jpg',22.0,4,12,3,1);
INSERT into LIDO (nome, indirizzo, telefono, email, logo,prezzo_singolo,num_righe,num_colonne,id_servizi,id_resp_ente) values('Lido Solara Beach','Via del Mare 45, Sorrento','081 8074821','solara@sorrentomarina.it','/images/solara.jpg',20.5,7,6,4,1);
insert into RESPONSABILE_LIDO(nome, cognome, email, username, password_responsabile_lido, id_lido, id_resp_ente) values ('Nome1', 'Cognome1', 'Email1', 'Username1', '$2a$04$TujS9HEEd3NDIUodqCOCsebGNTtMo1OJQPgYEfsR.PsX0M6eswCcW',1,1);
insert into RESPONSABILE_LIDO(nome, cognome, email, username, password_responsabile_lido, id_lido, id_resp_ente) values ('Nome2', 'Cognome2', 'Email2', 'Username2', '$2a$04$NtAA1cjRRu/A1yObnfTbV.MwfpSnGOXw8Ru/vqeVRRRgqBEqKJBR2',2,1);
insert into RESPONSABILE_LIDO(nome, cognome, email, username, password_responsabile_lido, id_lido, id_resp_ente) values ('Nome3', 'Cognome3', 'Email3', 'Username3', '$2a$04$V2.0DiKL.RPJwkUvOkfTXeeuAlZN92dI/tE1xLrSx58xSgABXfwmW',3,1);
insert into RESPONSABILE_LIDO(nome, cognome, email, username, password_responsabile_lido, id_lido, id_resp_ente) values ('Nome4', 'Cognome4', 'Email4', 'Username4', '$2a$04$0D0v12WNNwmcoIKIw4rdGOrpg6he3VvkLyqwpdUYdQ/bcZulwmeSC',4,1);
INSERT into TURISTA(nome, cognome, email, username, password_turista) values ('Nome1', 'Cognome1', 'Email1', 'Username1', '$2a$04$ZmJiuQms2fuMdpPFC6YS6u0.PoKw3kXMAAdVKBTJK3MWu8LyUPTT6');
INSERT into TURISTA(nome, cognome, email, username, password_turista) values ('Nome2', 'Cognome2', 'Email2', 'Username2', '$2a$04$bDOJy8s9IfqfphLzFLPafuicB3QLYIxX/D60VH0xSHbcDTC4XStY.');
INSERT into TURISTA(nome, cognome, email, username, password_turista) values ('Nome3', 'Cognome3', 'Email3', 'Username3', '$2a$04$UQYzvRBxlDQ1y6cnWFPsZuMKj.qbFCteu/V4scymCQ8UJ5Nanl5hW');
INSERT into TURISTA(nome, cognome, email, username, password_turista) values ('Nome3', 'Cognome4', 'Email4', 'Username4', '$2a$04$cmRZpEsME/L9crNiVAkpZuxFhKPlno385PoxvUi4T5oTJkE9Tbq9G');
INSERT into PRENOTAZIONE(data_inizio, data_fine, num_posti, costo, codice, id_lido, id_turista) values('2020-06-09','2020-06-09',2,30,'AA1234',1,1);
INSERT into PRENOTAZIONE(data_inizio, data_fine, num_posti, costo, codice, id_lido, id_turista) values('2020-07-09','2020-07-09',2,30,'BB1234',2,2);
INSERT into PRENOTAZIONE(data_inizio, data_fine, num_posti, costo, codice, id_lido, id_turista) values('2020-08-09','2020-08-09',2,30,'CC1234',3,3);
INSERT into PRENOTAZIONE(data_inizio, data_fine, num_posti, costo, codice, id_lido, id_turista) values('2020-09-09','2020-09-09',2,30,'DD1234',4,4);
insert into ANNUNCIO(titolo, contenuto, foto, id_lido) values
( 'Riapertura','Grande riapertura ','C:\\Users\\User\\Desktop\\Uni\\IS\\foto1.jpg',1),
( 'Sconti','Sconti la prossima settimana','C:\\Users\\User\\Desktop\\Uni\\IS\\foto2.jpg',1 ),
( 'Chiusura','Chiusura per il fine settimana','C:\\Users\\User\\Desktop\\Uni\\IS\\foto3.jpg',2),
( 'Riapertura','Riapertura il giorno 10 Maggio','C:\\Users\\User\\Desktop\\Uni\\IS\\foto4.jpg',3);
insert into RECENSIONE(giudizio, contenuto, id_lido, id_turista) values
(3,'Struttura sufficiente',1,1),
(4,'Struttura molto attrezzata',1,2),
(2,'Ristorante deludente',2,1),
(5,'Eccezzionale',3,3),
(4,'Ottimo paesaggio',4,4);
INSERT into OMBRELLONE(num_riga, num_colonna, id_prenotazione) values ( 2,3,1 );
INSERT into OMBRELLONE(num_riga, num_colonna, id_prenotazione) values ( 1,1,2 );
INSERT into OMBRELLONE(num_riga, num_colonna, id_prenotazione) values ( 4,7,3 );
INSERT into OMBRELLONE(num_riga, num_colonna, id_prenotazione) values ( 5,5,4 );