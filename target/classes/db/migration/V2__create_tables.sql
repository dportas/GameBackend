-- ============================
-- Crear tabla USERS
-- ============================
CREATE TABLE users (
    user_id NUMBER GENERATED AS IDENTITY PRIMARY KEY,
    email VARCHAR2(150 CHAR) NOT NULL UNIQUE,
    username VARCHAR2(100 CHAR) NOT NULL UNIQUE,
    password_hash VARCHAR2(255 CHAR) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL
);

-- ============================
-- Tabla USER_ROLES (colección de roles por usuario)
-- ============================
CREATE TABLE user_roles (
    user_id NUMBER NOT NULL,
    role VARCHAR2(50 CHAR) NOT NULL,
    CONSTRAINT fk_user_roles_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- ============================
-- Crear tabla Personajes
-- ============================
CREATE TABLE game_pjs (
    pjs_id NUMBER GENERATED AS IDENTITY PRIMARY KEY,
    owner_id NUMBER NOT NULL,
    pj_name VARCHAR2(100 CHAR) NOT NULL UNIQUE,
    pj_clazz VARCHAR2(50 CHAR) NOT NULL,
    pj_level NUMBER(3) NOT NULL,
    backstory CLOB,
    created_at TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT fk_characters_user FOREIGN KEY (owner_id) REFERENCES users(user_id) ON DELETE CASCADE
);
