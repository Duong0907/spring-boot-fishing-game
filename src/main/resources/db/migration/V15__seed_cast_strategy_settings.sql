-- Selects the cast algorithm at runtime. 'weighted_random' (default) or 'fixed'.
INSERT INTO settings (key, value)
VALUES ('cast_strategy', 'weighted_random')
ON CONFLICT (key) DO NOTHING;

-- Used only when cast_strategy = 'fixed'.
-- Empty species id/weight fall back to the first active species and its minimum weight.
INSERT INTO settings (key, value)
VALUES ('cast_fixed_result', 'CAUGHT'),
       ('cast_fixed_species_id', ''),
       ('cast_fixed_weight', '')
ON CONFLICT (key) DO NOTHING;
