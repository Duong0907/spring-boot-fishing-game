CREATE TABLE users (
    id              BIGSERIAL PRIMARY KEY,
    username        VARCHAR(50)  NOT NULL,
    password_hash   VARCHAR(100) NOT NULL,
    role            VARCHAR(10)  NOT NULL,
    coins           BIGINT       NOT NULL DEFAULT 0,
    last_cast_at    TIMESTAMPTZ,
    equipped_bait_id BIGINT,
    created_at      TIMESTAMPTZ  NOT NULL,
    CONSTRAINT uq_users_username UNIQUE (username),
    CONSTRAINT ck_users_role CHECK (role IN ('PLAYER', 'ADMIN')),
    CONSTRAINT ck_users_coins_non_negative CHECK (coins >= 0),
    CONSTRAINT fk_users_equipped_bait FOREIGN KEY (equipped_bait_id) REFERENCES baits (id)
);
