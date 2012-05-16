CREATE TABLE Tweet (
	ID int NOT NULL GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
	Username varchar(50),
	Text varchar(500),
	IsRetweet boolean,
	CONSTRAINT PK_Tweet PRIMARY KEY (ID)
)

