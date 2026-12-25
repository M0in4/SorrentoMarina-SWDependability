-- Data used only by the end-to-end tests, loaded after mysql-init/01-schema.sql.
-- The passwords are test values, written in the tests of theboys.sorrentomarina.e2e.

insert into SERVIZI(id,bar,ristorante,animazione,wifi,cabina,beach_volley,canoa) values
(5,true,true,false,true,false,false,true),
(7,true,false,true,true,true,false,false),
(8,true,true,true,true,true,true,true);

insert into RESPONSABILE_ENTE(id, nome, cognome, email, username, password_ente) values
(10,'Ente','Test','ente@example.com','root','$2a$10$oamstsgwsds1czqzVtb0s.osDP4.o2glqJvMl4o9IbUUGkieKU4xW');

insert into LIDO(id, nome, indirizzo, telefono, email, logo, prezzo_singolo, num_righe, num_colonne, id_servizi, id_resp_ente) values
(5,'Al Chicco d''Oro','Via Marina Piccola 1','081 8070001','chicco@example.com','/images/logoLido1.jpg',12.5,4,5,5,10),
(7,'Lido Alfio','Via Marina Piccola 2','081 8070002','alfio@example.com','/images/logoLido1.jpg',12.5,4,5,7,10),
(8,'Nettuno','Via Marina Piccola 3','081 8070003','nettuno@example.com','/images/logoLido1.jpg',12.5,4,5,8,10);

insert into RESPONSABILE_LIDO(id, nome, cognome, email, username, password_responsabile_lido, id_lido, id_resp_ente) values
(10,'Lido','Test','lido@example.com','rootLido','$2a$10$HRqOf25EgulsAdspERh6QuL5pVdJwATUfS92xi/sNPfKw7SzOj8OS',8,10),
(11,'Alfio','Test','alfio@example.com','alfio','$2a$10$.ZbZz.l9J/obMnCXDr3ITujSf4tO.CGDIejZFcN5qp0Xo.Rlnirg6',7,10);

insert into TURISTA(id, nome, cognome, email, username, password_turista) values
(10,'Turista','Test','turista@example.com','turista','$2a$10$Hs2lHwB/tyqlJ9.dq.uwfOR.9BmtfwXAt9AV47evzu432uUHClOIi'),
(11,'Andrea','Test','andrea@example.com','andreapirlo','$2a$10$eKA4NXPtB/gQA0mVMN/E1.l9Lh7kjzGpWfBknszv01iv.Ff6A4m3q');

insert into ANNUNCIO(id, titolo, contenuto, foto, id_lido) values
(14,'Riapertura','Riapertura a maggio','/images/logoLido1.jpg',8);
