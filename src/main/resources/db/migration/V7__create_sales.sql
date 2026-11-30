CREATE TABLE sales (
    id          BIGSERIAL PRIMARY KEY,
    user_id     BIGINT      NOT NULL,
    total_coins BIGINT      NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL,
    CONSTRAINT fk_sales_user FOREIGN KEY (user_id) REFERENCES users (id),
    CONSTRAINT ck_sales_total_coins_non_negative CHECK (total_coins >= 0)
);
