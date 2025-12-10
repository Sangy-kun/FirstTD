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