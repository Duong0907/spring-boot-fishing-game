CREATE TABLE basket_items (
    id               BIGSERIAL PRIMARY KEY,
    user_id          BIGINT        NOT NULL,
    cast_attempt_id  BIGINT        NOT NULL,
    species_id       BIGINT        NOT NULL,
    weight           NUMERIC(8, 2) NOT NULL,
    status           VARCHAR(10)   NOT NULL,
    sale_id          BIGINT,
    sale_price       BIGINT,
    caught_at        TIMESTAMPTZ   NOT NULL,
    CONSTRAINT uq_basket_items_cast_attempt UNIQUE (cast_attempt_id),
    CONSTRAINT fk_basket_items_user FOREIGN KEY (user_id) REFERENCES users (id),
    CONSTRAINT fk_basket_items_cast_attempt FOREIGN KEY (cast_attempt_id) REFERENCES cast_attempts (id),
    CONSTRAINT fk_basket_items_species FOREIGN KEY (species_id) REFERENCES fish_species (id),
    CONSTRAINT fk_basket_items_sale FOREIGN KEY (sale_id) REFERENCES sales (id),
    CONSTRAINT ck_basket_items_weight_positive CHECK (weight > 0),
    CONSTRAINT ck_basket_items_status CHECK (status IN ('IN_BASKET', 'SOLD'))
);
