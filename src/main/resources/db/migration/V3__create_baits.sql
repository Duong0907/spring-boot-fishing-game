CREATE TABLE baits (
    id                     BIGSERIAL PRIMARY KEY,
    name                   VARCHAR(50) NOT NULL,
    miss_reduction_percent INT         NOT NULL,
    price                  BIGINT      NOT NULL,
    stock                  INT         NOT NULL,
    CONSTRAINT uq_baits_name UNIQUE (name),
    CONSTRAINT ck_baits_miss_reduction_percent_range CHECK (miss_reduction_percent BETWEEN 0 AND 100),
    CONSTRAINT ck_baits_price_non_negative CHECK (price >= 0),
    CONSTRAINT ck_baits_stock_non_negative CHECK (stock >= 0)
);
