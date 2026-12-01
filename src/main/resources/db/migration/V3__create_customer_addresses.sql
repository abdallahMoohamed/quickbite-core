
CREATE TABLE customer_addresses (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    label TEXT NOT NULL,
    country TEXT NOT NULL,
    city TEXT NOT NULL,
    street TEXT NOT NULL,
    building TEXT,
    apartment_number TEXT,
    type TEXT NOT NULL
        CHECK (type IN ('office', 'home', 'public_place')),
    lat DECIMAL(10, 7),
    lng DECIMAL(10, 7),
    is_default BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_customer_addresses_user_id
        FOREIGN KEY (user_id)
        REFERENCES users(id)
);

CREATE INDEX idx_customer_addresses_user_id
    ON customer_addresses(user_id);
