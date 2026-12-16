-- 1. Lookup Tables
CREATE TABLE position (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE department (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE application (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE environment (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE duration_type (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE user_type (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE active_status (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

-- 2. Login User Table
CREATE TABLE app_user (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL -- Store BCrypt hashed password
);

-- 3. Main Table (gp_user)
CREATE TABLE gp_user (
    id SERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    client_ip VARCHAR(45) NOT NULL,
    position_id INT NOT NULL REFERENCES position(id),
    staff_id VARCHAR(50) NOT NULL UNIQUE,
    department_id INT NOT NULL REFERENCES department(id),
    application_id INT NOT NULL REFERENCES application(id),
    environment_id INT NOT NULL REFERENCES environment(id),
    duration_type_id INT NOT NULL REFERENCES duration_type(id),
    user_type_id INT NOT NULL REFERENCES user_type(id),
    email VARCHAR(150) NOT NULL,
    active_status_id INT NOT NULL REFERENCES active_status(id),
    start_date DATE NOT NULL,
    end_date DATE,
    dept_head_approve VARCHAR(150) NOT NULL,
    it_head_approve VARCHAR(150) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 4. Amendment Record Table (gp_amendment)
CREATE TABLE gp_amendment (
    id SERIAL PRIMARY KEY,
    gp_user_id INT NOT NULL REFERENCES gp_user(id),
    staff_id VARCHAR(50) NOT NULL,
    changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    change_note TEXT NOT NULL
);

-- 5. Seed Lookup Data
INSERT INTO position (name) VALUES ('VP 4'), ('VP 5'), ('SVP 2'), ('SVP 3'), ('AVP 6');
INSERT INTO department (name) VALUES ('IT'), ('Finance'), ('Agency Banking HQ');
INSERT INTO application (name) VALUES ('All'), ('Core'), ('Flexcube');
INSERT INTO environment (name) VALUES ('Production'), ('UAT');
INSERT INTO duration_type (name) VALUES ('Permanent'), ('Temporary');
INSERT INTO user_type (name) VALUES ('End User');
INSERT INTO active_status (name) VALUES ('Enable'), ('Disable');

-- Note: Seed two users in app_user with BCrypt hashed passwords