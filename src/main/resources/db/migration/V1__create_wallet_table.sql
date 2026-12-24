CREATE TABLE wallet (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    owner_id UUID NOT NULL UNIQUE,
    balance numeric(19, 2) NOT NULL DEFAULT 0 CHECK (balance >= 0)
);