-- User
CREATE TABLE users (
    id        BIGINT NOT NULL,
    email  VARCHAR(100) UNIQUE NOT NULL,
    password  VARCHAR(64) NOT NULL,
    full_name  VARCHAR(255) NOT NULL,
    active BOOLEAN DEFAULT TRUE,
    CONSTRAINT user_pkey PRIMARY KEY(id)
);
CREATE SEQUENCE user_sequence START 1 INCREMENT 1;
ALTER TABLE users ALTER COLUMN id SET DEFAULT nextval('user_sequence');

-- Role

CREATE TABLE roles (
    id      BIGINT NOT NULL,
    authority    VARCHAR(50) NOT NULL,
    CONSTRAINT role_pkey PRIMARY KEY (id),
    CONSTRAINT role_authority_unique UNIQUE (authority)
);
CREATE SEQUENCE role_sequence START 1 INCREMENT 1;
ALTER TABLE roles ALTER COLUMN id SET DEFAULT nextval('role_sequence');

-- user_roles
CREATE TABLE user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    CONSTRAINT user_roles_fk_user FOREIGN KEY (user_id) REFERENCES users (id),
    CONSTRAINT user_roles_fk_role FOREIGN KEY (role_id) REFERENCES roles (id),
    CONSTRAINT user_roles_pkey PRIMARY KEY (user_id, role_id)
);

INSERT INTO roles (id, authority) VALUES (1, 'ROLE_ADMIN');
INSERT INTO roles (id, authority) VALUES (2, 'ROLE_USER');

-- jwt_tokens
CREATE TABLE jwt_tokens (
    id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    token TEXT NOT NULL,
    CONSTRAINT jwt_tokens_pkey PRIMARY KEY (id),
    CONSTRAINT jwt_tokens_fk_user FOREIGN KEY (user_id) REFERENCES users (id)
);
CREATE SEQUENCE jwt_tokens_sequence START 1 INCREMENT 1;
ALTER TABLE jwt_tokens ALTER COLUMN id SET DEFAULT nextval('jwt_tokens_sequence');

--Criação de usuários
--Senha "123"-> "$2a$10$d3.wsWOLCWgdIyZrVRmB9.QGPYP95hNGgFe3f1AdV0eCXUJlMPSdG"

--Criação admin
INSERT INTO users (id, email, password, full_name) VALUES (1, 'admin@spira.com', '$2a$10$d3.wsWOLCWgdIyZrVRmB9.QGPYP95hNGgFe3f1AdV0eCXUJlMPSdG', 'Admin1 User');
INSERT INTO user_roles (user_id, role_id) VALUES (1, 1);

--Criação coletor de testes
INSERT INTO users (id, email, password, full_name) VALUES (2, 'coletor1@spira.com', '$2a$10$d3.wsWOLCWgdIyZrVRmB9.QGPYP95hNGgFe3f1AdV0eCXUJlMPSdG', 'Coletor1 User');
INSERT INTO user_roles (user_id, role_id) VALUES (2, 2);
