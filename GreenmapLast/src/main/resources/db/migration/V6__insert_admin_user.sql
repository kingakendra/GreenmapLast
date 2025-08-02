INSERT INTO users (username, password, role)
VALUES (
    'admin',
    '$2a$10$9V5K/CrEz58EdKq4.F/n8eM1uKqZ.bDp0RWxHX7J4zZCZ8bm7z9Hy',
    'ADMIN'
)
ON CONFLICT (username) DO NOTHING;
