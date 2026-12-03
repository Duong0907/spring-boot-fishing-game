-- Game rules define a default MISS weight of 20.
UPDATE settings
SET value = '20'
WHERE key = 'miss_weight';
