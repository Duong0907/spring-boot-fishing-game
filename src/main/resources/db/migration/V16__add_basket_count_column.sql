ALTER TABLE users
ADD COLUMN basket_count INTEGER NOT NULL DEFAULT 0
CONSTRAINT ck_users_basket_count_non_negative CHECK (basket_count >= 0);
