CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    username VARCHAR(100) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,

    enabled BOOLEAN NOT NULL DEFAULT TRUE,

    role VARCHAR(50) NOT NULL DEFAULT 'USER',

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_users_username
        UNIQUE (username),

    CONSTRAINT chk_users_username
        CHECK (length(trim(username)) >= 3),

    CONSTRAINT chk_users_role
        CHECK (role IN ('USER'))
);

CREATE INDEX idx_users_username
    ON users(username);