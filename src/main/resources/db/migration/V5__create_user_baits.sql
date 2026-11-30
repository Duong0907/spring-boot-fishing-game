CREATE TABLE user_baits (
    id       BIGSERIAL PRIMARY KEY,
    user_id  BIGINT NOT NULL,
    bait_id  BIGINT NOT NULL,
    quantity INT    NOT NULL,
    CONSTRAINT uq_user_baits_user_bait UNIQUE (user_id, bait_id),
    CONSTRAINT fk_user_baits_user FOREIGN KEY (user_id) REFERENCES users (id),
    CONSTRAINT fk_user_baits_bait FOREIGN KEY (bait_id) REFERENCES baits (id),
    CONSTRAINT ck_user_baits_quantity_non_negative CHECK (quantity >= 0)
);
