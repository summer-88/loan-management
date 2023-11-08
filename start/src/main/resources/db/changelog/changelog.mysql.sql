-- liquibase formatted sql

-- changeset tony:1698833845545-1
-- CREATE TABLE customer (id INT AUTO_INCREMENT NOT NULL, account_no VARCHAR(255) NULL, external_id VARCHAR(255) NULL, first_name VARCHAR(255) NULL, middle_name VARCHAR(255) NULL, last_name VARCHAR(255) NULL, display_name VARCHAR(255) NULL, phone_number VARCHAR(255) NULL, email VARCHAR(255) NULL, date_of_birth date NULL, gender VARCHAR(255) NULL, marital_status VARCHAR(255) NULL, status VARCHAR(255) NULL, customer_type VARCHAR(255) NULL, country_iso_code VARCHAR(255) NULL, origin_channel VARCHAR(255) NULL, office_id INT NULL, staff_id INT NULL, created_at timestamp DEFAULT NOW() NULL, updated_at timestamp DEFAULT CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP NULL, CONSTRAINT PK_CUSTOMER PRIMARY KEY (id));

-- changeset tony:1698833845545-2
-- CREATE TABLE office (id INT AUTO_INCREMENT NOT NULL, name VARCHAR(255) NULL, name_decorated VARCHAR(255) NULL, opening_date date NULL, hierarchy VARCHAR(255) NULL, parent_id INT NULL, created_at timestamp DEFAULT NOW() NULL, updated_at timestamp DEFAULT CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP NULL, CONSTRAINT PK_OFFICE PRIMARY KEY (id));

