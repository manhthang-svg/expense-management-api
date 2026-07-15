CREATE TABLE expenses (
    id BIGINT NOT NULL AUTO_INCREMENT,
    description VARCHAR(255) NOT NULL,
    amount DECIMAL(15, 2) NOT NULL,
    expense_date DATE NOT NULL,
    category VARCHAR(40) NOT NULL DEFAULT 'OTHER',
    created_by_id BIGINT NULL,
    updated_by_id BIGINT NULL,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    deleted BOOLEAN NOT NULL DEFAULT FALSE,
    version BIGINT NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    CONSTRAINT fk_expenses_created_by FOREIGN KEY (created_by_id) REFERENCES users(id),
    CONSTRAINT fk_expenses_updated_by FOREIGN KEY (updated_by_id) REFERENCES users(id),
    CONSTRAINT chk_expenses_amount_positive CHECK (amount > 0)
);

CREATE INDEX idx_expenses_date ON expenses(expense_date);
