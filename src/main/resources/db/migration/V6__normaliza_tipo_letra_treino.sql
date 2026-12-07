DO $$
BEGIN
  IF EXISTS (
    SELECT 1
    FROM pg_attribute
    WHERE attrelid = 'treino'::regclass
      AND attname = 'letra'
      AND atttypid = 'pg_catalog.bpchar'::regtype
      AND NOT attisdropped
  ) THEN
    ALTER TABLE treino ALTER COLUMN letra TYPE VARCHAR(1);
  END IF;
END;
$$;
