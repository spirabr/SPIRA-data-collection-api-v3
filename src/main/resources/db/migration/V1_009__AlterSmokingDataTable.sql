ALTER TABLE smoking_data
    ALTER COLUMN tobacco_load TYPE DECIMAL(8,2),
    ALTER COLUMN tobacco_load_traditional TYPE DECIMAL(8,2),
    ALTER COLUMN tobacco_load_vaping TYPE DECIMAL(8,2);