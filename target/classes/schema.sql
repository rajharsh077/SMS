-- Run these in MySQL to set up the database and tables
CREATE DATABASE IF NOT EXISTS ums;
USE ums;

CREATE TABLE IF NOT EXISTS students (
  id INT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  course VARCHAR(100) NOT NULL,
  grade DOUBLE NOT NULL,
  password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS teachers (
  id INT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  subject VARCHAR(100) NOT NULL,
  salary DOUBLE NOT NULL,
  password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS admins (
  username VARCHAR(100) PRIMARY KEY,
  password VARCHAR(100) NOT NULL
);
