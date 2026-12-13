
CREATE TABLE IF NOT EXISTS residential_homes (
    id UUID PRIMARY KEY,
    name VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS fire_safety_inspections (
    id UUID PRIMARY KEY,
    residential_home_id UUID REFERENCES residential_homes(id),
    status VARCHAR(255),
    started_at TIMESTAMP,
    completed_at TIMESTAMP
);

CREATE TABLE IF NOT EXISTS fire_safety_inspection_items (
    id UUID PRIMARY KEY,
    fire_safety_inspection_id UUID REFERENCES fire_safety_inspections(id),
    check_type VARCHAR(255),
    result VARCHAR(255),
    observation TEXT
);