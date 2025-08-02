
DELETE FROM users WHERE username = 'admin';


INSERT INTO users (username, password, role)
VALUES (
    'admin',
    '$2a$10$wtBqvEpii/35TxaYlHin1.arhnYaIkUOS4sd.A4WIIkDucIO8QgFq',
    'ADMIN'
);
