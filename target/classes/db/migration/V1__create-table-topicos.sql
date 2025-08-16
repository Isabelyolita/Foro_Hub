create table topicos(


    id biginit not null auto_increment,
	titulo varchar(100)not null,
	mensaje varchar(100)not null unique,
	fechaCreacion varchar(100)not null,
	estado varchar(50)not null,
    autor varchar(100)not null,
	nombreCurso varchar(100)not null,

	primary key(id)
);