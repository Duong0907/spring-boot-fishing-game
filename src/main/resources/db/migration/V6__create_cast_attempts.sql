CREATE TABLE cast_attempts (
    id         BIGSERIAL PRIMARY KEY,
    user_id    BIGINT      NOT NULL,
    result     VARCHAR(6)  NOT NULL,
    bait_id    BIGINT,
    created_at TIMESTAMPTZ NOT NULL,
    CONSTRAINT fk_cast_attempts_user FOREIGN KEY (user_id) REFERENCES users (id),
    CONSTRAINT fk_cast_attempts_bait FOREIGN KEY (bait_id) REFERENCES baits (id),
    CONSTRAINT ck_cast_attempts_result CHECK (result IN ('CAUGHT', 'MISS'))
);
