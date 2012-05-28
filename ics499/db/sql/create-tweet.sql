CREATE TABLE Tweet (
	ID int NOT NULL,
	Username varchar(30),
	Date date,
	Text varchar(150),
	IsRetweet boolean,
	CONSTRAINT PK_Tweet PRIMARY KEY (ID)
)

