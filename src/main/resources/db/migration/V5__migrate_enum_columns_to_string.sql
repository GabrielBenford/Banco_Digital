BEGIN;

-- Drop old numeric check constraints that block type changes
ALTER TABLE transactions DROP CONSTRAINT IF EXISTS transactions_status_check;
ALTER TABLE transactions DROP CONSTRAINT IF EXISTS transactions_transaction_type_check;
ALTER TABLE users DROP CONSTRAINT IF EXISTS users_active_check;

-- Convert smallint columns to text/varchar using explicit cast
ALTER TABLE transactions ALTER COLUMN transaction_type TYPE varchar(255) USING transaction_type::text;
ALTER TABLE transactions ALTER COLUMN status TYPE varchar(255) USING status::text;
ALTER TABLE users ALTER COLUMN active TYPE varchar(255) USING active::text;

-- Recreate checks with enum string values
ALTER TABLE transactions ADD CONSTRAINT transactions_transaction_type_check CHECK (transaction_type IN ('TRANSFER','PIX','WITHDRAW','DEPOSIT'));
ALTER TABLE transactions ADD CONSTRAINT transactions_status_check CHECK (status IN ('PENDING','PROCESSING','COMPLETED','CANCELLED','FAILED'));
ALTER TABLE users ADD CONSTRAINT users_active_check CHECK (active IN ('ACTIVE','SUSPENDED','DEACTIVATED'));

COMMIT;
