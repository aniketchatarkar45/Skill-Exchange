-- Oracle SQL schema for SkillExchangeProject
-- Run against your Oracle XE database before starting the application.

CREATE TABLE skillexchangeusers (
    firstname     VARCHAR2(100) NOT NULL,
    lastname      VARCHAR2(100) NOT NULL,
    username      VARCHAR2(100) PRIMARY KEY,
    password      VARCHAR2(255) NOT NULL,
    email         VARCHAR2(150),
    phonenumber   NUMBER(15),
    skilltoteach  VARCHAR2(150),
    skilltolearn  VARCHAR2(150),
    rating        NUMBER(3),
    profilepic    BLOB
);