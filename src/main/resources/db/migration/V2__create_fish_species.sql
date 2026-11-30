CREATE TABLE fish_species (
    id         BIGSERIAL PRIMARY KEY,
    name       VARCHAR(60)   NOT NULL,
    tier_id    BIGINT        NOT NULL,
    min_weight NUMERIC(8, 2) NOT NULL,
    max_weight NUMERIC(8, 2) NOT NULL,
    base_price INT           NOT NULL,
    active     BOOLEAN       NOT NULL DEFAULT TRUE,
    CONSTRAINT uq_fish_species_name UNIQUE (name),
    CONSTRAINT fk_fish_species_tier FOREIGN KEY (tier_id) REFERENCES tiers (id),
    CONSTRAINT ck_fish_species_min_weight_positive CHECK (min_weight > 0),
    CONSTRAINT ck_fish_species_weight_range CHECK (max_weight > min_weight),
    CONSTRAINT ck_fish_species_base_price_positive CHECK (base_price > 0)
);
