CREATE TABLE revoked_token (
    id SERIAL PRIMARY KEY,
    token VARCHAR(500) NOT NULL UNIQUE,
    revoked_at TIMESTAMP NOT NULL
);
