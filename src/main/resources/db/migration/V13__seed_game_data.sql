-- Seed tiers. `weight` controls how likely a tier is rolled; higher is more common.
INSERT INTO tiers (code, name, weight, price_multiplier)
VALUES ('COMMON', 'Common', 500, 1.00),
       ('UNCOMMON', 'Uncommon', 250, 1.50),
       ('RARE', 'Rare', 150, 2.50),
       ('EPIC', 'Epic', 75, 4.00),
       ('LEGENDARY', 'Legendary', 25, 8.00);

-- Seed fish species, resolving each tier by its unique code.
INSERT INTO fish_species (name, tier_id, min_weight, max_weight, base_price, active)
SELECT v.name, t.id, v.min_weight, v.max_weight, v.base_price, TRUE
FROM (VALUES ('Carp', 'COMMON', 1.00, 5.00, 10),
             ('Perch', 'COMMON', 0.50, 3.00, 12),
             ('Catfish', 'COMMON', 2.00, 8.00, 15),
             ('Trout', 'UNCOMMON', 1.50, 6.00, 30),
             ('Bass', 'UNCOMMON', 2.00, 9.00, 35),
             ('Pike', 'UNCOMMON', 3.00, 12.00, 40),
             ('Salmon', 'RARE', 4.00, 15.00, 90),
             ('Sturgeon', 'RARE', 8.00, 30.00, 120),
             ('Swordfish', 'EPIC', 20.00, 80.00, 350),
             ('Golden Koi', 'EPIC', 5.00, 20.00, 400),
             ('Giant Squid', 'LEGENDARY', 50.00, 200.00, 1200),
             ('Ancient Coelacanth', 'LEGENDARY', 40.00, 150.00, 1500)) AS v (name, tier_code, min_weight, max_weight, base_price)
         JOIN tiers t ON t.code = v.tier_code;

-- Seed baits. `miss_reduction_percent` reduces the chance of a failed catch.
INSERT INTO baits (name, miss_reduction_percent, price, stock)
VALUES ('Worm', 0, 5, 1000),
       ('Corn', 5, 15, 1000),
       ('Bread', 10, 30, 800),
       ('Shrimp', 20, 75, 400),
       ('Magic Lure', 35, 200, 100);