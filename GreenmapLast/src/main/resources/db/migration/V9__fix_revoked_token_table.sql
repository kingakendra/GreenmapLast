
DROP TABLE IF EXISTS revoked_token;


CREATE TABLE revoked_token (
    id BIGSERIAL PRIMARY KEY,
    token VARCHAR(500) NOT NULL UNIQUE,
    revoked_at TIMESTAMP NOT NULL
);
