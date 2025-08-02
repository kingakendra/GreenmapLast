
DROP TABLE IF EXISTS pois CASCADE;


CREATE TABLE pois (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(255) NOT NULL,
    sub_category VARCHAR(255),
    description TEXT,
    url VARCHAR(255),
    email VARCHAR(255),
    phone_number VARCHAR(50),
    address VARCHAR(255) NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    opening_hours TEXT
);
