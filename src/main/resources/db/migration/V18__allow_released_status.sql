ALTER TABLE basket_items DROP CONSTRAINT ck_basket_items_status;

ALTER TABLE basket_items ADD CONSTRAINT ck_basket_items_status
    CHECK (status IN ('IN_BASKET', 'SOLD', 'RELEASED'));
