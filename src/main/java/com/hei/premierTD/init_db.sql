CREATE DATABASE product_management_db;

CREATE USER product_manager_user WITH PASSWORD '123456';

GRANT ALL PRIVILEGES ON DATABASE product_management_db TO product_manager_user;

GRANT SELECT, INSERT, UPDATE, DELETE ON ALL tables IN SCHEMA public TO product_manager_user;

GRANT CREATE, USAGE ON SCHEMA public TO product_manager_user;

CREATE TABLE Product (
                         id SERIAL PRIMARY KEY ,
                         name VARCHAR(150),
                         price NUMBER,
                         product_id INT NOT NULL REFERENCES product_category(id),
                         creation_datetime timestamp
);

CREATE TABLE Product_category (
                                  id SERIAL PRIMARY KEY ,
                                  name VARCHAR(150) NOT NULL,
);
