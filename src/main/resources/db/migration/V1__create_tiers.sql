CREATE TABLE tiers (
    id               BIGSERIAL PRIMARY KEY,
    code             VARCHAR(30)  NOT NULL,
    name             VARCHAR(50)  NOT NULL,
    weight           INT          NOT NULL,
    price_multiplier NUMERIC(8, 2) NOT NULL,
    CONSTRAINT uq_tiers_code UNIQUE (code),
    CONSTRAINT ck_tiers_weight_positive CHECK (weight > 0),
    CONSTRAINT ck_tiers_price_multiplier_positive CHECK (price_multiplier > 0)
);
