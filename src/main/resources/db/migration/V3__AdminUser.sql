-- ============================
-- Insertar usuario administrador por defecto
-- ============================

INSERT INTO users (email, username, password_hash)
VALUES (
    'admin@maf.com',
    'Alamerda',
    '$2a$12$QnYx2fS7xPwLNoS786zJX.aHF30nA5uM/K.m5BW/q0mUu46ZvVECO'
);

-- Asignar rol ADMIN
INSERT INTO user_roles (user_id, role)
VALUES (
    (SELECT user_id FROM users WHERE username = 'Alamerda'),
    'ADMIN'
);
