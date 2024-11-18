CREATE TABLE blogger (
	email varchar(30),
	password varchar(60),
	name varchar(50),
	address varchar(50),
	PRIMARY KEY (email)
);

CREATE TABLE blogger_interest (
    email varchar(30),
    interest varchar(30),
    PRIMARY KEY (email, interest),
    FOREIGN KEY (email) REFERENCES blogger(email)
);

CREATE TABLE blog (
    id SERIAL,
    title varchar(30),
    body varchar(30),
    is_private boolean,
    date_time TIMESTAMP,
    email varchar(30),
    PRIMARY KEY (id),
    FOREIGN KEY (email) REFERENCES blogger(email)
);