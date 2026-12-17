--liquibase formatted sql

--changeset lab2:04-add-history-and-roles splitStatements:true

ALTER TABLE app_users ADD COLUMN IF NOT EXISTS role VARCHAR(50) NOT NULL DEFAULT 'USER';

UPDATE app_users SET role = 'ADMIN' WHERE username = 'user1';

CREATE TABLE IF NOT EXISTS import_history (
    id BIGSERIAL PRIMARY KEY,
    status VARCHAR(50) NOT NULL,
    added_count INT,
    user_id BIGINT NOT NULL REFERENCES app_users(id) ON DELETE CASCADE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);
