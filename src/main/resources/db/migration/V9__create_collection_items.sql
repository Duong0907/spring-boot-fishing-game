CREATE TABLE collection_items (
    id              BIGSERIAL PRIMARY KEY,
    user_id         BIGINT      NOT NULL,
    species_id      BIGINT      NOT NULL,
    first_caught_at TIMESTAMPTZ NOT NULL,
    CONSTRAINT uq_collection_items_user_species UNIQUE (user_id, species_id),
    CONSTRAINT fk_collection_items_user FOREIGN KEY (user_id) REFERENCES users (id),
    CONSTRAINT fk_collection_items_species FOREIGN KEY (species_id) REFERENCES fish_species (id)
);
